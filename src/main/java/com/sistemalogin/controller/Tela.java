package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.animation.TranslateTransition;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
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
        mensagem.textProperty().addListener((obs, antigo, atual) -> mensagem.getStyleClass().remove("sucesso"));
        mensagem.managedProperty().bind(mensagem.textProperty().isNotEmpty());
        return mensagem;
    }

    protected void mostrarSucesso(Label mensagem, String texto) {
        mensagem.setText(texto);
        mensagem.getStyleClass().add("sucesso");
    }

    protected VBox criarGrupo(String nome, Region campo) {
        Label rotulo = new Label(nome);
        rotulo.getStyleClass().add("label-campo");
        if (campo instanceof Control) {
            campo.getStyleClass().add("campo");
        }
        campo.setMinWidth(0);
        campo.setMaxWidth(Double.MAX_VALUE);
        VBox grupo = new VBox(6, rotulo, campo);
        grupo.addEventFilter(KeyEvent.KEY_TYPED, e -> grupo.getStyleClass().remove("erro"));
        return grupo;
    }

    protected HBox criarLinhaDupla(VBox grupoEsquerda, VBox grupoDireita) {
        HBox linha = new HBox(12, grupoEsquerda, grupoDireita);
        HBox.setHgrow(grupoEsquerda, Priority.ALWAYS);
        HBox.setHgrow(grupoDireita, Priority.ALWAYS);
        grupoEsquerda.setPrefWidth(0);
        grupoDireita.setPrefWidth(0);
        return linha;
    }

    protected HBox criarTopo(int passo, Runnable voltar) {
        HBox topo = new HBox(8);
        topo.setAlignment(Pos.CENTER_LEFT);

        if (voltar != null) {
            Button btnVoltar = new Button("Voltar");
            btnVoltar.getStyleClass().add("botao-voltar");
            btnVoltar.setGraphic(criarSeta("M15 6l-6 6 6 6"));
            btnVoltar.setGraphicTextGap(6);
            btnVoltar.setOnAction(e -> voltar.run());
            topo.getChildren().add(btnVoltar);
        }

        Region espaco = new Region();
        HBox.setHgrow(espaco, Priority.ALWAYS);
        topo.getChildren().add(espaco);

        HBox barras = new HBox(4);
        barras.setAlignment(Pos.CENTER);
        for (int i = 1; i <= TOTAL_DE_PASSOS; i++) {
            Region barra = new Region();
            barra.getStyleClass().add("barra");
            if (i <= passo) {
                barra.getStyleClass().add("barra-feita");
            }
            barras.getChildren().add(barra);
        }

        Label contador;
        if (passo > TOTAL_DE_PASSOS) {
            contador = new Label("Concluído");
            contador.getStyleClass().add("contador-concluido");
        } else {
            contador = new Label(String.format("%02d/%02d", passo, TOTAL_DE_PASSOS));
            contador.getStyleClass().add("contador");
        }

        HBox progresso = new HBox(10, barras, contador);
        progresso.setAlignment(Pos.CENTER);
        topo.getChildren().add(progresso);
        topo.setMinHeight(34);
        return topo;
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
        botao.setMaxWidth(Double.MAX_VALUE);
        return botao;
    }

    protected Button criarLink(String texto) {
        Button link = new Button(texto);
        link.getStyleClass().add("botao-link");
        return link;
    }

    protected HBox criarLinkVoltar(String texto, Runnable acao) {
        Button link = new Button(texto);
        link.getStyleClass().add("botao-voltar");
        link.setGraphic(criarSeta("M15 6l-6 6 6 6"));
        link.setGraphicTextGap(6);
        link.setOnAction(e -> acao.run());
        HBox linha = new HBox(link);
        linha.setAlignment(Pos.CENTER_LEFT);
        return linha;
    }

    protected HBox criarLinhaLink(String pergunta, Button link) {
        Label texto = new Label(pergunta);
        texto.getStyleClass().add("texto-link");

        HBox linha = new HBox(6, texto, link);
        linha.setAlignment(Pos.CENTER);
        return linha;
    }

    protected VBox criarColuna(VBox cabecalho, VBox formulario, Node rodape) {
        return criarColuna(null, cabecalho, formulario, rodape);
    }

    protected VBox criarColuna(Node topo, VBox cabecalho, VBox formulario, Node rodape) {
        VBox coluna = new VBox(22);
        coluna.getStyleClass().add("coluna");
        coluna.setMaxSize(LARGURA_FORMULARIO, Region.USE_PREF_SIZE);
        if (topo != null) {
            coluna.getChildren().add(topo);
        }
        coluna.getChildren().addAll(cabecalho, formulario);
        if (rodape != null) {
            coluna.getChildren().add(rodape);
        }
        return coluna;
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
        seta.setScaleX(0.75);
        seta.setScaleY(0.75);
        return seta;
    }
}
