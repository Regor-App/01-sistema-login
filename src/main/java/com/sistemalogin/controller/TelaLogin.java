package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class TelaLogin {

    private LoginApp app;

    public TelaLogin(LoginApp app) {
        this.app = app;
    }

    public Parent getLayout() {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));

        Label titulo = new Label("Fazer Login");
        TextField campoEmail = new TextField();
        campoEmail.setPromptText("E-mail");

        PasswordField campoSenha = new PasswordField();
        campoSenha.setPromptText("Senha");

        // Mostra o resultado do login na tela
        Label mensagem = new Label();

        Button btnEntrar = new Button("Entrar");
        btnEntrar.setOnAction(e -> {
            System.out.println("Tentando logar com: " + campoEmail.getText());

            String usuario = campoEmail.getText().trim();
            String senha = campoSenha.getText();

            // Confere a conta na lista de usuários cadastrados
            if (usuario.isEmpty() || senha.isEmpty()) {
                mensagem.setText("Preencha todos os campos.");
            } else if (app.getRepositorio().autenticar(usuario, senha) != null) {
                mensagem.setText("Login realizado com sucesso!");
            } else {
                mensagem.setText("Usuário ou senha incorretos.");
            }
        });

        Button btnIrCadastro = new Button("Não tem conta? Cadastre-se");
        // Chama o método do LoginApp para trocar a tela
        btnIrCadastro.setOnAction(e -> app.mostrarTelaCadastro());

        layout.getChildren().addAll(titulo, campoEmail, campoSenha, btnEntrar, btnIrCadastro, mensagem);
        return layout;
    }
}