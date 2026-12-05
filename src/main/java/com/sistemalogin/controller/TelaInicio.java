package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;

public class TelaInicio extends Tela {

    public TelaInicio(LoginApp app) {
        super(app);
    }

    @Override
    public String getIlustracao() {
        return "senha-alterada";
    }

    @Override
    public Parent getLayout() {
        StackPane icone = criarIconeConcluido();

        Label etapa = new Label("CONECTADO");
        etapa.getStyleClass().add("etapa");

        Label titulo = criarTitulo("Você está no Regor!");
        Label subtitulo = criarSubtitulo("Da próxima vez que abrir o app, você entra direto, sem digitar a senha.");

        Button btnSair = criarBotaoPrincipal("Sair");
        btnSair.setOnAction(e -> app.sair());

        VBox cabecalho = new VBox(10, icone, etapa, titulo, subtitulo);
        VBox formulario = new VBox(14, btnSair);

        cabecalho.setAlignment(Pos.CENTER);
        titulo.setAlignment(Pos.CENTER);
        subtitulo.setAlignment(Pos.CENTER);
        subtitulo.setTextAlignment(TextAlignment.CENTER);
        btnSair.setMaxWidth(300);
        formulario.setAlignment(Pos.CENTER);

        VBox coluna = criarColunaSimples(cabecalho, formulario);
        return new StackPane(coluna);
    }
}
