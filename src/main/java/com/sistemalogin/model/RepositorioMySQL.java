package com.sistemalogin.model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.UUID;

/**
 * Implementação de RepositorioUsuarios usando banco de dados MySQL via JDBC.
 *
 * Salva contas locais e do Google, autentica por nome de usuário ou e-mail,
 * gera e valida códigos de recuperação de senha na tabela codigos_recuperacao
 * e envia o código por e-mail caso o SMTP esteja configurado.
 */
public class RepositorioMySQL implements RepositorioUsuarios {

    private static final String ERRO_CONEXAO_MYSQL =
            "Não foi possível conectar ao banco de dados MySQL. Verifique se o MySQL está rodando.";
    private static final String ERRO_OPERACAO_MYSQL =
            "Erro ao acessar o banco de dados MySQL. Tente novamente.";
    private static final int MINUTOS_EXPIRACAO_CODIGO = 15;

    private final ConexaoMySQL conexaoMySQL;
    private String token;

    public RepositorioMySQL() {
        this(new ConexaoMySQL());
    }

    public RepositorioMySQL(ConexaoMySQL conexaoMySQL) {
        this.conexaoMySQL = conexaoMySQL;
    }

    @Override
    public String getToken() {
        return token;
    }

    @Override
    public ResultadoCadastro cadastrar(Usuario novo) {
        try (Connection conn = conexaoMySQL.abrirConexao()) {
            if (existeUsername(conn, novo.getUsername())) {
                return ResultadoCadastro.USERNAME_EM_USO;
            }
            if (existeEmail(conn, novo.getEmail())) {
                return ResultadoCadastro.EMAIL_EM_USO;
            }

            String sql = """
                    INSERT INTO usuarios (nome_completo, username, email, data_nascimento, senha_hash, provedor)
                    VALUES (?, ?, ?, ?, ?, 'LOCAL')
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, novo.getNomeCompleto());
                ps.setString(2, novo.getUsername());
                ps.setString(3, novo.getEmail().toLowerCase(Locale.ROOT));
                if (novo.getDataNascimento() != null) {
                    ps.setDate(4, Date.valueOf(novo.getDataNascimento()));
                } else {
                    ps.setNull(4, Types.DATE);
                }
                ps.setString(5, CriptografiaSenha.gerarHash(novo.getSenha()));
                ps.executeUpdate();
            }
            return ResultadoCadastro.CRIADO;
        } catch (SQLException erro) {
            throw traduzirErro(erro);
        }
    }

    @Override
    public Usuario autenticar(String usernameOuEmail, String senha) {
        String sql = """
                SELECT nome_completo, username, email, data_nascimento, senha_hash
                FROM usuarios
                WHERE LOWER(username) = LOWER(?) OR LOWER(email) = LOWER(?)
                LIMIT 1
                """;
        try (Connection conn = conexaoMySQL.abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usernameOuEmail);
            ps.setString(2, usernameOuEmail);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                String senhaHash = rs.getString("senha_hash");
                if (!CriptografiaSenha.verificar(senha, senhaHash)) {
                    return null;
                }
                this.token = UUID.randomUUID().toString();
                return lerUsuario(rs);
            }
        } catch (SQLException erro) {
            throw traduzirErro(erro);
        }
    }

    @Override
    public Usuario buscarPorEmail(String email) {
        String sql = """
                SELECT nome_completo, username, email, data_nascimento, senha_hash
                FROM usuarios
                WHERE LOWER(email) = LOWER(?)
                LIMIT 1
                """;
        try (Connection conn = conexaoMySQL.abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? lerUsuario(rs) : null;
            }
        } catch (SQLException erro) {
            throw traduzirErro(erro);
        }
    }

    @Override
    public Usuario entrarComGoogle() {
        AutenticadorGoogle.ContaGoogle contaGoogle = AutenticadorGoogle.autenticarNoNavegador();
        return entrarComGoogle(contaGoogle.nomeCompleto(), contaGoogle.email(), contaGoogle.googleId());
    }

    @Override
    public Usuario entrarComGoogle(String nomeCompleto, String email, String googleId) {
        String emailNormalizado = email.trim().toLowerCase(Locale.ROOT);
        try (Connection conn = conexaoMySQL.abrirConexao()) {
            Long idExistente = buscarIdPorEmail(conn, emailNormalizado);
            if (idExistente != null) {
                if (googleId != null && !googleId.isBlank()) {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "UPDATE usuarios SET google_id = COALESCE(google_id, ?) WHERE id = ?")) {
                        ps.setString(1, googleId);
                        ps.setLong(2, idExistente);
                        ps.executeUpdate();
                    }
                }
                this.token = UUID.randomUUID().toString();
                return buscarPorEmailNaConexao(conn, emailNormalizado);
            }

            String usernameGerado = gerarUsernameDisponivel(conn, emailNormalizado);
            String nomeFinal = (nomeCompleto == null || nomeCompleto.isBlank())
                    ? usernameGerado
                    : nomeCompleto.trim();

            String sql = """
                    INSERT INTO usuarios (nome_completo, username, email, data_nascimento, senha_hash, provedor, google_id)
                    VALUES (?, ?, ?, NULL, NULL, 'GOOGLE', ?)
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nomeFinal);
                ps.setString(2, usernameGerado);
                ps.setString(3, emailNormalizado);
                ps.setString(4, googleId);
                ps.executeUpdate();
            }

