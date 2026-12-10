package com.sistemalogin.model;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.awt.Desktop;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.Base64;
import java.util.Properties;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Autenticação OAuth 2.0 com PKCE para o Google em aplicações Desktop.
 *
 * Se GOOGLE_CLIENT_ID / google.client.id estiver configurado, abre o navegador
 * padrão na tela oficial de login do Google e recebe o callback em
 * http://127.0.0.1:53682/auth/callback.
 */
public final class AutenticadorGoogle {

    public record ContaGoogle(String googleId, String nomeCompleto, String email) {
    }

    private static final int PORTA_CALLBACK = 53682;
    private static final String CAMINHO_CALLBACK = "/auth/callback";
    private static final String REDIRECT_URI = "http://127.0.0.1:" + PORTA_CALLBACK + CAMINHO_CALLBACK;
    private static final int TIMEOUT_SEGUNDOS = 120;
    private static final SecureRandom RANDOM = new SecureRandom();

    private AutenticadorGoogle() {
    }

    public static boolean oauthConfigurado() {
        Properties props = ConexaoMySQL.carregarPropriedades();
        String clientId = ConexaoMySQL.lerValor("GOOGLE_CLIENT_ID", "google.client.id", props, "");
        return !clientId.isBlank();
    }

    public static ContaGoogle autenticarNoNavegador() {
        Properties props = ConexaoMySQL.carregarPropriedades();
        String clientId = ConexaoMySQL.lerValor("GOOGLE_CLIENT_ID", "google.client.id", props, "");
        String clientSecret = ConexaoMySQL.lerValor("GOOGLE_CLIENT_SECRET", "google.client.secret", props, "");

        if (clientId.isBlank()) {
            throw new ErroServidorException("Client ID do Google não configurado.");
        }

        byte[] bytesVerifier = new byte[32];
        RANDOM.nextBytes(bytesVerifier);
        String codeVerifier = base64Url(bytesVerifier);
        String codeChallenge = gerarChallenge(codeVerifier);

        byte[] bytesState = new byte[16];
        RANDOM.nextBytes(bytesState);
        String estadoEsperado = base64Url(bytesState);

        CompletableFuture<String> futuroCodigo = new CompletableFuture<>();
        HttpServer servidor = iniciarServidorCallback(estadoEsperado, futuroCodigo);

        try {
            String urlAutorizacao = "https://accounts.google.com/o/oauth2/v2/auth"
                    + "?client_id=" + codificar(clientId)
                    + "&redirect_uri=" + codificar(REDIRECT_URI)
                    + "&response_type=code"
                    + "&scope=" + codificar("openid email profile")
                    + "&code_challenge=" + codificar(codeChallenge)
                    + "&code_challenge_method=S256"
                    + "&state=" + codificar(estadoEsperado)
                    + "&prompt=select_account";

            abrirNavegador(URI.create(urlAutorizacao));

            String codigo = futuroCodigo.get(TIMEOUT_SEGUNDOS, TimeUnit.SECONDS);
            String accessToken = trocarCodigoPorToken(codigo, clientId, clientSecret, codeVerifier);
            return buscarPerfilGoogle(accessToken);
        } catch (TimeoutException erro) {
            throw new ErroServidorException("Tempo esgotado para entrar com o Google. Tente novamente.");
        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
            throw new ErroServidorException("Login com o Google interrompido.");
        } catch (ExecutionException erro) {
            Throwable causa = erro.getCause();
            if (causa instanceof ErroServidorException ex) {
                throw ex;
            }
            throw new ErroServidorException(causa != null && causa.getMessage() != null
                    ? causa.getMessage()
                    : "Não foi possível concluir o login com o Google.");
        } finally {
            servidor.stop(0);
        }
    }

    private static HttpServer iniciarServidorCallback(String estadoEsperado, CompletableFuture<String> futuroCodigo) {
        HttpServer servidor;
        try {
            servidor = HttpServer.create(new InetSocketAddress("127.0.0.1", PORTA_CALLBACK), 0);
        } catch (IOException erro) {
            throw new ErroServidorException(
                    "A porta local " + PORTA_CALLBACK + " está ocupada. Feche outra tentativa de login e tente de novo.");
        }

        servidor.createContext(CAMINHO_CALLBACK, exchange -> tratarCallback(exchange, estadoEsperado, futuroCodigo));
        servidor.start();
        return servidor;
    }

    private static void tratarCallback(HttpExchange exchange, String estadoEsperado,
                                       CompletableFuture<String> futuroCodigo) throws IOException {
        try (exchange) {
            String query = exchange.getRequestURI().getRawQuery();
            String erro = parametro(query, "error");
            String codigo = parametro(query, "code");
            String estado = parametro(query, "state");

            if (!erro.isBlank()) {
                responderHtml(exchange, 200, "Acesso cancelado",
                        "O login com o Google foi cancelado. Você já pode voltar para o Regor.");
                futuroCodigo.completeExceptionally(
                        new ErroServidorException("Login com o Google cancelado."));
                return;
            }

            if (codigo.isBlank() || !estadoEsperado.equals(estado)) {
                responderHtml(exchange, 400, "Resposta inválida",
                        "Não foi possível validar a resposta do Google. Volte ao Regor e tente novamente.");
                futuroCodigo.completeExceptionally(
                        new ErroServidorException("Resposta inválida do Google."));
                return;
            }

            responderHtml(exchange, 200, "Conectado ao Regor!",
                    "Autenticação concluída com sucesso. Você já pode fechar esta aba e voltar para o aplicativo.");
            futuroCodigo.complete(codigo);
        }
    }

