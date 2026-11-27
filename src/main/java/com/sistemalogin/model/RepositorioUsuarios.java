package com.sistemalogin.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Guarda as contas cadastradas enquanto o app está aberto.
 *
 * As contas ficam numa lista na memória: ao fechar o app, elas somem.
 * O usuário root / toor é criado sempre que o app abre.
 */
public class RepositorioUsuarios {

    private List<Usuario> usuarios = new ArrayList<>();

    public RepositorioUsuarios() {
        // Usuário de demonstração, usado desde a v0.1.0
        usuarios.add(new Usuario("Administrador", "root", "toor"));
    }

    /**
     * Cadastra uma conta nova.
     *
     * @return true se cadastrou, false se o e-mail já existe
     */
    public boolean cadastrar(Usuario novo) {
        if (buscarPorEmail(novo.getEmail()) != null) {
            return false;
        }
        usuarios.add(novo);
        return true;
    }

    /**
     * Procura uma conta pelo e-mail, sem diferenciar maiúsculas e minúsculas.
     *
     * @return o usuário encontrado, ou null se não existir
     */
    public Usuario buscarPorEmail(String email) {
        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equalsIgnoreCase(email)) {
                return usuario;
            }
        }
        return null;
    }

    /**
     * Confere e-mail e senha.
     *
     * @return o usuário, se os dados estiverem certos, ou null se não estiverem
     */
    public Usuario autenticar(String email, String senha) {
        Usuario usuario = buscarPorEmail(email);

        if (usuario != null && usuario.getSenha().equals(senha)) {
            return usuario;
        }
        return null;
    }
}