            this.token = UUID.randomUUID().toString();
            return new Usuario(nomeFinal, usernameGerado, emailNormalizado, null, null);
        } catch (SQLException erro) {
            throw traduzirErro(erro);
        }
    }

    @Override
    public void completarCadastro(Usuario conta, LocalDate dataNascimento) {
        String sql = "UPDATE usuarios SET data_nascimento = ? WHERE LOWER(email) = LOWER(?)";
        try (Connection conn = conexaoMySQL.abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(dataNascimento));
            ps.setString(2, conta.getEmail());
            ps.executeUpdate();
            conta.setDataNascimento(dataNascimento);
        } catch (SQLException erro) {
            throw traduzirErro(erro);
        }
    }

    @Override
    public RecuperacaoSenha iniciarRecuperacaoSenha(String email) {
        try (Connection conn = conexaoMySQL.abrirConexao()) {
            Usuario usuario = buscarPorEmailNaConexao(conn, email);
            if (usuario == null) {
                return null;
            }
            Long usuarioId = buscarIdPorEmail(conn, email);
            if (usuarioId == null) {
                return null;
            }

            try (PreparedStatement invalidar = conn.prepareStatement(
                    "UPDATE codigos_recuperacao SET usado = TRUE WHERE usuario_id = ? AND usado = FALSE")) {
                invalidar.setLong(1, usuarioId);
                invalidar.executeUpdate();
            }

            String codigo = RecuperacaoSenha.sortearCodigo();
            LocalDateTime expiraEm = LocalDateTime.now().plusMinutes(MINUTOS_EXPIRACAO_CODIGO);

            String inserir = """
                    INSERT INTO codigos_recuperacao (usuario_id, codigo, expira_em, usado)
                    VALUES (?, ?, ?, FALSE)
                    """;
            try (PreparedStatement ps = conn.prepareStatement(inserir)) {
                ps.setLong(1, usuarioId);
                ps.setString(2, codigo);
                ps.setTimestamp(3, Timestamp.valueOf(expiraEm));
                ps.executeUpdate();
            }

            boolean enviado = false;
            if (ServicoEmail.estaConfigurado()) {
                enviado = ServicoEmail.enviarCodigoRecuperacao(
                        usuario.getEmail(), usuario.getNomeCompleto(), codigo);
            }

            return new RecuperacaoSenha(usuario, codigo, enviado);
        } catch (SQLException erro) {
            throw traduzirErro(erro);
        }
    }

    @Override
    public boolean validarCodigoRecuperacao(RecuperacaoSenha recuperacao, String codigoDigitado) {
        if (recuperacao == null || codigoDigitado == null || codigoDigitado.isBlank()) {
            return false;
        }
        String sql = """
                SELECT c.id
                FROM codigos_recuperacao c
                JOIN usuarios u ON u.id = c.usuario_id
                WHERE LOWER(u.email) = LOWER(?)
                  AND c.codigo = ?
                  AND c.usado = FALSE
                  AND c.expira_em >= ?
                ORDER BY c.id DESC
                LIMIT 1
                """;
        try (Connection conn = conexaoMySQL.abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, recuperacao.getUsuario().getEmail());
            ps.setString(2, codigoDigitado.trim());
            ps.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException erro) {
            throw traduzirErro(erro);
        }
    }

    @Override
    public void redefinirSenha(RecuperacaoSenha recuperacao, String novaSenha) {
        if (recuperacao == null) {
            throw new ErroServidorException("Sessão de recuperação inválida.");
        }
        String email = recuperacao.getUsuario().getEmail();
        try (Connection conn = conexaoMySQL.abrirConexao()) {
            conn.setAutoCommit(false);
            try {
                Long usuarioId = buscarIdPorEmail(conn, email);
                if (usuarioId == null) {
                    throw new ErroServidorException("Conta não encontrada para redefinir a senha.");
                }

                String novoHash = CriptografiaSenha.gerarHash(novaSenha);
                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE usuarios SET senha_hash = ? WHERE id = ?")) {
                    ps.setString(1, novoHash);
                    ps.setLong(2, usuarioId);
                    ps.executeUpdate();
                }

                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE codigos_recuperacao SET usado = TRUE WHERE usuario_id = ?")) {
                    ps.setLong(1, usuarioId);
                    ps.executeUpdate();
                }

                conn.commit();
                recuperacao.trocarSenha(novoHash);
            } catch (SQLException | RuntimeException erro) {
                conn.rollback();
                throw erro;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException erro) {
            throw traduzirErro(erro);
        }
    }

    private boolean existeUsername(Connection conn, String username) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT 1 FROM usuarios WHERE LOWER(username) = LOWER(?) LIMIT 1")) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private boolean existeEmail(Connection conn, String email) throws SQLException {
        return buscarIdPorEmail(conn, email) != null;
    }

    private Long buscarIdPorEmail(Connection conn, String email) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT id FROM usuarios WHERE LOWER(email) = LOWER(?) LIMIT 1")) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getLong("id") : null;
            }
        }
    }

    private Usuario buscarPorEmailNaConexao(Connection conn, String email) throws SQLException {
        String sql = """
                SELECT nome_completo, username, email, data_nascimento, senha_hash
                FROM usuarios
                WHERE LOWER(email) = LOWER(?)
                LIMIT 1
                """;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? lerUsuario(rs) : null;
            }
        }
    }

    private String gerarUsernameDisponivel(Connection conn, String email) throws SQLException {
        String prefixo = email.contains("@") ? email.substring(0, email.indexOf('@')) : email;
        String base = prefixo.replaceAll("[^A-Za-z0-9._]", "_");
        if (base.length() < 3) {
            base = (base + "_regor");
        }
        if (base.length() > 26) {
            base = base.substring(0, 26);
        }

        String candidato = base;
        int sufixo = 1;
        while (existeUsername(conn, candidato)) {
            candidato = base + sufixo;
            sufixo++;
        }
        return candidato;
    }

    private Usuario lerUsuario(ResultSet rs) throws SQLException {
        Date dataSql = rs.getDate("data_nascimento");
        LocalDate dataNascimento = dataSql != null ? dataSql.toLocalDate() : null;
        return new Usuario(
                rs.getString("nome_completo"),
                rs.getString("username"),
                rs.getString("email"),
                dataNascimento,
                rs.getString("senha_hash"));
    }

    private ErroServidorException traduzirErro(SQLException erro) {
        String estado = erro.getSQLState();
        if (estado != null && estado.startsWith("08")) {
            return new ErroServidorException(ERRO_CONEXAO_MYSQL);
        }
        String msg = erro.getMessage() != null ? erro.getMessage().toLowerCase(Locale.ROOT) : "";
        if (msg.contains("communications link failure") || msg.contains("connection refused")
                || msg.contains("access denied")) {
            if (msg.contains("access denied")) {
                return new ErroServidorException(
                        "Acesso negado ao MySQL. Confira db.user e db.password em regor.properties.");
            }
            return new ErroServidorException(ERRO_CONEXAO_MYSQL);
        }
        return new ErroServidorException(ERRO_OPERACAO_MYSQL);
    }
}
