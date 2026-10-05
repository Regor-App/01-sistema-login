package com.sistemalogin.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class CadastroController {

    @FXML
    private TextField campoNome;

    @FXML
    private TextField campoEmail;

    @FXML
    private PasswordField campoSenha;

    @FXML
    private PasswordField campoConfirmarSenha;

    @FXML
    private TextField campoSenhaVisivel;

    @FXML
    private Label mensagem;

    private boolean senhaVisivel = false;

    @FXML
    private void cadastrar() {

        String nome = campoNome.getText().trim();
        String email = campoEmail.getText().trim();

        String senha;

        if (senhaVisivel) {
            senha = campoSenhaVisivel.getText();
        } else {
            senha = campoSenha.getText();
        }

        String confirmarSenha = campoConfirmarSenha.getText();

        if (nome.isEmpty()
                || email.isEmpty()
                || senha.isEmpty()
                || confirmarSenha.isEmpty()) {

            mensagem.setText("Preencha todos os campos.");
            return;
        }

        if (!senha.equals(confirmarSenha)) {
            mensagem.setText("As senhas não coincidem.");
            return;
        }

        if (senha.length() < 6) {
            mensagem.setText("A senha deve ter pelo menos 6 caracteres.");
            return;
        }

        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);

        mensagem.setText("Conta criada com sucesso!");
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
    private void voltarLogin() throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/com/sistemalogin/view/login.fxml"
                )
        );

        Scene scene = new Scene(loader.load(), 1366, 768);

        Stage stage =
                (Stage) campoNome.getScene().getWindow();

        stage.setScene(scene);
    }
}