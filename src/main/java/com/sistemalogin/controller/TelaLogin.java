package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.ErroServidorException;

import javafx.geometry.Insets;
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

        TextField campoUsername = new TextField();
        campoUsername.setPromptText("seu_usuario ou voce@exemplo.com");

        CampoSenha campoSenha = new CampoSenha("Digite sua senha");

        Label mensagem = criarMensagem();

        Button btnEntrar = criarBotaoPrincipal("Entrar");
        btnEntrar.setOnAction(e -> {
            String username = campoUsername.getText().trim();
            String senha = campoSenha.getText();

            if (username.isEmpty() || senha.isEmpty()) {
                mensagem.setText("Preencha todos os campos.");
                return;
            }

            try {
                if (app.getRepositorio().autenticar(username, senha) != null) {
                    mostrarSucesso(mensagem, "Login realizado com sucesso!");
                } else {
                    mensagem.setText("Usuário ou senha incorretos.");
                    marcarErro(campoSenha);
                }
            } catch (ErroServidorException erro) {
                mensagem.setText(erro.getMessage());
            }
        });

        Button btnEsqueci = criarLink("Esqueceu a senha?");
        btnEsqueci.setOnAction(e -> app.mostrarTelaEsqueciSenha());
        HBox linhaEsqueci = new HBox(btnEsqueci);
        linhaEsqueci.setAlignment(Pos.CENTER_RIGHT);

        Button btnIrCadastro = criarLink("Cadastre-se");
        btnIrCadastro.setOnAction(e -> app.mostrarTelaCadastro());
        HBox linhaCadastro = criarLinhaLink("Ainda não tem conta?", btnIrCadastro);

        VBox cabecalho = new VBox(8, titulo, subtitulo);

        VBox formulario = new VBox(14,
                criarGrupo("Nome de usuário ou e-mail", campoUsername),
                criarGrupo("Senha", campoSenha),
                linhaEsqueci,
                btnEntrar,
                mensagem,
                criarEntrarComGoogle(mensagem));
        linhaEsqueci.setPadding(new Insets(-8, 0, -4, 0));

        return criarColuna(cabecalho, formulario, linhaCadastro);
    }
}
