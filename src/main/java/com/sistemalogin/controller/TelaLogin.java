package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TelaLogin extends Tela {

    public TelaLogin(LoginApp app) {
        super(app); // guarda o app na classe Tela
    }

    @Override
    public Parent getLayout() {
        Label titulo = criarTitulo("Entrar");
        Label subtitulo = criarSubtitulo("Que bom ver você de novo.");

        TextField campoEmail = new TextField();
        campoEmail.setPromptText("voce@exemplo.com");

        PasswordField campoSenha = new PasswordField();
        campoSenha.setPromptText("Digite sua senha");

        // Mostra o resultado do login na tela
        Label mensagem = criarMensagem();

        Button btnEntrar = criarBotaoPrincipal("Entrar");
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

        // Link "Esqueceu a senha?", à direita, embaixo do campo de senha
        Button btnEsqueci = criarLink("Esqueceu a senha?");
        btnEsqueci.setOnAction(e -> app.mostrarTelaEsqueciSenha());
        HBox linhaEsqueci = new HBox(btnEsqueci);
        linhaEsqueci.setAlignment(Pos.CENTER_RIGHT);

        Button btnIrCadastro = criarLink("Cadastre-se");
        // Chama o método do LoginApp para trocar a tela
        btnIrCadastro.setOnAction(e -> app.mostrarTelaCadastro());
        HBox linhaCadastro = criarLinhaLink("Ainda não tem conta?", btnIrCadastro);

        VBox cabecalho = new VBox(6, titulo, subtitulo);

        VBox formulario = new VBox(14,
                criarGrupo("E-mail", campoEmail),
                criarGrupo("Senha", campoSenha),
                linhaEsqueci,
                btnEntrar,
                mensagem);

        return criarColuna(cabecalho, formulario, linhaCadastro);
    }
}
