package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputControl;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * Base de todas as telas do sistema.
 *
 * Guarda o LoginApp e cria as partes que se repetem em todas as telas
 * (título, campos, botões e links), já com as classes do login.css.
 * Cada tela herda desta classe e só monta o seu próprio layout.
 */
public abstract class Tela {

    // Largura da coluna do formulário
    private static final double LARGURA_FORMULARIO = 380;

    // protected: as telas filhas podem usar
    protected LoginApp app;

    public Tela(LoginApp app) {
        this.app = app;
    }

    // Cada tela é obrigada a montar o seu layout
    public abstract Parent getLayout();

    protected Label criarTitulo(String texto) {
        Label titulo = new Label(texto);
        titulo.getStyleClass().add("titulo");
        return titulo;
    }

    protected Label criarSubtitulo(String texto) {
        Label subtitulo = new Label(texto);
        subtitulo.getStyleClass().add("subtitulo");
        subtitulo.setWrapText(true); // quebra a linha se o texto for grande
        return subtitulo;
    }

    // Mostra o resultado (erro ou sucesso) na tela
    protected Label criarMensagem() {
        Label mensagem = new Label();
        mensagem.getStyleClass().add("mensagem");
        mensagem.setWrapText(true);
        return mensagem;
    }

    // Junta o nome do campo (em cima) com o campo (embaixo)
    protected VBox criarGrupo(String nome, TextInputControl campo) {
        Label rotulo = new Label(nome);
        rotulo.getStyleClass().add("label-campo");
        campo.getStyleClass().add("campo");
        return new VBox(6, rotulo, campo);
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

    // Linha de baixo, por exemplo: "Ainda não tem conta? Cadastre-se"
    protected HBox criarLinhaLink(String pergunta, Button link) {
        Label texto = new Label(pergunta);
        texto.getStyleClass().add("texto-link");

        HBox linha = new HBox(6, texto, link);
        linha.setAlignment(Pos.CENTER);
        return linha;
    }

    // Junta cabeçalho e formulário numa coluna.
    // O LoginApp coloca a coluna no meio da metade esquerda.
    protected VBox criarColuna(VBox cabecalho, VBox formulario) {
        VBox coluna = new VBox(24, cabecalho, formulario);
        coluna.setMaxSize(LARGURA_FORMULARIO, Region.USE_PREF_SIZE);
        return coluna;
    }

    // Mesmo método com a linha de baixo no fim (sobrecarga)
    protected VBox criarColuna(VBox cabecalho, VBox formulario, HBox linhaDeBaixo) {
        VBox coluna = criarColuna(cabecalho, formulario);
        coluna.getChildren().add(linhaDeBaixo);
        return coluna;
    }
}
