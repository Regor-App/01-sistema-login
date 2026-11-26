package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class TelaCadastro {

    private LoginApp app;

    public TelaCadastro(LoginApp app) {
        this.app = app;
    }

    public Parent getLayout() {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));

        Label titulo = new Label("Criar Conta");
        TextField campoNome = new TextField();
        campoNome.setPromptText("Nome completo");

        TextField campoEmail = new TextField();
        campoEmail.setPromptText("E-mail");

        PasswordField campoSenha = new PasswordField();
        campoSenha.setPromptText("Senha");

        Button btnSalvar = new Button("Cadastrar");
        btnSalvar.setOnAction(e -> {
            System.out.println("Usuário cadastrado: " + campoNome.getText());
            // Após cadastrar, já volta para o login
            app.mostrarTelaLogin();
        });

        Button btnVoltar = new Button("Voltar para Login");
        btnVoltar.setOnAction(e -> app.mostrarTelaLogin());

        layout.getChildren().addAll(titulo, campoNome, campoEmail, campoSenha, btnSalvar, btnVoltar);
        return layout;
    }
}