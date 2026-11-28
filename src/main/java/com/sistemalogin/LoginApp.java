package com.sistemalogin;
import com.sistemalogin.controller.TelaCadastro;
import com.sistemalogin.controller.TelaCodigo;
import com.sistemalogin.controller.TelaEsqueciSenha;
import com.sistemalogin.controller.TelaLogin;
import com.sistemalogin.controller.TelaNovaSenha;
import com.sistemalogin.controller.TelaSenhaAlterada;
import com.sistemalogin.model.RecuperacaoSenha;
import com.sistemalogin.model.RepositorioUsuarios;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import java.nio.file.Files;
import java.nio.file.Path;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class LoginApp extends Application {

    // Tamanho da janela (formato notebook), o mesmo para todas as telas
    private static final int LARGURA = 1100;
    private static final int ALTURA = 700;

    private Stage stage;

    // Lista de contas, a mesma para todas as telas
    private RepositorioUsuarios repositorio = new RepositorioUsuarios();

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        this.stage.setTitle("Regor");

        // Abre o sistema direto na tela de login
        mostrarTelaLogin();
        this.stage.show();
    }

    public RepositorioUsuarios getRepositorio() {
        return repositorio;
    }

    public void mostrarTelaLogin() {
        TelaLogin telaLogin = new TelaLogin(this);
        trocarTela(telaLogin.getLayout());
    }

    public void mostrarTelaCadastro() {
        TelaCadastro telaCadastro = new TelaCadastro(this);
        trocarTela(telaCadastro.getLayout());
    }

    // Recuperação de senha: esqueci a senha, código, nova senha e senha alterada
    public void mostrarTelaEsqueciSenha() {
        TelaEsqueciSenha tela = new TelaEsqueciSenha(this);
        trocarTela(tela.getLayout());
    }

    public void mostrarTelaCodigo(RecuperacaoSenha recuperacao) {
        TelaCodigo tela = new TelaCodigo(this, recuperacao);
        trocarTela(tela.getLayout());
    }

    public void mostrarTelaNovaSenha(RecuperacaoSenha recuperacao) {
        TelaNovaSenha tela = new TelaNovaSenha(this, recuperacao);
        trocarTela(tela.getLayout());
    }

    public void mostrarTelaSenhaAlterada() {
        TelaSenhaAlterada tela = new TelaSenhaAlterada(this);
        trocarTela(tela.getLayout());
    }

    // Monta a página em duas metades e liga o arquivo login.css
    private void trocarTela(Parent formulario) {
        // Metade da esquerda: o formulário da tela, centralizado
        StackPane ladoFormulario = new StackPane(formulario);
        ladoFormulario.getStyleClass().add("lado-formulario");

        // Metade da direita: imagem da Regor cobrindo o painel sem esmagar o formulário
        StackPane ladoImagem = new StackPane();
        ladoImagem.getStyleClass().add("lado-imagem");

        Path caminhoImagem = Path.of("01-sistema-login-main", "src", "main", "resources", "perfil-regor.jpg");

        if (Files.exists(caminhoImagem)) {
            Image imagem = new Image(caminhoImagem.toUri().toString());
            ImageView imageView = new ImageView(imagem);
            imageView.setPreserveRatio(false);
            imageView.setSmooth(true);
            imageView.setManaged(false);

            imageView.fitWidthProperty().bind(ladoImagem.widthProperty());
            imageView.fitHeightProperty().bind(ladoImagem.heightProperty());
            imageView.setLayoutX(0);
            imageView.setLayoutY(0);

            javafx.scene.shape.Rectangle clip = new javafx.scene.shape.Rectangle();
            clip.widthProperty().bind(ladoImagem.widthProperty());
            clip.heightProperty().bind(ladoImagem.heightProperty());
            ladoImagem.setClip(clip);

            ladoImagem.getChildren().add(imageView);
        } else {
            Label marca = new Label("regor.");
            marca.getStyleClass().add("marca");
            ladoImagem.getChildren().add(marca);
        }

        ladoFormulario.setMinWidth(0);
        ladoImagem.setMinWidth(0);

        HBox.setHgrow(ladoFormulario, Priority.ALWAYS);
        HBox.setHgrow(ladoImagem, Priority.ALWAYS);

        HBox pagina = new HBox(ladoFormulario, ladoImagem);
        pagina.getStyleClass().add("pagina");

        Scene scene = new Scene(pagina, LARGURA, ALTURA);

        // Faz cada metade ocupar sempre 50% da largura atual (janela normal ou full screen)
        ladoFormulario.prefWidthProperty().bind(scene.widthProperty().divide(2.0));
        ladoImagem.prefWidthProperty().bind(scene.widthProperty().divide(2.0));

        String css = getClass().getResource("css/login.css").toExternalForm();
        scene.getStylesheets().add(css);
        stage.setScene(scene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}