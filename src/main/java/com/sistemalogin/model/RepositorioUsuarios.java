package com.sistemalogin.model;

import java.time.LocalDate;

public interface RepositorioUsuarios {

    ResultadoCadastro cadastrar(Usuario novo);

    Usuario autenticar(String username, String senha);

    Usuario buscarPorEmail(String email);

    String getToken();

    Usuario entrarComGoogle();

    default Usuario entrarComGoogle(String nomeCompleto, String email, String googleId) {
        return entrarComGoogle();
    }

    void completarCadastro(Usuario conta, LocalDate dataNascimento);

    default RecuperacaoSenha iniciarRecuperacaoSenha(String email) {
        Usuario usuario = buscarPorEmail(email);
        return usuario == null ? null : new RecuperacaoSenha(usuario);
    }

    default boolean validarCodigoRecuperacao(RecuperacaoSenha recuperacao, String codigoDigitado) {
        return recuperacao != null && recuperacao.codigoConfere(codigoDigitado);
    }

    default void redefinirSenha(RecuperacaoSenha recuperacao, String novaSenha) {
        if (recuperacao != null) {
            recuperacao.trocarSenha(novaSenha);
        }
    }
}
