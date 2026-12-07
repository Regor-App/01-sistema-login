package com.sistemalogin;

import com.sistemalogin.controller.Tela;
import com.sistemalogin.controller.TelaCadastro;
import com.sistemalogin.controller.TelaCodigo;
import com.sistemalogin.controller.TelaCompletarCadastro;
import com.sistemalogin.controller.TelaEsqueciSenha;
import com.sistemalogin.controller.TelaLogin;
import com.sistemalogin.controller.TelaNovaSenha;
import com.sistemalogin.controller.TelaSenhaAlterada;
import com.sistemalogin.model.RecuperacaoSenha;
import com.sistemalogin.model.RepositorioServidor;
import com.sistemalogin.model.RepositorioUsuarios;
import com.sistemalogin.model.Usuario;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class LoginApp extends Application {

    private static final int LARGURA = 1100;
    private static final int ALTURA = 700;
    private static final double PARTE_DO_FORMULARIO = 1 / 2.1;
    private static final String ENDERECO_SERVIDOR = "http://127.0.0.1:8080/api/auth";

    private Stage stage;

    private RepositorioUsuarios repositorio = new RepositorioServidor(ENDERECO_SERVIDOR);

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        this.stage.setTitle("Regor");
        this.stage.getIcons().add(new Image(getClass().getResourceAsStream("imagens/icone-app.png")));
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

    public void mostrarTelaCompletarCadastro(Usuario conta) {
        trocarTela(new TelaCompletarCadastro(this, conta));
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
        Label logo = new Label("regor.");
        logo.getStyleClass().add("logo");

        StackPane miolo = new StackPane(tela.getLayout());
        miolo.setAlignment(Pos.CENTER_LEFT);
        VBox.setVgrow(miolo, Priority.ALWAYS);

        VBox ladoFormulario = new VBox(logo, miolo);
        ladoFormulario.getStyleClass().add("lado-formulario");

        Region ladoImagem = new Region();
        ladoImagem.getStyleClass().addAll("lado-imagem", "ilustracao-" + tela.getIlustracao());

        ColumnConstraints colunaFormulario = new ColumnConstraints();
        colunaFormulario.setPercentWidth(PARTE_DO_FORMULARIO * 100);
        ColumnConstraints colunaImagem = new ColumnConstraints();
        colunaImagem.setPercentWidth((1 - PARTE_DO_FORMULARIO) * 100);
        RowConstraints linha = new RowConstraints();
        linha.setVgrow(Priority.ALWAYS);

        GridPane cartao = new GridPane();
        cartao.getColumnConstraints().addAll(colunaFormulario, colunaImagem);
        cartao.getRowConstraints().add(linha);
        cartao.add(ladoFormulario, 0, 0);
        cartao.add(ladoImagem, 1, 0);
        ladoImagem.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        Rectangle recorte = new Rectangle();
        recorte.setArcWidth(56);
        recorte.setArcHeight(56);
        recorte.widthProperty().bind(cartao.widthProperty());
        recorte.heightProperty().bind(cartao.heightProperty());
        cartao.setClip(recorte);

        StackPane sombra = new StackPane(cartao);
        sombra.getStyleClass().add("cartao-sombra");

        StackPane pagina = new StackPane(sombra);
        pagina.getStyleClass().add("pagina");

        Scene scene = new Scene(pagina, LARGURA, ALTURA);
        String css = getClass().getResource("css/login.css").toExternalForm();
        scene.getStylesheets().add(css);
        stage.setScene(scene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
