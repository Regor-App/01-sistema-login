package com.sistemalogin.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.Statement;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class RepositorioMySQLTest {

    private ConexaoMySQL conexao;
    private RepositorioMySQL repositorio;

    @BeforeEach
    void prepararBanco() throws Exception {
        System.clearProperty("db.port");
        System.setProperty("db.name", "regor_login_test");
        conexao = new ConexaoMySQL();
        try (Connection conn = conexao.abrirConexao();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DELETE FROM codigos_recuperacao");
            stmt.executeUpdate("DELETE FROM usuarios");
        }
        repositorio = new RepositorioMySQL(conexao);
    }

    @AfterEach
    void limparPropriedades() {
        System.clearProperty("db.port");
        System.clearProperty("db.name");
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

        RecuperacaoSenha rec2 = repositorio.iniciarRecuperacaoSenha("wilson@regor.app");
        assertNotNull(rec2);
        assertFalse(repositorio.validarCodigoRecuperacao(rec1, rec1.getCodigo())
                && !rec1.getCodigo().equals(rec2.getCodigo()));
        assertFalse(repositorio.validarCodigoRecuperacao(rec2, "000000".equals(rec2.getCodigo()) ? "999999" : "000000"));
        assertTrue(repositorio.validarCodigoRecuperacao(rec2, rec2.getCodigo()));

        repositorio.redefinirSenha(rec2, "NovaSenha@2026");

        assertFalse(repositorio.validarCodigoRecuperacao(rec2, rec2.getCodigo()));
        assertNull(repositorio.autenticar("wilson_regor", "SenhaAntiga123"));
        assertNotNull(repositorio.autenticar("wilson_regor", "NovaSenha@2026"));
    }

    @Test
    void deveFuncionarMesmoSemMySQLInstaladoUsandoBancoEmbutidoModoMySQL() throws Exception {
        // Simula computador onde o MySQL não está rodando (porta fechada 3399)
        System.setProperty("db.port", "3399");
        System.setProperty("db.name", "regor_embutido_test");

        Path arquivoAntigo = Path.of(System.getProperty("user.home", "."), ".regor", "regor_embutido_test.mv.db");
        Files.deleteIfExists(arquivoAntigo);

        ConexaoMySQL conexaoSemMySQL = new ConexaoMySQL();
        RepositorioMySQL repoEmbutido = new RepositorioMySQL(conexaoSemMySQL);

        // Cadastro, Login, Google e Esqueceu a Senha devem funcionar 100% sem erro!
        Usuario contaGoogle = repoEmbutido.entrarComGoogle("Mateus", "mh5871164@gmail.com", "local-google-mh");
        assertTrue(conexaoSemMySQL.isUsandoBancoEmbutido());
        assertNotNull(contaGoogle);
        assertNull(contaGoogle.getDataNascimento());

        repoEmbutido.completarCadastro(contaGoogle, LocalDate.of(2005, 4, 12));
        Usuario reentrada = repoEmbutido.entrarComGoogle("Mateus", "mh5871164@gmail.com", "local-google-mh");
        assertEquals(LocalDate.of(2005, 4, 12), reentrada.getDataNascimento());

        // Recuperar/criar senha para essa conta
        RecuperacaoSenha rec = repoEmbutido.iniciarRecuperacaoSenha("mh5871164@gmail.com");
        assertNotNull(rec);
        assertTrue(repoEmbutido.validarCodigoRecuperacao(rec, rec.getCodigo()));
        repoEmbutido.redefinirSenha(rec, "MinhaNovaSenha@123");
        assertNotNull(repoEmbutido.autenticar("mh5871164@gmail.com", "MinhaNovaSenha@123"));
    }
}
