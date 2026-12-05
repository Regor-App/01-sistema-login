package com.sistemalogin.model;

import java.time.LocalDate;

public class Usuario {

    private String nomeCompleto;
    private String username;
    private String email;
    private LocalDate dataNascimento;
    private String senha;

    public Usuario(String nomeCompleto, String username, String email, LocalDate dataNascimento, String senha) {
        this.nomeCompleto = nomeCompleto;
        this.username = username;
        this.email = email;
        this.dataNascimento = dataNascimento;
        this.senha = senha;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getSenha() {
        return senha;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
