package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.AutenticadorGoogle;
import com.sistemalogin.model.ErroServidorException;
import com.sistemalogin.model.Usuario;
import com.sistemalogin.model.Validacao;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Janela integrada para escolher ou informar uma conta Google quando o
 * GOOGLE_CLIENT_ID não estiver configurado, ou redirecionar para o navegador
 * quando o OAuth2 real estiver configurado.
 */
public final class DialogoContaGoogle {

    private DialogoContaGoogle() {
    }

    public static void iniciarFluxo(LoginApp app, Node origem, Button botaoGoogle, Label mensagem,
                                    java.util.function.Consumer<Usuario> aoConcluir) {
        if (AutenticadorGoogle.oauthConfigurado()) {
            String textoOriginal = botaoGoogle.getText();
            botaoGoogle.setDisable(true);
            botaoGoogle.setText("Conectando no navegador...");
            mensagem.setText("");

            Thread tarefa = new Thread(() -> {
                try {
                    Usuario conta = app.getRepositorio().entrarComGoogle();
                    Platform.runLater(() -> {
                        botaoGoogle.setDisable(false);
                        botaoGoogle.setText(textoOriginal);
                        aoConcluir.accept(conta);
                    });
                } catch (ErroServidorException erro) {
                    Platform.runLater(() -> {
                        botaoGoogle.setDisable(false);
                        botaoGoogle.setText(textoOriginal);
                        mensagem.setText(erro.getMessage());
                    });
                } catch (RuntimeException erro) {
                    Platform.runLater(() -> {
                        botaoGoogle.setDisable(false);
                        botaoGoogle.setText(textoOriginal);
                        mensagem.setText("Não foi possível concluir o login com o Google.");
                    });
                }
            }, "google-oauth-thread");
            tarefa.setDaemon(true);
            tarefa.start();
            return;
        }

        abrirDialogoLocal(app, origem, mensagem, aoConcluir);
    }

    private static void abrirDialogoLocal(LoginApp app, Node origem, Label mensagemTela,
                                          java.util.function.Consumer<Usuario> aoConcluir) {
        Stage dialogo = new Stage();
        dialogo.initModality(Modality.APPLICATION_MODAL);
        if (origem != null && origem.getScene() != null && origem.getScene().getWindow() != null) {
            dialogo.initOwner(origem.getScene().getWindow());
        }
        dialogo.setTitle("Conectar com o Google — Regor");
        dialogo.setResizable(false);

        HBox cabecalhoGoogle = new HBox(10, criarLogoGoogle(), criarTextoCabecalho());
        cabecalhoGoogle.setAlignment(Pos.CENTER_LEFT);

        Label subtitulo = new Label("Informe os dados da sua conta Google para entrar ou criar sua conta no Regor.");
        subtitulo.getStyleClass().add("subtitulo");
        subtitulo.setWrapText(true);

        TextField campoNome = new TextField();
        campoNome.setPromptText("Seu nome completo");

        TextField campoEmail = new TextField();
        campoEmail.setPromptText("seuemail@gmail.com");

        Label erroLocal = new Label();
        erroLocal.getStyleClass().add("mensagem");
        erroLocal.setWrapText(true);
        erroLocal.managedProperty().bind(erroLocal.textProperty().isNotEmpty());

        Button btnContinuar = new Button("Continuar");
        btnContinuar.getStyleClass().add("botao-principal");
        btnContinuar.setMaxWidth(Double.MAX_VALUE);

        Button btnCancelar = new Button("Cancelar");
        btnCancelar.getStyleClass().add("botao-google");
        btnCancelar.setMaxWidth(Double.MAX_VALUE);
        btnCancelar.setOnAction(e -> dialogo.close());

        HBox botoes = new HBox(12, btnCancelar, btnContinuar);
        HBox.setHgrow(btnCancelar, Priority.ALWAYS);
        HBox.setHgrow(btnContinuar, Priority.ALWAYS);

        btnContinuar.setOnAction(e -> {
            String nome = campoNome.getText().trim();
            String email = campoEmail.getText().trim();

            if (nome.isEmpty() || email.isEmpty()) {
                erroLocal.setText("Preencha seu nome e seu e-mail do Google.");
                return;
            }
            if (!Validacao.emailValido(email)) {
                erroLocal.setText("Informe um endereço de e-mail válido.");
                return;
            }

            try {
                String googleId = "local-google-" + email.toLowerCase();
                Usuario conta = app.getRepositorio().entrarComGoogle(nome, email, googleId);
                dialogo.close();
                aoConcluir.accept(conta);
            } catch (ErroServidorException erro) {
                erroLocal.setText(erro.getMessage());
                mensagemTela.setText(erro.getMessage());
            }
        });

        VBox conteudo = new VBox(16,
                cabecalhoGoogle,
                subtitulo,
                criarCampo("Nome da conta Google", campoNome),
                criarCampo("E-mail do Google", campoEmail),
                erroLocal,
                botoes);
        conteudo.getStyleClass().add("lado-formulario");
        conteudo.setStyle("-fx-padding: 28px 32px 28px 32px; -fx-background-radius: 20px;");
        conteudo.setPrefWidth(420);

        Scene cena = new Scene(conteudo);
        String css = LoginApp.class.getResource("css/login.css").toExternalForm();
        cena.getStylesheets().add(css);
        dialogo.setScene(cena);
        dialogo.showAndWait();
    }

    private static Label criarTextoCabecalho() {
        Label titulo = new Label("Entrar com o Google");
        titulo.getStyleClass().add("titulo");
        titulo.setStyle("-fx-font-size: 22px;");
        return titulo;
    }

    private static VBox criarCampo(String rotuloTexto, Control campo) {
        Label rotulo = new Label(rotuloTexto);
        rotulo.getStyleClass().add("label-campo");
        campo.getStyleClass().add("campo");
        campo.setMaxWidth(Double.MAX_VALUE);
        return new VBox(6, rotulo, campo);
    }

    private static Group criarLogoGoogle() {
        String[][] partes = {
                {"#FFC107", "M43.6 20.1H42V20H24v8h11.3c-1.6 4.7-6.1 8-11.3 8-6.6 0-12-5.4-12-12s5.4-12 12-12c3.1 0 5.8 1.2 8 3l5.7-5.7C34 6.1 29.3 4 24 4 13 4 4 13 4 24s9 20 20 20 20-9 20-20c0-1.3-.1-2.6-.4-3.9z"},
                {"#FF3D00", "M6.3 14.7l6.6 4.8C14.7 15.1 19 12 24 12c3.1 0 5.8 1.2 8 3l5.7-5.7C34 6.1 29.3 4 24 4 16.3 4 9.7 8.3 6.3 14.7z"},
                {"#4CAF50", "M24 44c5.2 0 9.9-2 13.4-5.2l-6.2-5.2C29.2 35.1 26.7 36 24 36c-5.2 0-9.6-3.3-11.3-7.9l-6.5 5C9.5 39.6 16.2 44 24 44z"},
                {"#1976D2", "M43.6 20.1H42V20H24v8h11.3c-.8 2.2-2.2 4.2-4.1 5.6l6.2 5.2C37 39.2 44 34 44 24c0-1.3-.1-2.6-.4-3.9z"}
        };
        Group desenho = new Group();
        for (String[] parte : partes) {
            SVGPath caminho = new SVGPath();
            caminho.setFill(Color.web(parte[0]));
            caminho.setContent(parte[1]);
            desenho.getChildren().add(caminho);
        }
        desenho.setScaleX(0.55);
        desenho.setScaleY(0.55);
        return new Group(desenho);
    }
}
