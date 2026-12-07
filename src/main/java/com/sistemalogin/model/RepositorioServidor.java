package com.sistemalogin.model;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RepositorioServidor implements RepositorioUsuarios {

    private static final String SEM_CONEXAO = "Não foi possível conectar ao servidor.";
    private static final String ERRO_NO_SERVIDOR = "O servidor teve um erro. Tente de novo mais tarde.";
    private static final String SEM_RECUPERACAO = "A recuperação de senha ainda não funciona pelo servidor.";
    private static final String SEM_GOOGLE = "O login com o Google ainda não funciona pelo servidor.";

    private final String endereco;
    private final HttpClient cliente;
    private String token;

    public RepositorioServidor(String endereco) {
        this.endereco = endereco;
        this.cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();
    }

    @Override
    public String getToken() {
        return token;
    }

    @Override
    public ResultadoCadastro cadastrar(Usuario novo) {
        String data = novo.getDataNascimento() == null ? "null" : texto(novo.getDataNascimento().toString());
        String json = "{"
                + "\"email\":" + texto(novo.getEmail()) + ","
                + "\"username\":" + texto(novo.getUsername()) + ","
                + "\"password\":" + texto(novo.getSenha()) + ","
                + "\"displayName\":" + texto(novo.getNomeCompleto()) + ","
                + "\"birthDate\":" + data
                + "}";

        HttpResponse<String> resposta = enviar("/register", json);

        if (resposta.statusCode() == 201 || resposta.statusCode() == 202) {
            return ResultadoCadastro.CRIADO;
        }
        if (resposta.statusCode() == 409) {
            String erro = lerCampo(resposta.body(), "erro");
            if ("Username already exists".equals(erro)) {
                return ResultadoCadastro.USERNAME_EM_USO;
            }
            if ("Email already registered".equals(erro)) {
                return ResultadoCadastro.EMAIL_EM_USO;
            }
        }
        throw new ErroServidorException(ERRO_NO_SERVIDOR);
    }

    @Override
    public Usuario autenticar(String username, String senha) {
        String json = "{"
                + "\"username\":" + texto(username) + ","
                + "\"password\":" + texto(senha)
                + "}";

        HttpResponse<String> resposta = enviar("/login", json);

        if (resposta.statusCode() == 200) {
            String recebido = lerCampo(resposta.body(), "token");
            if (recebido == null) {
                throw new ErroServidorException(ERRO_NO_SERVIDOR);
            }
            token = recebido;
            return new Usuario(null, username, null, null, null);
        }
        if (resposta.statusCode() == 401 || resposta.statusCode() == 400) {
            return null;
        }
        throw new ErroServidorException(ERRO_NO_SERVIDOR);
    }

    @Override
    public Usuario buscarPorEmail(String email) {
        throw new ErroServidorException(SEM_RECUPERACAO);
    }

    @Override
    public Usuario entrarComGoogle() {
        throw new ErroServidorException(SEM_GOOGLE);
    }

    @Override
    public void completarCadastro(Usuario conta, LocalDate dataNascimento) {
        throw new ErroServidorException(SEM_GOOGLE);
    }

    private HttpResponse<String> enviar(String rota, String json) {
        HttpRequest pedido = HttpRequest.newBuilder()
                .uri(URI.create(endereco + rota))
                .timeout(Duration.ofSeconds(10))
                .header("Content-Type", "application/json; charset=UTF-8")
                .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
                .build();
        try {
            return cliente.send(pedido, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        } catch (IOException erro) {
            throw new ErroServidorException(SEM_CONEXAO);
        } catch (InterruptedException erro) {
            Thread.currentThread().interrupt();
            throw new ErroServidorException(SEM_CONEXAO);
        }
    }

    private String texto(String valor) {
        if (valor == null) {
            return "null";
        }
        StringBuilder json = new StringBuilder("\"");
        for (char c : valor.toCharArray()) {
            switch (c) {
                case '"' -> json.append("\\\"");
                case '\\' -> json.append("\\\\");
                case '\n' -> json.append("\\n");
                case '\r' -> json.append("\\r");
                case '\t' -> json.append("\\t");
                default -> {
                    if (c < 0x20) {
                        json.append(String.format("\\u%04x", (int) c));
                    } else {
                        json.append(c);
                    }
                }
            }
        }
        return json.append('"').toString();
    }

    private String lerCampo(String json, String campo) {
        if (json == null) {
            return null;
        }
        Pattern padrao = Pattern.compile("\"" + campo + "\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"");
        Matcher achou = padrao.matcher(json);
        return achou.find() ? achou.group(1) : null;
    }
}
