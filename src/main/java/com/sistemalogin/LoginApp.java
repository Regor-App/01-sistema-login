package com.sistemalogin;

import com.sistemalogin.controller.Tela;
import com.sistemalogin.controller.TelaCadastro;
import com.sistemalogin.controller.TelaCodigo;
import com.sistemalogin.controller.TelaEsqueciSenha;
import com.sistemalogin.controller.TelaLogin;
import com.sistemalogin.controller.TelaNovaSenha;
import com.sistemalogin.controller.TelaSenhaAlterada;
import com.sistemalogin.model.RecuperacaoSenha;
import com.sistemalogin.model.RepositorioMemoria;
import com.sistemalogin.model.RepositorioUsuarios;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class LoginApp extends Application {

    private static final int LARGURA = 1100;
    private static final int ALTURA = 700;

    private Stage stage;

    private RepositorioUsuarios repositorio = new RepositorioMemoria();

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        this.stage.setTitle("Regor");

        mostrarTelaLogin();
        this.stage.show();
    }

    public RepositorioUsuarios getRepositorio() {
        return repositorio;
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
        HBox logo = criarLogo();
        StackPane.setAlignment(logo, Pos.TOP_LEFT);

        StackPane ladoFormulario = new StackPane(tela.getLayout(), logo);
        ladoFormulario.getStyleClass().add("lado-formulario");

        StackPane ladoImagem = new StackPane();
        ladoImagem.getStyleClass().addAll("lado-imagem", "ilustracao-" + tela.getIlustracao());

        ladoFormulario.setMinWidth(0);
        ladoImagem.setMinWidth(0);

        HBox.setHgrow(ladoFormulario, Priority.ALWAYS);
        HBox.setHgrow(ladoImagem, Priority.ALWAYS);

        HBox pagina = new HBox(ladoFormulario, ladoImagem);
        pagina.getStyleClass().add("pagina");

        Scene scene = new Scene(pagina, LARGURA, ALTURA);

        ladoFormulario.prefWidthProperty().bind(scene.widthProperty().divide(2.0));
        ladoImagem.prefWidthProperty().bind(scene.widthProperty().divide(2.0));

        String css = getClass().getResource("css/login.css").toExternalForm();
        scene.getStylesheets().add(css);
        stage.setScene(scene);
    }

    private HBox criarLogo() {
        Circle esquerda = new Circle(11, 15, 9);
        esquerda.getStyleClass().add("logo-circulo-escuro");
        Circle direita = new Circle(19, 15, 9);
        direita.getStyleClass().add("logo-circulo-claro");

        Label nome = new Label("regor");
        nome.getStyleClass().add("logo-texto");
        Label ponto = new Label(".");
        ponto.getStyleClass().add("logo-ponto");

        HBox palavra = new HBox(nome, ponto);
        HBox logo = new HBox(10, new Group(esquerda, direita), palavra);
        logo.setAlignment(Pos.CENTER_LEFT);
        logo.setMaxSize(HBox.USE_PREF_SIZE, HBox.USE_PREF_SIZE);
        logo.setMouseTransparent(true);
        StackPane.setMargin(logo, new Insets(0));
        return logo;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
