package com.sistemalogin.model;

import java.util.ArrayList;
import java.util.List;

public class RepositorioMemoria implements RepositorioUsuarios {

    private List<Usuario> usuarios = new ArrayList<>();

    public RepositorioMemoria() {
        usuarios.add(new Usuario("Administrador", "root", "root@regor.app", null, "toor"));
    }

    @Override
    public boolean cadastrar(Usuario novo) {
        if (buscarPorEmail(novo.getEmail()) != null || buscarPorUsername(novo.getUsername()) != null) {
            return false;
        }
        usuarios.add(novo);
        return true;
    }

    @Override
    public Usuario buscarPorEmail(String email) {
        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equalsIgnoreCase(email)) {
                return usuario;
            }
        }
        return null;
    }

    @Override
    public Usuario buscarPorUsername(String username) {
        for (Usuario usuario : usuarios) {
            if (usuario.getUsername().equalsIgnoreCase(username)) {
                return usuario;
            }
        }
        return null;
    }

    @Override
    public Usuario autenticar(String login, String senha) {
        Usuario usuario = buscarPorEmail(login);
        if (usuario == null) {
            usuario = buscarPorUsername(login);
        }

        if (usuario != null && usuario.getSenha().equals(senha)) {
            return usuario;
        }
        return null;
    }
}
