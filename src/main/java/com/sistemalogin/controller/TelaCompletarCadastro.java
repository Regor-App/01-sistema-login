package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.ErroServidorException;
import com.sistemalogin.model.Usuario;
import com.sistemalogin.model.Validacao;

import java.time.LocalDate;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class TelaCompletarCadastro extends Tela {

    private Usuario conta;

    public TelaCompletarCadastro(LoginApp app, Usuario conta) {
        super(app);
        this.conta = conta;
    }

    @Override
    public String getIlustracao() {
        return "completar-cadastro";
    }

    @Override
    public Parent getLayout() {
        Label titulo = criarTitulo("Complete seu cadastro");
        Label subtitulo = criarSubtitulo("Você entrou com o Google. Falta só a sua data de nascimento.");

        CampoData campoData = new CampoData();

        Label mensagem = criarMensagem();

        Button btnConcluir = criarBotaoPrincipal("Concluir cadastro");
        btnConcluir.setOnAction(e -> {
            String textoData = campoData.getTexto();
            LocalDate dataNascimento = campoData.getData();

            if (textoData.isEmpty()) {
                mensagem.setText("Preencha a data de nascimento.");
            } else if (dataNascimento == null) {
                mensagem.setText("Data de nascimento inválida. Use dd/mm/aaaa.");
            } else if (!Validacao.dataNascimentoValida(dataNascimento)) {
                mensagem.setText("A data de nascimento não pode ser no futuro nem antes de 1900.");
            } else if (!Validacao.temIdadeMinima(dataNascimento)) {
                mensagem.setText("Você precisa ter " + Validacao.IDADE_MINIMA + " anos ou mais para usar o Regor.");
                marcarErro(campoData);
            } else {
                try {
                    app.getRepositorio().completarCadastro(conta, dataNascimento);
                    mostrarSucesso(mensagem, "Cadastro concluído! Login realizado com sucesso!");
                } catch (ErroServidorException erro) {
                    mensagem.setText(erro.getMessage());
                }
            }
        });

        Button btnOutraConta = criarLink("Usar outra conta");
        btnOutraConta.setOnAction(e -> app.mostrarTelaLogin());

        VBox cabecalho = new VBox(8, titulo, subtitulo);

        VBox formulario = new VBox(14,
                criarCartaoDaConta(),
                new VBox(6,
                        criarGrupo("Data de nascimento", campoData),
                        criarDica("Você precisa ter " + Validacao.IDADE_MINIMA + " anos ou mais.")),
                btnConcluir,
                mensagem);

        return criarColuna(cabecalho, formulario, criarLinhaLink("Não é você?", btnOutraConta));
    }

    private HBox criarCartaoDaConta() {
        String nome = conta.getNomeCompleto();
        Label letra = new Label(nome.substring(0, 1).toUpperCase());
        letra.getStyleClass().add("avatar-letra");
        StackPane avatar = new StackPane(letra);
        avatar.getStyleClass().add("avatar");

        Label textoNome = new Label(nome);
        textoNome.getStyleClass().add("conta-nome");
        Label textoEmail = new Label(conta.getEmail());
        textoEmail.getStyleClass().add("conta-email");
        VBox textos = new VBox(1, textoNome, textoEmail);
        textos.setAlignment(Pos.CENTER_LEFT);

        Region espaco = new Region();
        HBox.setHgrow(espaco, Priority.ALWAYS);

        HBox cartao = new HBox(12, avatar, textos, espaco, criarLogoGoogle());
        cartao.getStyleClass().add("conta-google");
        cartao.setAlignment(Pos.CENTER_LEFT);
        return cartao;
    }
}
