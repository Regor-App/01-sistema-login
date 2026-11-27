package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.RecuperacaoSenha;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Passo 3 da recuperação de senha: a pessoa escolhe a nova senha.
 */
public class TelaNovaSenha extends Tela {

    private RecuperacaoSenha recuperacao;

    public TelaNovaSenha(LoginApp app, RecuperacaoSenha recuperacao) {
        super(app);
        this.recuperacao = recuperacao;
    }

    @Override
    public Parent getLayout() {
        Label etapa = new Label("03/03");
        etapa.getStyleClass().add("etapa");

        Label titulo = criarTitulo("Criar nova senha");
        Label subtitulo = criarSubtitulo("Escolha uma senha que você ainda não usou aqui.");

        PasswordField campoSenha = new PasswordField();
        campoSenha.setPromptText("Digite a nova senha");

        PasswordField campoConfirmar = new PasswordField();
        campoConfirmar.setPromptText("Digite a nova senha de novo");

        Label mensagem = criarMensagem();

        Button btnAlterar = criarBotaoPrincipal("Alterar senha");
        btnAlterar.setOnAction(e -> {
            String senha = campoSenha.getText();
            String confirmar = campoConfirmar.getText();

            if (senha.isEmpty() || confirmar.isEmpty()) {
                mensagem.setText("Preencha todos os campos.");
            } else if (!senha.equals(confirmar)) {
                mensagem.setText("As senhas não são iguais.");
            } else {
                recuperacao.trocarSenha(senha);
                app.mostrarTelaSenhaAlterada();
            }
        });

        Button btnVoltar = criarLink("Voltar para o login");
        btnVoltar.setOnAction(e -> app.mostrarTelaLogin());
        HBox linhaLogin = criarLinhaLink("Lembrou a senha?", btnVoltar);

        VBox cabecalho = new VBox(6, etapa, titulo, subtitulo);

        VBox formulario = new VBox(14,
                criarGrupo("Nova senha", campoSenha),
                criarGrupo("Confirmar nova senha", campoConfirmar),
                btnAlterar,
                mensagem);

        return criarColuna(cabecalho, formulario, linhaLogin);
    }
}
