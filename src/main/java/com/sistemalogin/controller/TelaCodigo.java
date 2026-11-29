package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.RecuperacaoSenha;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TelaCodigo extends Tela {

    private RecuperacaoSenha recuperacao;

    public TelaCodigo(LoginApp app, RecuperacaoSenha recuperacao) {
        super(app);
        this.recuperacao = recuperacao;
    }

    @Override
    public String getIlustracao() {
        return "codigo";
    }

    @Override
    public Parent getLayout() {
        HBox etapa = criarEtapa(2);

        String email = recuperacao.getUsuario().getEmail();
        Label titulo = criarTitulo("Digite o código");
        Label subtitulo = criarSubtitulo("Digite o código de 6 dígitos da conta " + email + ".");

        Label aviso = new Label("Por enquanto o app não manda e-mail. Seu código é "
                + recuperacao.getCodigo() + ".");
        aviso.getStyleClass().add("aviso");
        aviso.setWrapText(true);
        aviso.setMaxWidth(Double.MAX_VALUE);

        CampoCodigo campoCodigo = new CampoCodigo();

        Label mensagem = criarMensagem();

        Button btnVerificar = criarBotaoPrincipal("Verificar código");
        btnVerificar.setOnAction(e -> {
            String digitado = campoCodigo.getText();

            if (digitado.isEmpty()) {
                mensagem.setText("Digite o código.");
            } else if (recuperacao.codigoConfere(digitado)) {
                app.mostrarTelaNovaSenha(recuperacao);
            } else {
                mensagem.setText("Código incorreto.");
            }
        });

        Button btnReenviar = criarLink("Reenviar código");
        btnReenviar.setOnAction(e ->
                app.mostrarTelaCodigo(new RecuperacaoSenha(recuperacao.getUsuario())));
        HBox linhaReenviar = criarLinhaLink("Não recebeu?", btnReenviar);

        VBox cabecalho = new VBox(10, etapa, titulo, subtitulo);

        VBox formulario = new VBox(14,
                aviso,
                criarGrupo("Código de verificação", campoCodigo),
                btnVerificar,
                mensagem);

        return criarColuna(cabecalho, formulario, linhaReenviar);
    }
}
