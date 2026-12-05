package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class TelaSenhaAlterada extends Tela {

    public TelaSenhaAlterada(LoginApp app) {
        super(app);
    }

    @Override
    public String getIlustracao() {
        return "senha-alterada";
    }

    @Override
    public Parent getLayout() {
        StackPane icone = criarIconeConcluido();

        Label titulo = criarTitulo("Senha alterada!");
        Label subtitulo = criarSubtitulo("Sua senha foi atualizada. Use a nova senha para entrar no Regor.");

        Button btnIrLogin = criarBotaoPrincipal("Ir para o login");
        btnIrLogin.setOnAction(e -> app.mostrarTelaLogin());

        VBox cabecalho = new VBox(8, icone, titulo, subtitulo);
        VBox.setMargin(titulo, new Insets(12, 0, 0, 0));
        VBox formulario = new VBox(14, btnIrLogin);

        return criarColuna(criarTopo(4, null), cabecalho, formulario, null);
    }
}
