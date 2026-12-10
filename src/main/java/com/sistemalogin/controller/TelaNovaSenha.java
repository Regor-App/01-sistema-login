package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.ErroServidorException;
import com.sistemalogin.model.RecuperacaoSenha;
import com.sistemalogin.model.Validacao;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class TelaNovaSenha extends Tela {

    private final RecuperacaoSenha recuperacao;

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
        Label titulo = criarTitulo("Criar nova senha");
        Label subtitulo = criarSubtitulo("Escolha uma senha que você ainda não usou aqui.");

        CampoSenha campoSenha = new CampoSenha("Digite a nova senha");
        MedidorSenha medidor = new MedidorSenha();
        campoSenha.textProperty().addListener((obs, antigo, atual) -> medidor.atualizar(atual));

        CampoSenha campoConfirmar = new CampoSenha("Repita a nova senha");

        Label mensagem = criarMensagem();

        Button btnAlterar = criarBotaoPrincipal("Alterar senha");
        btnAlterar.setOnAction(e -> {
            String senha = campoSenha.getText();
            String confirmar = campoConfirmar.getText();

            if (senha.isEmpty() || confirmar.isEmpty()) {
                mensagem.setText("Preencha todos os campos.");
            } else if (!Validacao.senhaValida(senha)) {
                mensagem.setText("A senha precisa ter pelo menos " + Validacao.TAMANHO_MINIMO_SENHA + " caracteres.");
                marcarErro(campoSenha);
            } else if (!senha.equals(confirmar)) {
                mensagem.setText("As senhas não são iguais.");
                marcarErro(campoConfirmar);
            } else {
                try {
                    app.getRepositorio().redefinirSenha(recuperacao, senha);
                    app.mostrarTelaSenhaAlterada();
                } catch (ErroServidorException erro) {
                    mensagem.setText(erro.getMessage());
                }
            }
        });

        VBox cabecalho = new VBox(8, titulo, subtitulo);

        VBox formulario = new VBox(14,
                new VBox(10, criarGrupo("Nova senha", campoSenha), medidor),
                criarGrupo("Confirmar nova senha", campoConfirmar),
                btnAlterar,
                mensagem);

        Button btnLogin = criarLink("Voltar para o login");
        btnLogin.setOnAction(e -> app.mostrarTelaLogin());

        return criarColuna(criarTopo(3, () -> app.mostrarTelaCodigo(recuperacao)), cabecalho, formulario,
                criarLinhaLink("Lembrou a senha?", btnLogin));
    }
}
