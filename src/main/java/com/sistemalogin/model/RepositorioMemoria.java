package com.sistemalogin.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RepositorioMemoria implements RepositorioUsuarios {

    private List<Usuario> usuarios = new ArrayList<>();

    private Usuario contaGoogle = new Usuario("Maria", "maria", "maria@gmail.com", null, null);

    public RepositorioMemoria() {
        usuarios.add(new Usuario("Administrador", "root", "root@regor.app", null, "toor"));
    }

    @Override
    public ResultadoCadastro cadastrar(Usuario novo) {
        if (buscarPorUsername(novo.getUsername()) != null) {
            return ResultadoCadastro.USERNAME_EM_USO;
        }
        if (buscarPorEmail(novo.getEmail()) != null) {
            return ResultadoCadastro.EMAIL_EM_USO;
        }
        usuarios.add(novo);
        return ResultadoCadastro.CRIADO;
    }

    @Override
    public Usuario autenticar(String username, String senha) {
        Usuario usuario = buscarPorUsername(username);
        if (usuario == null) {
            usuario = buscarPorEmail(username);
        }
        if (usuario != null && senha.equals(usuario.getSenha())) {
            return usuario;
        }
        return null;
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
    public String getToken() {
        return null;
    }

    @Override
    public Usuario entrarComGoogle() {
        return contaGoogle;
    }

    @Override
    public Usuario entrarComGoogle(String nomeCompleto, String email, String googleId) {
        Usuario existente = buscarPorEmail(email);
        if (existente != null) {
            return existente;
        }
        String prefixo = email.contains("@") ? email.substring(0, email.indexOf('@')) : email;
        String base = prefixo.replaceAll("[^A-Za-z0-9._]", "_");
        if (base.length() < 3) {
            base = base + "_regor";
        }
        String username = base;
        int i = 1;
        while (buscarPorUsername(username) != null) {
            username = base + i++;
        }
        Usuario novo = new Usuario(nomeCompleto, username, email, null, null);
        usuarios.add(novo);
        return novo;
    }

    @Override
    public void completarCadastro(Usuario conta, LocalDate dataNascimento) {
        conta.setDataNascimento(dataNascimento);
        if (!usuarios.contains(conta)) {
            usuarios.add(conta);
        }
    }

    public Usuario buscarPorUsername(String username) {
        for (Usuario usuario : usuarios) {
            if (usuario.getUsername().equalsIgnoreCase(username)) {
                return usuario;
            }
        }
        return null;
    }
}
