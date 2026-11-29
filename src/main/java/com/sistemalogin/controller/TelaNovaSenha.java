package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.RecuperacaoSenha;
import com.sistemalogin.model.Validacao;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TelaNovaSenha extends Tela {

    private RecuperacaoSenha recuperacao;

    public TelaNovaSenha(LoginApp app, RecuperacaoSenha recuperacao) {
        super(app);
        this.recuperacao = recuperacao;
    }

    @Override
    public String getIlustracao() {
        return "nova-senha";
    }

    @Override
    public Parent getLayout() {
        HBox etapa = criarEtapa(3);

        Label titulo = criarTitulo("Criar nova senha");
        Label subtitulo = criarSubtitulo("Escolha uma senha que você ainda não usou aqui.");

        CampoSenha campoSenha = new CampoSenha("Digite a nova senha");
        CampoSenha campoConfirmar = new CampoSenha("Digite a nova senha de novo");

        Label mensagem = criarMensagem();

        Button btnAlterar = criarBotaoPrincipal("Alterar senha");
        btnAlterar.setOnAction(e -> {
            String senha = campoSenha.getText();
            String confirmar = campoConfirmar.getText();

            if (senha.isEmpty() || confirmar.isEmpty()) {
                mensagem.setText("Preencha todos os campos.");
            } else if (!Validacao.senhaValida(senha)) {
                mensagem.setText("A senha precisa ter pelo menos " + Validacao.TAMANHO_MINIMO_SENHA + " caracteres.");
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

        VBox cabecalho = new VBox(10, etapa, titulo, subtitulo);

        VBox formulario = new VBox(14,
                criarGrupo("Nova senha", campoSenha),
                criarDica("Mínimo de " + Validacao.TAMANHO_MINIMO_SENHA + " caracteres."),
                criarGrupo("Confirmar nova senha", campoConfirmar),
                btnAlterar,
                mensagem);

        return criarColuna(cabecalho, formulario, linhaLogin);
    }
}
