package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * Última tela da recuperação de senha: avisa que deu certo.
 */
public class TelaSenhaAlterada extends Tela {

    public TelaSenhaAlterada(LoginApp app) {
        super(app);
    }

    @Override
    public Parent getLayout() {
        Label etapa = new Label("Concluído");
        etapa.getStyleClass().add("etapa");

        Label titulo = criarTitulo("Senha alterada!");
        Label subtitulo = criarSubtitulo("Sua senha foi atualizada. Use a nova senha para entrar no regor.");

        Button btnIrLogin = criarBotaoPrincipal("Ir para o login");
        btnIrLogin.setOnAction(e -> app.mostrarTelaLogin());

        VBox cabecalho = new VBox(6, etapa, titulo, subtitulo);
        VBox formulario = new VBox(14, btnIrLogin);

        return criarColuna(cabecalho, formulario);
    }
}
