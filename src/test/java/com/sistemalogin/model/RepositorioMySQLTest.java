package com.sistemalogin.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.Statement;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class RepositorioMySQLTest {

    private ConexaoMySQL conexao;
    private RepositorioMySQL repositorio;

    @BeforeEach
    void prepararBanco() throws Exception {
        System.setProperty("db.name", "regor_login_test");
        conexao = new ConexaoMySQL();
        try (Connection conn = conexao.abrirConexao();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DELETE FROM codigos_recuperacao");
            stmt.executeUpdate("DELETE FROM usuarios");
        }
        repositorio = new RepositorioMySQL(conexao);
    }

    @Test
    void deveCadastrarEAutenticarPorUsernameOuEmail() {
        Usuario novo = new Usuario(
                "Mateus Holanda",
                "mateus_dev",
                "mateus@regor.app",
                LocalDate.of(2004, 5, 10),
                "SenhaForte@123");

        assertEquals(ResultadoCadastro.CRIADO, repositorio.cadastrar(novo));
        assertEquals(ResultadoCadastro.USERNAME_EM_USO, repositorio.cadastrar(
                new Usuario("Outro", "mateus_dev", "outro@regor.app", LocalDate.of(2003, 1, 1), "SenhaForte@123")));
        assertEquals(ResultadoCadastro.EMAIL_EM_USO, repositorio.cadastrar(
                new Usuario("Outro", "outro_user", "mateus@regor.app", LocalDate.of(2003, 1, 1), "SenhaForte@123")));

        Usuario logadoPorUser = repositorio.autenticar("mateus_dev", "SenhaForte@123");
        assertNotNull(logadoPorUser);
        assertEquals("Mateus Holanda", logadoPorUser.getNomeCompleto());
        assertNotNull(repositorio.getToken());

        Usuario logadoPorEmail = repositorio.autenticar("mateus@regor.app", "SenhaForte@123");
        assertNotNull(logadoPorEmail);
        assertEquals("mateus_dev", logadoPorEmail.getUsername());

        assertNull(repositorio.autenticar("mateus_dev", "senha_errada"));
    }

    @Test
    void deveConectarComGoogleECompletarCadastro() {
        Usuario contaGoogle = repositorio.entrarComGoogle("Maria Silva", "maria.google@gmail.com", "google-uid-123");
        assertNotNull(contaGoogle);
        assertNull(contaGoogle.getDataNascimento());
        assertEquals("maria.google@gmail.com", contaGoogle.getEmail());

        LocalDate nascimento = LocalDate.of(2005, 8, 20);
        repositorio.completarCadastro(contaGoogle, nascimento);

        Usuario reentrada = repositorio.entrarComGoogle("Maria Silva", "maria.google@gmail.com", "google-uid-123");
        assertNotNull(reentrada);
        assertEquals(nascimento, reentrada.getDataNascimento());
    }

    @Test
    void deveExecutarFluxoCompletoDeEsqueceuASenhaNoMySQL() {
        Usuario usuario = new Usuario(
                "Wilson Regor",
                "wilson_regor",
                "wilson@regor.app",
                LocalDate.of(2002, 3, 15),
                "SenhaAntiga123");
        assertEquals(ResultadoCadastro.CRIADO, repositorio.cadastrar(usuario));

        assertNull(repositorio.iniciarRecuperacaoSenha("inexistente@regor.app"));

        RecuperacaoSenha rec1 = repositorio.iniciarRecuperacaoSenha("wilson@regor.app");
        assertNotNull(rec1);
        assertEquals(6, rec1.getCodigo().length());

        // Reenviar código invalida o anterior
        RecuperacaoSenha rec2 = repositorio.iniciarRecuperacaoSenha("wilson@regor.app");
        assertNotNull(rec2);
        assertFalse(repositorio.validarCodigoRecuperacao(rec1, rec1.getCodigo())
                && !rec1.getCodigo().equals(rec2.getCodigo()));
        assertFalse(repositorio.validarCodigoRecuperacao(rec2, "000000".equals(rec2.getCodigo()) ? "999999" : "000000"));
        assertTrue(repositorio.validarCodigoRecuperacao(rec2, rec2.getCodigo()));

        repositorio.redefinirSenha(rec2, "NovaSenha@2026");

        // Código já utilizado não pode ser validado novamente
        assertFalse(repositorio.validarCodigoRecuperacao(rec2, rec2.getCodigo()));

        // Senha antiga não entra mais; nova senha autentica
        assertNull(repositorio.autenticar("wilson_regor", "SenhaAntiga123"));
        assertNotNull(repositorio.autenticar("wilson_regor", "NovaSenha@2026"));
    }
}
