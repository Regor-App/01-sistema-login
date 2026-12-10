package com.sistemalogin.model;

import java.security.SecureRandom;

/**
 * Guarda os dados de uma recuperação de senha: a conta, o código de 6 dígitos
 * e se o código foi enviado por e-mail.
 */
public class RecuperacaoSenha {

    private static final SecureRandom SORTEIO = new SecureRandom();

    private final Usuario usuario;
    private final String codigo;
    private final boolean enviadoPorEmail;

    public RecuperacaoSenha(Usuario usuario) {
        this.usuario = usuario;
        this.codigo = sortearCodigo();
        this.enviadoPorEmail = false;
    }

    public RecuperacaoSenha(Usuario usuario, String codigo, boolean enviadoPorEmail) {
        this.usuario = usuario;
        this.codigo = codigo;
        this.enviadoPorEmail = enviadoPorEmail;
    }

    public static String sortearCodigo() {
        return String.format("%06d", SORTEIO.nextInt(1000000));
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isEnviadoPorEmail() {
        return enviadoPorEmail;
    }

    /**
     * Confere o código digitado pelo usuário.
     *
     * @return true se for igual ao código sorteado
     */
    public boolean codigoConfere(String digitado) {
        return digitado != null && codigo.equals(digitado.trim());
    }

    // Troca a senha da conta pela nova senha
    public void trocarSenha(String novaSenha) {
        usuario.setSenha(novaSenha);
    }
}
