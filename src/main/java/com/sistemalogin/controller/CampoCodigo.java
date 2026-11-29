package com.sistemalogin.controller;

import java.util.ArrayList;
import java.util.List;

import javafx.application.Platform;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

public class CampoCodigo extends HBox {

    private static final int DIGITOS = 6;

    private final List<TextField> quadrados = new ArrayList<>();

    public CampoCodigo() {
        super(8);
        getStyleClass().add("campo-codigo");

        for (int i = 0; i < DIGITOS; i++) {
            TextField quadrado = new TextField();
            quadrado.getStyleClass().addAll("campo", "campo-digito");
            quadrado.setAccessibleText("Dígito " + (i + 1));
            quadrado.setMinWidth(0);
            quadrado.setPrefWidth(0);
            quadrado.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(quadrado, Priority.ALWAYS);

            int posicao = i;
            quadrado.setTextFormatter(new TextFormatter<String>(mudanca -> {
                String novo = mudanca.getControlNewText();
                if (novo.matches("\\d?")) {
                    return mudanca;
                }
                if (novo.matches("\\d{" + DIGITOS + "}")) {
                    Platform.runLater(() -> setText(novo));
                }
                return null;
            }));

            quadrado.textProperty().addListener((obs, antigo, atual) -> {
                if (atual.length() == 1 && posicao < DIGITOS - 1) {
                    quadrados.get(posicao + 1).requestFocus();
                }
            });

            quadrado.setOnKeyPressed(e -> {
                if (e.getCode() == KeyCode.BACK_SPACE && quadrado.getText().isEmpty() && posicao > 0) {
                    quadrados.get(posicao - 1).requestFocus();
                }
            });

            quadrados.add(quadrado);
            getChildren().add(quadrado);
        }
    }

    public String getText() {
        StringBuilder codigo = new StringBuilder();
        for (TextField quadrado : quadrados) {
            codigo.append(quadrado.getText());
        }
        return codigo.toString();
    }

    public void setText(String codigo) {
        for (int i = 0; i < DIGITOS; i++) {
            String digito = i < codigo.length() ? String.valueOf(codigo.charAt(i)) : "";
            quadrados.get(i).setText(digito.matches("\\d") ? digito : "");
        }
    }

    public void clear() {
        for (TextField quadrado : quadrados) {
            quadrado.clear();
        }
    }
}
