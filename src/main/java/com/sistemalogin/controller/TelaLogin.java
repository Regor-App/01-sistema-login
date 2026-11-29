package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TelaLogin extends Tela {

    public TelaLogin(LoginApp app) {
        super(app);
    }

    @Override
    public Parent getLayout() {
        Label titulo = criarTitulo("Entrar");
        Label subtitulo = criarSubtitulo("Que bom ver você de novo.");

        TextField campoLogin = new TextField();
        campoLogin.setPromptText("voce@exemplo.com ou seu_usuario");

        CampoSenha campoSenha = new CampoSenha("Digite sua senha");

        Label mensagem = criarMensagem();

        Button btnEntrar = criarBotaoPrincipal("Entrar");
        btnEntrar.setOnAction(e -> {
            System.out.println("Tentando logar com: " + campoLogin.getText());

            String login = campoLogin.getText().trim();
            String senha = campoSenha.getText();

            if (login.isEmpty() || senha.isEmpty()) {
                mensagem.setText("Preencha todos os campos.");
            } else if (app.getRepositorio().autenticar(login, senha) != null) {
                mensagem.setText("Login realizado com sucesso!");
            } else {
                mensagem.setText("Usuário ou senha incorretos.");
            }
        });

        Button btnEsqueci = criarLink("Esqueceu a senha?");
        btnEsqueci.setOnAction(e -> app.mostrarTelaEsqueciSenha());
        HBox linhaEsqueci = new HBox(btnEsqueci);
        linhaEsqueci.setAlignment(Pos.CENTER_RIGHT);

        Button btnIrCadastro = criarLink("Cadastre-se");
        btnIrCadastro.setOnAction(e -> app.mostrarTelaCadastro());
        HBox linhaCadastro = criarLinhaLink("Ainda não tem conta?", btnIrCadastro);

        VBox cabecalho = new VBox(6, titulo, subtitulo);

        VBox formulario = new VBox(14,
                criarGrupo("E-mail ou nome de usuário", campoLogin),
                criarGrupo("Senha", campoSenha),
                linhaEsqueci,
                btnEntrar,
                mensagem);

        return criarColuna(cabecalho, formulario, linhaCadastro);
    }
}
