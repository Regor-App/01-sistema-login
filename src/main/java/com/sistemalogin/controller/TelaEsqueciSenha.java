package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.RecuperacaoSenha;
import com.sistemalogin.model.Usuario;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TelaEsqueciSenha extends Tela {

    public TelaEsqueciSenha(LoginApp app) {
        super(app);
    }

    @Override
    public String getIlustracao() {
        return "esqueceu-senha";
    }

    @Override
    public Parent getLayout() {
        HBox etapa = criarEtapa(1);

        Label titulo = criarTitulo("Esqueceu a senha?");
        Label subtitulo = criarSubtitulo("Informe seu e-mail para receber um código de recuperação.");

        TextField campoEmail = new TextField();
        campoEmail.setPromptText("voce@exemplo.com");

        Label mensagem = criarMensagem();

        Button btnEnviar = criarBotaoPrincipal("Enviar código");
        btnEnviar.setOnAction(e -> {
            String email = campoEmail.getText().trim();
            Usuario usuario = app.getRepositorio().buscarPorEmail(email);

            if (email.isEmpty()) {
                mensagem.setText("Preencha o e-mail.");
            } else if (usuario == null) {
                mensagem.setText("Não existe conta com este e-mail.");
            } else {
                app.mostrarTelaCodigo(new RecuperacaoSenha(usuario));
            }
        });

        Button btnVoltar = criarLink("Voltar para o login");
        btnVoltar.setOnAction(e -> app.mostrarTelaLogin());
        HBox linhaLogin = criarLinhaLink("Lembrou a senha?", btnVoltar);

        VBox cabecalho = new VBox(10, etapa, titulo, subtitulo);

        VBox formulario = new VBox(14,
                criarGrupo("E-mail", campoEmail),
                btnEnviar,
                mensagem);

        return criarColuna(cabecalho, formulario, linhaLogin);
    }
}
