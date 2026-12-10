package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.ErroServidorException;
import com.sistemalogin.model.RecuperacaoSenha;
import com.sistemalogin.model.Validacao;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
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
        Label titulo = criarTitulo("Esqueceu a senha?");
        Label subtitulo = criarSubtitulo("Informe seu e-mail para receber um código de recuperação.");

        TextField campoEmail = new TextField();
        campoEmail.setPromptText("voce@exemplo.com");

        Label mensagem = criarMensagem();

        Button btnEnviar = criarBotaoPrincipal("Enviar código");
        btnEnviar.setOnAction(e -> {
            String email = campoEmail.getText().trim();

            if (email.isEmpty()) {
                mensagem.setText("Preencha o e-mail.");
                return;
            }
            if (!Validacao.emailValido(email)) {
                mensagem.setText("E-mail inválido.");
                return;
            }

            try {
                RecuperacaoSenha recuperacao = app.getRepositorio().iniciarRecuperacaoSenha(email);
                if (recuperacao == null) {
                    mensagem.setText("Não existe conta com este e-mail.");
                } else {
                    app.mostrarTelaCodigo(recuperacao);
                }
            } catch (ErroServidorException erro) {
                mensagem.setText(erro.getMessage());
            }
        });

        VBox cabecalho = new VBox(8, titulo, subtitulo);

        VBox formulario = new VBox(14,
                criarGrupo("E-mail", campoEmail),
                btnEnviar,
                mensagem);

        return criarColuna(criarTopo(1, app::mostrarTelaLogin), cabecalho, formulario,
                criarLinkVoltar("Voltar ao login", app::mostrarTelaLogin));
    }
}