    private static String trocarCodigoPorToken(String codigo, String clientId, String clientSecret, String verifier) {
        StringBuilder form = new StringBuilder();
        form.append("code=").append(codificar(codigo));
        form.append("&client_id=").append(codificar(clientId));
        if (!clientSecret.isBlank()) {
            form.append("&client_secret=").append(codificar(clientSecret));
        }
        form.append("&redirect_uri=").append(codificar(REDIRECT_URI));
        form.append("&grant_type=authorization_code");
        form.append("&code_verifier=").append(codificar(verifier));

        HttpClient cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        HttpRequest pedido = HttpRequest.newBuilder()
                .uri(URI.create("https://oauth2.googleapis.com/token"))
                .timeout(Duration.ofSeconds(15))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(form.toString(), StandardCharsets.UTF_8))
                .build();

        try {
            HttpResponse<String> resposta = cliente.send(pedido, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            String token = lerCampoJson(resposta.body(), "access_token");
            if (resposta.statusCode() != 200 || token == null || token.isBlank()) {
                throw new ErroServidorException("Falha ao validar credenciais com o Google.");
            }
            return token;
        } catch (IOException erro) {
            throw new ErroServidorException("Sem conexão com a internet para autenticar no Google.");
        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
            throw new ErroServidorException("Autenticação com o Google interrompida.");
        }
    }

    private static ContaGoogle buscarPerfilGoogle(String accessToken) {
        HttpClient cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        HttpRequest pedido = HttpRequest.newBuilder()
                .uri(URI.create("https://www.googleapis.com/oauth2/v3/userinfo"))
                .timeout(Duration.ofSeconds(15))
                .header("Authorization", "Bearer " + accessToken)
                .GET()
                .build();

        try {
            HttpResponse<String> resposta = cliente.send(pedido, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            if (resposta.statusCode() != 200) {
                throw new ErroServidorException("Não foi possível obter os dados da sua conta Google.");
            }
            String sub = lerCampoJson(resposta.body(), "sub");
            String email = lerCampoJson(resposta.body(), "email");
            String nome = lerCampoJson(resposta.body(), "name");
            if (email == null || email.isBlank()) {
                throw new ErroServidorException("A conta Google não retornou um endereço de e-mail.");
            }
            if (nome == null || nome.isBlank()) {
                nome = email.substring(0, email.indexOf('@'));
            }
            return new ContaGoogle(sub, nome, email);
        } catch (IOException erro) {
            throw new ErroServidorException("Erro de rede ao consultar o perfil do Google.");
        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
            throw new ErroServidorException("Consulta ao Google interrompida.");
        }
    }

    private static void abrirNavegador(URI uri) {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(uri);
                return;
            }
            String os = System.getProperty("os.name", "").toLowerCase();
            if (os.contains("win")) {
                new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", uri.toString()).start();
            } else if (os.contains("mac")) {
                new ProcessBuilder("open", uri.toString()).start();
            } else {
                new ProcessBuilder("xdg-open", uri.toString()).start();
            }
        } catch (IOException erro) {
            throw new ErroServidorException("Não foi possível abrir o navegador padrão para o login com o Google.");
        }
    }

    private static void responderHtml(HttpExchange exchange, int status, String titulo, String mensagem)
            throws IOException {
        String html = """
                <!DOCTYPE html>
                <html lang="pt-BR">
                <head>
                    <meta charset="UTF-8">
                    <title>Regor — Login com Google</title>
                    <style>
                        body { margin: 0; height: 100vh; display: flex; align-items: center; justify-content: center;
                               background: #E9A296; font-family: 'Noto Sans', Arial, sans-serif; color: #3A1218; }
                        .card { background: #FBF6F4; padding: 36px 42px; border-radius: 24px; max-width: 420px;
                                text-align: center; box-shadow: 0 16px 40px rgba(90,20,24,0.28); }
                        .logo { font-size: 26px; font-weight: bold; margin-bottom: 16px; }
                        h1 { font-size: 24px; margin: 0 0 10px 0; color: #C4413A; }
                        p { font-size: 14px; color: #6B5D60; line-height: 1.5; margin: 0; }
                    </style>
                </head>
                <body>
                    <div class="card">
                        <div class="logo">regor.</div>
                        <h1>%s</h1>
                        <p>%s</p>
                    </div>
                </body>
                </html>
                """.formatted(titulo, mensagem);
        byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream saida = exchange.getResponseBody()) {
            saida.write(bytes);
        }
    }

    private static String parametro(String query, String nome) {
        if (query == null) {
            return "";
        }
        for (String parte : query.split("&")) {
            if (parte.startsWith(nome + "=")) {
                return URLDecoder.decode(parte.substring(nome.length() + 1), StandardCharsets.UTF_8);
            }
        }
        return "";
    }

    private static String gerarChallenge(String verifier) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(verifier.getBytes(StandardCharsets.US_ASCII));
            return base64Url(digest);
        } catch (NoSuchAlgorithmException erro) {
            throw new IllegalStateException("SHA-256 indisponível.", erro);
        }
    }

    private static String base64Url(byte[] bytes) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private static String codificar(String valor) {
        return URLEncoder.encode(valor, StandardCharsets.UTF_8);
    }

    private static String lerCampoJson(String json, String campo) {
        if (json == null) {
            return null;
        }
        Pattern padrao = Pattern.compile("\"" + campo + "\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"");
        Matcher matcher = padrao.matcher(json);
        return matcher.find() ? matcher.group(1) : null;
    }
}
