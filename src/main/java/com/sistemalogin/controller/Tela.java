package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.animation.TranslateTransition;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.SVGPath;
import javafx.util.Duration;

public abstract class Tela {

    private static final double LARGURA_FORMULARIO = 420;
    private static final int TOTAL_DE_PASSOS = 3;

    protected LoginApp app;

    public Tela(LoginApp app) {
        this.app = app;
    }

    public abstract Parent getLayout();

    public String getIlustracao() {
        return "login";
    }

    public int getPassoDoPainel() {
        return 0;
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
        Label rotulo = new Label(nome.toUpperCase());
        rotulo.getStyleClass().add("label-campo");
        if (campo instanceof Control) {
            campo.getStyleClass().add("campo");
        }
        campo.setMinWidth(0);
        campo.setMaxWidth(Double.MAX_VALUE);
        VBox grupo = new VBox(4, rotulo, campo);
        grupo.addEventFilter(KeyEvent.KEY_TYPED, e -> grupo.getStyleClass().remove("erro"));
        return grupo;
    }

    protected HBox criarLinhaDupla(VBox grupoEsquerda, VBox grupoDireita) {
        HBox linha = new HBox(28, grupoEsquerda, grupoDireita);
        HBox.setHgrow(grupoEsquerda, Priority.ALWAYS);
        HBox.setHgrow(grupoDireita, Priority.ALWAYS);
        grupoEsquerda.setPrefWidth(0);
        grupoDireita.setPrefWidth(0);
        return linha;
    }

    protected Label criarEtapa(int passo) {
        Label etapa = new Label("PASSO " + passo + " DE " + TOTAL_DE_PASSOS);
        etapa.getStyleClass().add("etapa");
        return etapa;
    }

    protected StackPane criarIconeConcluido() {
        SVGPath certo = new SVGPath();
        certo.setContent("M5 12.5l4.5 4.5L19 7.5");
        certo.getStyleClass().add("icone-certo");

        StackPane miolo = new StackPane(certo);
        miolo.getStyleClass().add("circulo-concluido-miolo");
        miolo.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

        StackPane circulo = new StackPane(miolo);
        circulo.getStyleClass().add("circulo-concluido");
        circulo.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        return circulo;
    }

    protected Button criarBotaoPrincipal(String texto) {
        Button botao = new Button(texto);
        botao.getStyleClass().add("botao-principal");
        botao.setGraphic(criarSeta("M5 12h14M13 6l6 6-6 6"));
        botao.setContentDisplay(ContentDisplay.RIGHT);
        botao.setGraphicTextGap(10);
        return botao;
    }

    protected Button criarLink(String texto) {
        Button link = new Button(texto);
        link.getStyleClass().add("botao-link");
        return link;
    }

    protected Button criarLinkVoltar() {
        Button link = criarLink("Voltar para o login");
        link.setGraphic(criarSeta("M19 12H5M11 6l-6 6 6 6"));
        link.setGraphicTextGap(6);
        link.setOnAction(e -> app.mostrarTelaLogin());
        return link;
    }

    protected HBox criarLinhaLink(String pergunta, Button link) {
        Label texto = new Label(pergunta);
        texto.getStyleClass().add("texto-link");

        HBox linha = new HBox(6, texto, link);
        linha.setAlignment(Pos.CENTER);
        return linha;
    }

    protected VBox criarColunaSimples(VBox cabecalho, VBox formulario) {
        VBox coluna = new VBox(28, cabecalho, formulario);
        coluna.getStyleClass().add("coluna");
        coluna.setMaxSize(LARGURA_FORMULARIO, Region.USE_PREF_SIZE);
        return coluna;
    }

    protected StackPane criarColuna(VBox cabecalho, VBox formulario) {
        VBox coluna = criarColunaSimples(cabecalho, formulario);
        StackPane pagina = new StackPane(coluna);
        StackPane.setAlignment(coluna, Pos.CENTER_LEFT);
        return pagina;
    }

    protected StackPane criarColuna(VBox cabecalho, VBox formulario, Node linkDoTopo) {
        StackPane pagina = criarColuna(cabecalho, formulario);
        if (linkDoTopo instanceof Region regiao) {
            regiao.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        }
        StackPane.setAlignment(linkDoTopo, Pos.TOP_RIGHT);
        pagina.getChildren().add(linkDoTopo);
        return pagina;
    }

    protected void marcarErro(Node campo) {
        Parent grupo = campo.getParent();
        if (grupo != null && !grupo.getStyleClass().contains("erro")) {
            grupo.getStyleClass().add("erro");
        }

        TranslateTransition tremida = new TranslateTransition(Duration.millis(50), campo);
        tremida.setFromX(0);
        tremida.setToX(8);
        tremida.setCycleCount(6);
        tremida.setAutoReverse(true);
        tremida.setOnFinished(e -> campo.setTranslateX(0));
        tremida.play();
    }

    private SVGPath criarSeta(String caminho) {
        SVGPath seta = new SVGPath();
        seta.setContent(caminho);
        seta.getStyleClass().add("icone-seta");
        return seta;
    }
}
