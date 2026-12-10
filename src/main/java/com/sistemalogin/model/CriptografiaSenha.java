package com.sistemalogin.model;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Utilitário para gerar e conferir hashes seguros de senha (PBKDF2WithHmacSHA256).
 */
public final class CriptografiaSenha {

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";
    private static final int ITERACOES = 65536;
    private static final int TAMANHO_SAL = 16;
    private static final int TAMANHO_HASH_BITS = 256;
    private static final String PREFIXO = "pbkdf2$";
    private static final SecureRandom RANDOM = new SecureRandom();

    private CriptografiaSenha() {
    }

    public static String gerarHash(String senha) {
        if (senha == null) {
            return null;
        }
        byte[] sal = new byte[TAMANHO_SAL];
        RANDOM.nextBytes(sal);
        byte[] hash = derivar(senha.toCharArray(), sal, ITERACOES);
        return PREFIXO
                + ITERACOES + "$"
                + Base64.getEncoder().encodeToString(sal) + "$"
                + Base64.getEncoder().encodeToString(hash);
    }

    public static boolean verificar(String senhaDigitada, String senhaGuardada) {
        if (senhaDigitada == null || senhaGuardada == null || senhaGuardada.isEmpty()) {
            return false;
        }
        if (!senhaGuardada.startsWith(PREFIXO)) {
            return MessageDigest.isEqual(
                    senhaDigitada.getBytes(StandardCharsets.UTF_8),
                    senhaGuardada.getBytes(StandardCharsets.UTF_8));
        }
        String[] partes = senhaGuardada.split("\\$");
        if (partes.length != 4) {
            return false;
        }
        try {
            int iteracoes = Integer.parseInt(partes[1]);
            byte[] sal = Base64.getDecoder().decode(partes[2]);
            byte[] esperado = Base64.getDecoder().decode(partes[3]);
            byte[] calculado = derivar(senhaDigitada.toCharArray(), sal, iteracoes);
            return MessageDigest.isEqual(esperado, calculado);
        } catch (IllegalArgumentException erro) {
            return false;
        }
    }

    private static byte[] derivar(char[] senha, byte[] sal, int iteracoes) {
        try {
            PBEKeySpec spec = new PBEKeySpec(senha, sal, iteracoes, TAMANHO_HASH_BITS);
            SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITMO);
            return factory.generateSecret(spec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException erro) {
            throw new IllegalStateException("Erro ao criptografar a senha.", erro);
        }
    }
}
