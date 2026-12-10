package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.ErroServidorException;
import com.sistemalogin.model.RecuperacaoSenha;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class TelaCodigo extends Tela {

    private final RecuperacaoSenha recuperacao;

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

        String textoAviso = recuperacao.isEnviadoPorEmail()
                ? "Enviamos o código de 6 dígitos para o seu e-mail (" + email + "). Confira também a caixa de spam."
                : "Código de recuperação gerado no banco de dados: " + recuperacao.getCodigo() + " (válido por 15 min).";
        Label aviso = new Label(textoAviso);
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
                return;
            }

            try {
                if (app.getRepositorio().validarCodigoRecuperacao(recuperacao, digitado)) {
                    app.mostrarTelaNovaSenha(recuperacao);
                } else {
                    mensagem.setText("Código incorreto ou expirado.");
                    marcarErro(campoCodigo);
                }
            } catch (ErroServidorException erro) {
                mensagem.setText(erro.getMessage());
            }
        });

        Button btnReenviar = criarLink("Reenviar código");
        btnReenviar.setOnAction(e -> {
            try {
                RecuperacaoSenha novo = app.getRepositorio().iniciarRecuperacaoSenha(email);
                if (novo != null) {
                    app.mostrarTelaCodigo(novo);
                }
            } catch (ErroServidorException erro) {
                mensagem.setText(erro.getMessage());
            }
        });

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
