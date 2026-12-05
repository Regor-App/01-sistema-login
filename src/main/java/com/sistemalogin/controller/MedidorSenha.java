package com.sistemalogin.controller;

import com.sistemalogin.model.Validacao;

import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.SVGPath;

public class MedidorSenha extends VBox {

    private static final String[] NOMES_DA_FORCA = {"", "Senha fraca", "Senha média", "Senha boa", "Senha forte"};

    private final List<Region> barras = new ArrayList<>();
    private final Label textoForca = new Label();
    private final Label regraTamanho = criarRegra("Pelo menos " + Validacao.TAMANHO_MINIMO_SENHA + " caracteres");
    private final Label regraMaiuscula = criarRegra("Uma letra maiúscula");
    private final Label regraNumero = criarRegra("Um número");
    private final Label regraSimbolo = criarRegra("Um símbolo (!@#...)");

    public MedidorSenha() {
        super(10);
        getStyleClass().add("medidor-senha");

        HBox linhaBarras = new HBox(5);
        linhaBarras.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(linhaBarras, Priority.ALWAYS);
        for (int i = 0; i < 4; i++) {
            Region barra = new Region();
            barra.getStyleClass().add("forca-barra");
            barra.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(barra, Priority.ALWAYS);
            barras.add(barra);
            linhaBarras.getChildren().add(barra);
        }

        textoForca.getStyleClass().add("forca-texto");
        textoForca.setMinWidth(80);
        textoForca.setAlignment(Pos.CENTER_RIGHT);

        HBox linhaForca = new HBox(10, linhaBarras, textoForca);
        linhaForca.setAlignment(Pos.CENTER_LEFT);

        ColumnConstraints metade = new ColumnConstraints();
        metade.setPercentWidth(50);
        GridPane regras = new GridPane();
        regras.setHgap(12);
        regras.setVgap(6);
        regras.getColumnConstraints().addAll(metade, metade);
        regras.add(regraTamanho, 0, 0);
        regras.add(regraMaiuscula, 1, 0);
        regras.add(regraNumero, 0, 1);
        regras.add(regraSimbolo, 1, 1);

        getChildren().addAll(linhaForca, regras);
        atualizar("");
    }

    public void atualizar(String senha) {
        int forca = Validacao.forcaDaSenha(senha);
        for (int i = 0; i < barras.size(); i++) {
            Region barra = barras.get(i);
            barra.getStyleClass().removeIf(classe -> classe.startsWith("nivel-"));
            if (i < forca) {
                barra.getStyleClass().add("nivel-" + forca);
            }
        }
        textoForca.getStyleClass().removeIf(classe -> classe.startsWith("nivel-"));
        textoForca.getStyleClass().add("nivel-" + forca);
        textoForca.setText(NOMES_DA_FORCA[forca]);

        marcar(regraTamanho, Validacao.senhaValida(senha));
        marcar(regraMaiuscula, Validacao.temLetraMaiuscula(senha));
        marcar(regraNumero, Validacao.temNumero(senha));
        marcar(regraSimbolo, Validacao.temSimbolo(senha));
    }

    public String getTextoForca() {
        return textoForca.getText();
    }

    private Label criarRegra(String texto) {
        SVGPath certo = new SVGPath();
        certo.setContent("M5 12l5 5 9-10");
        certo.getStyleClass().add("regra-certo");
        certo.setScaleX(0.5);
        certo.setScaleY(0.5);

        StackPane bolinha = new StackPane(certo);
        bolinha.getStyleClass().add("regra-bolinha");

        Label regra = new Label(texto, bolinha);
        regra.getStyleClass().add("regra");
        regra.setGraphicTextGap(8);
        return regra;
    }

    private void marcar(Label regra, boolean cumprida) {
        regra.getStyleClass().remove("regra-ok");
        if (cumprida) {
            regra.getStyleClass().add("regra-ok");
        }
    }
}
