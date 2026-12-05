package com.sistemalogin.model;

public interface RepositorioUsuarios {

    ResultadoCadastro cadastrar(Usuario novo);

    Usuario autenticar(String username, String senha);

    Usuario buscarPorEmail(String email);

    String getToken();
}
