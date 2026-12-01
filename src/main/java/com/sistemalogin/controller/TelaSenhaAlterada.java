package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;
import javafx.scene.text.TextAlignment;
import javafx.scene.layout.VBox;

public class TelaSenhaAlterada extends Tela {

    public TelaSenhaAlterada(LoginApp app) {
        super(app);
    }

    @Override
    public int getPassoDoPainel() {
        return 4;
    }

    @Override
    public String getIlustracao() {
        return "senha-alterada";
    }

    @Override
    public Parent getLayout() {
        StackPane icone = criarIconeConcluido();

        Label etapa = new Label("CONCLUÍDO");
        etapa.getStyleClass().add("etapa");

        Label titulo = criarTitulo("Senha alterada!");
        Label subtitulo = criarSubtitulo("Sua senha foi atualizada. Use a nova senha para entrar no Regor.");

        Button btnIrLogin = criarBotaoPrincipal("Ir para o login");
        btnIrLogin.setOnAction(e -> app.mostrarTelaLogin());

        VBox cabecalho = new VBox(10, icone, etapa, titulo, subtitulo);
        VBox formulario = new VBox(14, btnIrLogin);

        cabecalho.setAlignment(Pos.CENTER);
        titulo.setAlignment(Pos.CENTER);
        subtitulo.setAlignment(Pos.CENTER);
        subtitulo.setTextAlignment(TextAlignment.CENTER);
        btnIrLogin.setMaxWidth(300);
        formulario.setAlignment(Pos.CENTER);

        VBox coluna = criarColunaSimples(cabecalho, formulario);
        return new StackPane(coluna);
    }
}
