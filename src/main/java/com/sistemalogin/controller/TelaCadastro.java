package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.Usuario;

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

        // Mostra o resultado do cadastro na tela
        Label mensagem = new Label();

        Button btnSalvar = new Button("Cadastrar");
        btnSalvar.setOnAction(e -> {
            String nome = campoNome.getText().trim();
            String email = campoEmail.getText().trim();
            String senha = campoSenha.getText();

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                mensagem.setText("Preencha todos os campos.");
            } else if (app.getRepositorio().cadastrar(new Usuario(nome, email, senha))) {
                mensagem.setText("Conta criada! Volte para o login.");
                campoNome.clear();
                campoEmail.clear();
                campoSenha.clear();
            } else {
                mensagem.setText("Já existe uma conta com este e-mail.");
            }
        });

        Button btnVoltar = new Button("Voltar para Login");
        btnVoltar.setOnAction(e -> app.mostrarTelaLogin());

        layout.getChildren().addAll(titulo, campoNome, campoEmail, campoSenha, btnSalvar, btnVoltar, mensagem);
        return layout;
    }
}