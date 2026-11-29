package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.SVGPath;

public abstract class Tela {

    private static final double LARGURA_FORMULARIO = 400;
    private static final int TOTAL_DE_PASSOS = 3;

    protected LoginApp app;

    public Tela(LoginApp app) {
        this.app = app;
    }

    public abstract Parent getLayout();

    public String getIlustracao() {
        return "login";
    }

    protected Label criarTitulo(String texto) {
        Label titulo = new Label(texto);
        titulo.getStyleClass().add("titulo");
        titulo.setWrapText(true);
        return titulo;
    }

    protected Label criarSubtitulo(String texto) {
        Label subtitulo = new Label(texto);
        subtitulo.getStyleClass().add("subtitulo");
        subtitulo.setWrapText(true);
        return subtitulo;
    }

    protected Label criarDica(String texto) {
        Label dica = new Label(texto);
        dica.getStyleClass().add("dica");
        dica.setWrapText(true);
        return dica;
    }

    protected Label criarMensagem() {
        Label mensagem = new Label();
        mensagem.getStyleClass().add("mensagem");
        mensagem.setWrapText(true);
        return mensagem;
    }

    protected VBox criarGrupo(String nome, Region campo) {
        Label rotulo = new Label(nome);
        rotulo.getStyleClass().add("label-campo");
        if (campo instanceof Control) {
            campo.getStyleClass().add("campo");
        }
        campo.setMinWidth(0);
        campo.setMaxWidth(Double.MAX_VALUE);
        return new VBox(6, rotulo, campo);
    }

    protected HBox criarLinhaDupla(VBox grupoEsquerda, VBox grupoDireita) {
        HBox linha = new HBox(12, grupoEsquerda, grupoDireita);
        HBox.setHgrow(grupoEsquerda, Priority.ALWAYS);
        HBox.setHgrow(grupoDireita, Priority.ALWAYS);
        grupoEsquerda.setPrefWidth(0);
        grupoDireita.setPrefWidth(0);
        return linha;
    }

    protected HBox criarEtapa(int passo) {
        HBox barras = new HBox(6);
        for (int i = 1; i <= TOTAL_DE_PASSOS; i++) {
            Region barra = new Region();
            barra.getStyleClass().add(i <= passo ? "barra-etapa-ativa" : "barra-etapa");
            barras.getChildren().add(barra);
        }

        Label numero = new Label(String.format("%02d/%02d", passo, TOTAL_DE_PASSOS));
        numero.getStyleClass().add("etapa");

        HBox etapa = new HBox(12, barras, numero);
        etapa.setAlignment(Pos.CENTER_LEFT);
        return etapa;
    }

    protected StackPane criarIconeConcluido() {
        SVGPath certo = new SVGPath();
        certo.setContent("M5 12.5l4.5 4.5L19 7.5");
        certo.getStyleClass().add("icone-certo");

        StackPane circulo = new StackPane(certo);
        circulo.getStyleClass().add("circulo-concluido");
        circulo.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        return circulo;
    }

    protected Button criarBotaoPrincipal(String texto) {
        Button botao = new Button(texto);
        botao.getStyleClass().add("botao-principal");
        return botao;
    }

    protected Button criarLink(String texto) {
        Button link = new Button(texto);
        link.getStyleClass().add("botao-link");
        return link;
    }

    protected HBox criarLinhaLink(String pergunta, Button link) {
        Label texto = new Label(pergunta);
        texto.getStyleClass().add("texto-link");

        HBox linha = new HBox(6, texto, link);
        linha.setAlignment(Pos.CENTER);
        return linha;
    }

    protected VBox criarColuna(VBox cabecalho, VBox formulario) {
        VBox coluna = new VBox(24, cabecalho, formulario);
        coluna.setMaxSize(LARGURA_FORMULARIO, Region.USE_PREF_SIZE);
        return coluna;
    }

    protected VBox criarColuna(VBox cabecalho, VBox formulario, HBox linhaDeBaixo) {
        VBox coluna = criarColuna(cabecalho, formulario);
        coluna.getChildren().add(linhaDeBaixo);
        return coluna;
    }
}
