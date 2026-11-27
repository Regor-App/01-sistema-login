package com.sistemalogin.model;

/**
 * Representa uma conta do sistema.
 */
public class Usuario {

    private String nome;
    private String email;
    private String senha;

    public Usuario(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    // Usado na recuperação de senha, para trocar a senha antiga pela nova
    public void setSenha(String senha) {
        this.senha = senha;
    }
}
