package com.sistemalogin.model;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Sessao {

    private final Path arquivo;

    public Sessao(Path arquivo) {
        this.arquivo = arquivo;
    }

    public void salvar(String token) {
        if (token == null || token.isBlank()) {
            return;
        }
        try {
            Files.createDirectories(arquivo.getParent());
            Files.writeString(arquivo, token, StandardCharsets.UTF_8);
        } catch (IOException erro) {
            apagar();
        }
    }

    public String carregar() {
        try {
            String token = Files.readString(arquivo, StandardCharsets.UTF_8).trim();
            return token.isEmpty() ? null : token;
        } catch (IOException erro) {
            return null;
        }
    }

    public boolean estaConectado() {
        return carregar() != null;
    }

    public boolean apagar() {
        try {
            return Files.deleteIfExists(arquivo);
        } catch (IOException erro) {
            return false;
        }
    }
}
