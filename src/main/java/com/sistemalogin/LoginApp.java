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

        // Metade da direita: lugar da imagem. No rascunho, só um fundo cinza
        Label marca = new Label("regor.");
        marca.getStyleClass().add("marca");
        StackPane ladoImagem = new StackPane(marca);
        ladoImagem.getStyleClass().add("lado-imagem");

        // As duas metades crescem igual quando a janela muda de tamanho
        ladoFormulario.setPrefWidth(LARGURA / 2.0);
        ladoImagem.setPrefWidth(LARGURA / 2.0);
        HBox.setHgrow(ladoFormulario, Priority.ALWAYS);
        HBox.setHgrow(ladoImagem, Priority.ALWAYS);

        HBox pagina = new HBox(ladoFormulario, ladoImagem);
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
