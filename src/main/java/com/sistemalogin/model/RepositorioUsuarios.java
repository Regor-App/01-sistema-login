package com.sistemalogin.model;

import java.time.LocalDate;

public interface RepositorioUsuarios {

    ResultadoCadastro cadastrar(Usuario novo);

    Usuario autenticar(String username, String senha);

    Usuario buscarPorEmail(String email);

    String getToken();

    Usuario entrarComGoogle();

    void completarCadastro(Usuario conta, LocalDate dataNascimento);
}
