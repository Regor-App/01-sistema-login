package com.sistemalogin;

import com.sistemalogin.controller.Tela;
import com.sistemalogin.controller.TelaCadastro;
import com.sistemalogin.controller.TelaCodigo;
import com.sistemalogin.controller.TelaEsqueciSenha;
import com.sistemalogin.controller.TelaInicio;
import com.sistemalogin.controller.TelaLogin;
import com.sistemalogin.controller.TelaNovaSenha;
import com.sistemalogin.controller.TelaSenhaAlterada;
import com.sistemalogin.model.RecuperacaoSenha;
import com.sistemalogin.model.RepositorioServidor;
import com.sistemalogin.model.RepositorioUsuarios;
import com.sistemalogin.model.Sessao;

import java.nio.file.Path;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.shape.SVGPath;
import javafx.stage.Stage;

public class LoginApp extends Application {

    private static final int LARGURA = 1100;
    private static final int ALTURA = 700;
    private static final double PARTE_DO_FORMULARIO = 0.6;
    private static final String[] PASSOS = {"Informar o e-mail", "Digitar o código", "Criar a nova senha"};
    private static final String ENDERECO_SERVIDOR = "http://127.0.0.1:8081/api/auth";

    private Stage stage;

    private RepositorioUsuarios repositorio = new RepositorioServidor(ENDERECO_SERVIDOR);

    private Sessao sessao = new Sessao(Path.of(System.getProperty("user.home"), ".regor", "sessao.txt"));

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        this.stage.setTitle("Regor");

        if (sessao.estaConectado()) {
            mostrarTelaInicio();
        } else {
            mostrarTelaLogin();
        }
        this.stage.show();
    }

    public RepositorioUsuarios getRepositorio() {
        return repositorio;
    }

    public void entrar() {
        sessao.salvar(repositorio.getToken());
        mostrarTelaInicio();
    }

    public void sair() {
        sessao.apagar();
        mostrarTelaLogin();
    }

    public void mostrarTelaInicio() {
        trocarTela(new TelaInicio(this));
    }

    public void mostrarTelaLogin() {
        trocarTela(new TelaLogin(this));
    }

    public void mostrarTelaCadastro() {
        trocarTela(new TelaCadastro(this));
    }

    public void mostrarTelaEsqueciSenha() {
        trocarTela(new TelaEsqueciSenha(this));
    }

    public void mostrarTelaCodigo(RecuperacaoSenha recuperacao) {
        trocarTela(new TelaCodigo(this, recuperacao));
    }

    public void mostrarTelaNovaSenha(RecuperacaoSenha recuperacao) {
        trocarTela(new TelaNovaSenha(this, recuperacao));
    }

    public void mostrarTelaSenhaAlterada() {
        trocarTela(new TelaSenhaAlterada(this));
    }

    private void trocarTela(Tela tela) {
        StackPane ladoFormulario = new StackPane(tela.getLayout());
        ladoFormulario.getStyleClass().add("lado-formulario");

        Region espaco = new Region();
        VBox.setVgrow(espaco, Priority.ALWAYS);
        VBox conteudoDoPainel = new VBox(criarLogo(), espaco);
        if (tela.getPassoDoPainel() > 0) {
            conteudoDoPainel.getChildren().add(criarPassos(tela.getPassoDoPainel()));
        }

        StackPane ladoImagem = new StackPane(conteudoDoPainel);
        ladoImagem.getStyleClass().addAll("lado-imagem", "ilustracao-" + tela.getIlustracao());

        ladoFormulario.setMinWidth(0);
        ladoImagem.setMinWidth(0);

        HBox.setHgrow(ladoFormulario, Priority.ALWAYS);
        HBox.setHgrow(ladoImagem, Priority.ALWAYS);

        HBox pagina = new HBox(ladoFormulario, ladoImagem);
        pagina.getStyleClass().add("pagina");

        Scene scene = new Scene(pagina, LARGURA, ALTURA);

        ladoFormulario.prefWidthProperty().bind(scene.widthProperty().multiply(PARTE_DO_FORMULARIO));
        ladoImagem.prefWidthProperty().bind(scene.widthProperty().multiply(1 - PARTE_DO_FORMULARIO));

        String css = getClass().getResource("css/login.css").toExternalForm();
        scene.getStylesheets().add(css);
        stage.setScene(scene);
    }

    private HBox criarLogo() {
        Circle esquerda = new Circle(11, 15, 9);
        esquerda.getStyleClass().add("logo-circulo-claro");
        Circle direita = new Circle(19, 15, 9);
        direita.getStyleClass().add("logo-circulo-azul");

        Label nome = new Label("regor");
        nome.getStyleClass().add("logo-texto");
        Label ponto = new Label(".");
        ponto.getStyleClass().add("logo-ponto");

        HBox palavra = new HBox(nome, ponto);
        HBox logo = new HBox(10, new Group(esquerda, direita), palavra);
        logo.setAlignment(Pos.CENTER_LEFT);
        return logo;
    }

    private VBox criarPassos(int passoAtual) {
        VBox passos = new VBox(14);
        passos.getStyleClass().add("passos");
        for (int i = 1; i <= PASSOS.length; i++) {
            Label nome = new Label(PASSOS[i - 1]);
            Node bolinha;
            if (i < passoAtual) {
                SVGPath certo = new SVGPath();
                certo.setContent("M5 12.5l4.5 4.5L19 7.5");
                certo.getStyleClass().add("passo-certo");
                bolinha = new StackPane(certo);
                bolinha.getStyleClass().add("passo-feito");
                nome.getStyleClass().add("passo-texto-feito");
            } else if (i == passoAtual) {
                bolinha = new StackPane(new Label(String.valueOf(i)));
                bolinha.getStyleClass().add("passo-atual");
                nome.getStyleClass().add("passo-texto-atual");
            } else {
                bolinha = new StackPane(new Label(String.valueOf(i)));
                bolinha.getStyleClass().add("passo-proximo");
                nome.getStyleClass().add("passo-texto-proximo");
            }
            HBox linha = new HBox(12, bolinha, nome);
            linha.setAlignment(Pos.CENTER_LEFT);
            passos.getChildren().add(linha);
        }
        return passos;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
