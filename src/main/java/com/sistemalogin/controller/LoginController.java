package com.sistemalogin.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
public class LoginController {

    @FXML
    private TextField campoEmail;

    @FXML
    private PasswordField campoSenha;

    @FXML
    private TextField campoSenhaVisivel;

    @FXML
    private Label mensagem;

    private boolean senhaVisivel = false;

    @FXML
    private void entrar() {

        String usuario = campoEmail.getText().trim();
        String senha = campoSenha.getText();

        if (senhaVisivel) {
            senha = campoSenhaVisivel.getText();
        }

        if (usuario.isEmpty() || senha.isEmpty()) {
            mensagem.setText("Preencha todos os campos.");
            return;
        }

        if (usuario.equals("root") && senha.equals("toor")) {
            mensagem.setText("Login realizado com sucesso!");
        } else {
            mensagem.setText("Usuário ou senha incorretos.");
        }
    }

    @FXML
    private void alternarSenha() {

        senhaVisivel = !senhaVisivel;

        if (senhaVisivel) {

            campoSenhaVisivel.setText(campoSenha.getText());

            campoSenha.setVisible(false);
            campoSenha.setManaged(false);

            campoSenhaVisivel.setVisible(true);
            campoSenhaVisivel.setManaged(true);

        } else {

            campoSenha.setText(campoSenhaVisivel.getText());

            campoSenhaVisivel.setVisible(false);
            campoSenhaVisivel.setManaged(false);

            campoSenha.setVisible(true);
            campoSenha.setManaged(true);
        }
    }

    @FXML
    private void esqueceuSenha() {
        System.out.println("Recuperação de senha");
    }

    @FXML
    private void cadastrar() throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/com/sistemalogin/view/cadastro.fxml"
                )
        );

        Scene scene = new Scene(loader.load(), 1366, 768);

        Stage stage =
                (Stage) campoEmail.getScene().getWindow();

        stage.setScene(scene);
    }
}
