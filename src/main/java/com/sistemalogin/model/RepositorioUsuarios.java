package com.sistemalogin.model;

public interface RepositorioUsuarios {

    boolean cadastrar(Usuario novo);

    Usuario buscarPorEmail(String email);

    Usuario buscarPorUsername(String username);

    Usuario autenticar(String login, String senha);
}
