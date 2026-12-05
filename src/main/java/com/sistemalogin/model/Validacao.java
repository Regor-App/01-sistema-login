package com.sistemalogin.model;

import java.time.LocalDate;
import java.util.regex.Pattern;

public final class Validacao {

    public static final int TAMANHO_MINIMO_SENHA = 8;
    public static final int IDADE_MINIMA = 15;

    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private static final Pattern USERNAME = Pattern.compile("^[A-Za-z0-9._]{3,32}$");
    private static final int ANO_MINIMO = 1900;

    private Validacao() {
    }

    public static boolean emailValido(String email) {
        return email != null && EMAIL.matcher(email).matches();
    }

    public static boolean usernameValido(String username) {
        return username != null && USERNAME.matcher(username).matches();
    }

    public static boolean senhaValida(String senha) {
        return senha != null && senha.length() >= TAMANHO_MINIMO_SENHA;
    }

    public static boolean dataNascimentoValida(LocalDate data) {
        return data != null && !data.isAfter(LocalDate.now()) && data.getYear() >= ANO_MINIMO;
    }

    public static boolean temIdadeMinima(LocalDate data) {
        return data != null && !data.plusYears(IDADE_MINIMA).isAfter(LocalDate.now());
    }
}
