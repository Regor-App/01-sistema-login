package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.RecuperacaoSenha;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Passo 2 da recuperação de senha: a pessoa digita o código de 6 dígitos.
 */
public class TelaCodigo extends Tela {

    private RecuperacaoSenha recuperacao;

    public TelaCodigo(LoginApp app, RecuperacaoSenha recuperacao) {
        super(app);
        this.recuperacao = recuperacao;
    }

    @Override
    public Parent getLayout() {
        Label etapa = new Label("02/03");
        etapa.getStyleClass().add("etapa");

        String email = recuperacao.getUsuario().getEmail();
        Label titulo = criarTitulo("Digite o código");
        Label subtitulo = criarSubtitulo("Digite o código de 6 dígitos da conta " + email + ".");

        // O app ainda não manda e-mail, então o código aparece aqui
        Label aviso = new Label("Por enquanto o app não manda e-mail. Seu código é "
                + recuperacao.getCodigo() + ".");
        aviso.getStyleClass().add("aviso");
        aviso.setWrapText(true);
        aviso.setMaxWidth(Double.MAX_VALUE);

        TextField campoCodigo = new TextField();
        campoCodigo.setPromptText("000000");

        Label mensagem = criarMensagem();

        Button btnVerificar = criarBotaoPrincipal("Verificar código");
        btnVerificar.setOnAction(e -> {
            String digitado = campoCodigo.getText().trim();

            if (digitado.isEmpty()) {
                mensagem.setText("Digite o código.");
            } else if (recuperacao.codigoConfere(digitado)) {
                app.mostrarTelaNovaSenha(recuperacao);
            } else {
                mensagem.setText("Código incorreto.");
            }
        });

        // Sorteia um código novo para a mesma conta
        Button btnReenviar = criarLink("Reenviar código");
        btnReenviar.setOnAction(e ->
                app.mostrarTelaCodigo(new RecuperacaoSenha(recuperacao.getUsuario())));
        HBox linhaReenviar = criarLinhaLink("Não recebeu?", btnReenviar);

        VBox cabecalho = new VBox(6, etapa, titulo, subtitulo);

        VBox formulario = new VBox(14,
                aviso,
                criarGrupo("Código de verificação", campoCodigo),
                btnVerificar,
                mensagem);

        return criarColuna(cabecalho, formulario, linhaReenviar);
    }
}
