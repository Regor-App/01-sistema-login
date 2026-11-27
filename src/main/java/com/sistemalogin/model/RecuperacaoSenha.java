package com.sistemalogin.model;

import java.util.Random;

/**
 * Guarda os dados de uma recuperação de senha: a conta e o código.
 *
 * O código tem 6 dígitos e é sorteado quando o objeto é criado.
 * Por enquanto o app não manda e-mail: a tela de código mostra o código.
 */
public class RecuperacaoSenha {

    private Usuario usuario;
    private String codigo;

    public RecuperacaoSenha(Usuario usuario) {
        this.usuario = usuario;
        this.codigo = sortearCodigo();
    }

    // Sorteia um número de 000000 a 999999
    private String sortearCodigo() {
        Random sorteio = new Random();
        return String.format("%06d", sorteio.nextInt(1000000));
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String getCodigo() {
        return codigo;
    }

    /**
     * Confere o código digitado pelo usuário.
     *
     * @return true se for igual ao código sorteado
     */
    public boolean codigoConfere(String digitado) {
        return codigo.equals(digitado.trim());
    }

    // Troca a senha da conta pela nova senha
    public void trocarSenha(String novaSenha) {
        usuario.setSenha(novaSenha);
    }
}
