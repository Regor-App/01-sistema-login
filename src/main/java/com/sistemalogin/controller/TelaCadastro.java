package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.Usuario;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TelaCadastro extends Tela {

    public TelaCadastro(LoginApp app) {
        super(app); // guarda o app na classe Tela
    }

    @Override
    public Parent getLayout() {
        Label titulo = criarTitulo("Criar conta");
        Label subtitulo = criarSubtitulo("Preencha seus dados para começar.");

        TextField campoNome = new TextField();
        campoNome.setPromptText("Seu nome");

        TextField campoEmail = new TextField();
        campoEmail.setPromptText("voce@exemplo.com");

        PasswordField campoSenha = new PasswordField();
        campoSenha.setPromptText("Crie uma senha");

        PasswordField campoConfirmar = new PasswordField();
        campoConfirmar.setPromptText("Digite a senha de novo");

        // Mostra o resultado do cadastro na tela
        Label mensagem = criarMensagem();

        Button btnSalvar = criarBotaoPrincipal("Cadastrar");
        btnSalvar.setOnAction(e -> {
            String nome = campoNome.getText().trim();
            String email = campoEmail.getText().trim();
            String senha = campoSenha.getText();
            String confirmar = campoConfirmar.getText();

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty() || confirmar.isEmpty()) {
                mensagem.setText("Preencha todos os campos.");
            } else if (!senha.equals(confirmar)) {
                mensagem.setText("As senhas não são iguais.");
            } else if (app.getRepositorio().cadastrar(new Usuario(nome, email, senha))) {
                mensagem.setText("Conta criada! Volte para o login.");
                campoNome.clear();
                campoEmail.clear();
                campoSenha.clear();
                campoConfirmar.clear();
            } else {
                mensagem.setText("Já existe uma conta com este e-mail.");
            }
        });

        Button btnVoltar = criarLink("Entrar");
        btnVoltar.setOnAction(e -> app.mostrarTelaLogin());
        HBox linhaLogin = criarLinhaLink("Já tem conta?", btnVoltar);

        VBox cabecalho = new VBox(6, titulo, subtitulo);

        VBox formulario = new VBox(14,
                criarGrupo("Nome completo", campoNome),
                criarGrupo("E-mail", campoEmail),
                criarGrupo("Senha", campoSenha),
                criarGrupo("Confirmar senha", campoConfirmar),
                btnSalvar,
                mensagem);

        return criarColuna(cabecalho, formulario, linhaLogin);
    }
}
