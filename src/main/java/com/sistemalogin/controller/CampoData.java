package com.sistemalogin.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

import javafx.scene.control.DatePicker;
import javafx.scene.control.TextFormatter;
import javafx.util.StringConverter;

public class CampoData extends DatePicker {

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final int DIGITOS = 8;

    public CampoData() {
        setPromptText("dd/mm/aaaa");
        setConverter(new StringConverter<LocalDate>() {
            @Override
            public String toString(LocalDate data) {
                return data == null ? "" : FORMATO.format(data);
            }

            @Override
            public LocalDate fromString(String texto) {
                return lerData(texto);
            }
        });
        getEditor().setTextFormatter(new TextFormatter<String>(this::colocarBarras));
    }

    public String getTexto() {
        return getEditor().getText().trim();
    }

    public LocalDate getData() {
        return lerData(getTexto());
    }

    public void limpar() {
        setValue(null);
        getEditor().clear();
    }

    private TextFormatter.Change colocarBarras(TextFormatter.Change mudanca) {
        if (!mudanca.isContentChange()) {
            return mudanca;
        }

        String novoTexto = mudanca.getControlNewText();
        String digitos = somenteDigitos(novoTexto);
        int digitosAntesDoCursor = Math.min(
                somenteDigitos(novoTexto.substring(0, mudanca.getCaretPosition())).length(),
                digitos.length());

        mudanca.setRange(0, mudanca.getControlText().length());
        mudanca.setText(formatar(digitos));

        int cursor = posicaoNoTexto(digitosAntesDoCursor);
        mudanca.selectRange(cursor, cursor);
        return mudanca;
    }

    private String somenteDigitos(String texto) {
        StringBuilder digitos = new StringBuilder();
        for (char c : texto.toCharArray()) {
            if (Character.isDigit(c) && digitos.length() < DIGITOS) {
                digitos.append(c);
            }
        }
        return digitos.toString();
    }

    private String formatar(String digitos) {
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < digitos.length(); i++) {
            if (i == 2 || i == 4) {
                texto.append('/');
            }
            texto.append(digitos.charAt(i));
        }
        return texto.toString();
    }

    private int posicaoNoTexto(int digitos) {
        int barras = 0;
        if (digitos > 2) {
            barras++;
        }
        if (digitos > 4) {
            barras++;
        }
        return digitos + barras;
    }

    private LocalDate lerData(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(texto.trim(), FORMATO);
        } catch (DateTimeParseException erro) {
            return null;
        }
    }
}
