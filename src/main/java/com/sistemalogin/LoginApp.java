package com.sistemalogin;

import com.sistemalogin.controller.TelaCadastro;
import com.sistemalogin.controller.TelaLogin;
import com.sistemalogin.model.RepositorioUsuarios;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class LoginApp extends Application {

    private Stage stage;

    // Lista de contas, a mesma para as duas telas
    private RepositorioUsuarios repositorio = new RepositorioUsuarios();

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        this.stage.setTitle("Sistema de Acesso");

        // Abre o sistema direto na tela de login
        mostrarTelaLogin();
        this.stage.show();
    }

    public RepositorioUsuarios getRepositorio() {
        return repositorio;
    }

    public void mostrarTelaLogin() {
        TelaLogin telaLogin = new TelaLogin(this);
        Scene scene = new Scene(telaLogin.getLayout(), 300, 250);
        stage.setScene(scene);
    }

    public void mostrarTelaCadastro() {
        TelaCadastro telaCadastro = new TelaCadastro(this);
        Scene scene = new Scene(telaCadastro.getLayout(), 300, 300);
        stage.setScene(scene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}