package com.sistemalogin.controller;

import javafx.beans.property.StringProperty;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.SVGPath;
import javafx.scene.layout.StackPane;

public class CampoSenha extends StackPane {

    private final PasswordField campoOculto = new PasswordField();
    private final TextField campoVisivel = new TextField();
    private final Line risco = new Line(4, 4, 20, 20);

    public CampoSenha(String textoDeAjuda) {
        campoOculto.setPromptText(textoDeAjuda);
        campoVisivel.setPromptText(textoDeAjuda);
        campoVisivel.textProperty().bindBidirectional(campoOculto.textProperty());

        campoOculto.getStyleClass().add("campo");
        campoVisivel.getStyleClass().add("campo");
        campoOculto.setMinWidth(0);
        campoVisivel.setMinWidth(0);
        mostrar(false);

        Button botaoOlho = new Button();
        botaoOlho.getStyleClass().add("botao-olho");
        botaoOlho.setGraphic(criarIconeOlho());
        botaoOlho.setAccessibleText("Mostrar senha");
        botaoOlho.setFocusTraversable(false);
        botaoOlho.setOnAction(e -> mostrar(!campoVisivel.isVisible()));

        getStyleClass().add("campo-senha");
        setMinWidth(0);
        setMaxWidth(Double.MAX_VALUE);
        setAlignment(Pos.CENTER_RIGHT);
        getChildren().addAll(campoOculto, campoVisivel, botaoOlho);
    }

    public String getText() {
        return campoOculto.getText();
    }

    public StringProperty textProperty() {
        return campoOculto.textProperty();
    }

    public void setText(String texto) {
        campoOculto.setText(texto);
    }

    public void clear() {
        campoOculto.clear();
    }

    private void mostrar(boolean visivel) {
        campoVisivel.setVisible(visivel);
        campoVisivel.setManaged(visivel);
        campoOculto.setVisible(!visivel);
        campoOculto.setManaged(!visivel);
        risco.setVisible(visivel);
    }

    private Group criarIconeOlho() {
        SVGPath contorno = new SVGPath();
        contorno.setContent("M2 12s3.5-7 10-7 10 7 10 7-3.5 7-10 7S2 12 2 12z");
        contorno.getStyleClass().add("icone-linha");

        Circle pupila = new Circle(12, 12, 3);
        pupila.getStyleClass().add("icone-linha");

        risco.getStyleClass().add("icone-linha");

        return new Group(contorno, pupila, risco);
    }
}
