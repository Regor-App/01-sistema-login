package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.RecuperacaoSenha;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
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
        Label naoRecebeu = new Label("Não recebeu?");
        naoRecebeu.getStyleClass().add("texto-link");
        Region espaco = new Region();
        HBox.setHgrow(espaco, Priority.ALWAYS);
        HBox linhaReenviar = new HBox(naoRecebeu, espaco, btnReenviar);
        linhaReenviar.setAlignment(Pos.CENTER_LEFT);

        VBox cabecalho = new VBox(8, titulo, subtitulo);

        VBox formulario = new VBox(14,
                aviso,
                criarGrupo("Código de verificação", campoCodigo),
                linhaReenviar,
                btnVerificar,
                mensagem);

        return criarColuna(criarTopo(2, app::mostrarTelaEsqueciSenha), cabecalho, formulario,
                criarLinkVoltar("Usar outro e-mail", app::mostrarTelaEsqueciSenha));
    }
}
