package com.sistemalogin.model;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * Gerencia a configuração e a conexão JDBC com o banco de dados MySQL.
 *
 * Lê configurações de variáveis de ambiente, arquivo externo regor.properties
 * ou database.properties embutido nos recursos, e garante que o banco
 * regor_login e suas tabelas existam automaticamente.
 */
public class ConexaoMySQL {

    private static final String HOST_PADRAO = "127.0.0.1";
    private static final String PORTA_PADRAO = "3306";
    private static final String BANCO_PADRAO = "regor_login";
    private static final String USUARIO_PADRAO = "root";
    private static final String SENHA_PADRAO = "";

    private static final String PARAMETROS_JDBC =
            "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=UTF-8";

    private final String host;
    private final String porta;
    private final String banco;
    private final String urlServidor;
    private final String urlBanco;
    private final String usuario;
    private final String senha;
    private boolean inicializado;

    public ConexaoMySQL() {
        Properties props = carregarPropriedades();
        this.host = lerValor("REGOR_DB_HOST", "db.host", props, HOST_PADRAO);
        this.porta = lerValor("REGOR_DB_PORT", "db.port", props, PORTA_PADRAO);
        this.banco = validarNomeBanco(lerValor("REGOR_DB_NAME", "db.name", props, BANCO_PADRAO));
        this.usuario = lerValor("REGOR_DB_USER", "db.user", props, USUARIO_PADRAO);
        this.senha = lerValor("REGOR_DB_PASSWORD", "db.password", props, SENHA_PADRAO);

        String urlCustomizada = lerValor("REGOR_DB_URL", "db.url", props, "");
        if (!urlCustomizada.isBlank()) {
            this.urlBanco = urlCustomizada;
            this.urlServidor = null;
        } else {
            this.urlServidor = "jdbc:mysql://" + host + ":" + porta + "/" + PARAMETROS_JDBC;
            this.urlBanco = "jdbc:mysql://" + host + ":" + porta + "/" + banco + PARAMETROS_JDBC;
        }
    }

    public ConexaoMySQL(String urlBanco, String usuario, String senha) {
        this.host = HOST_PADRAO;
        this.porta = PORTA_PADRAO;
        this.banco = BANCO_PADRAO;
        this.urlServidor = null;
        this.urlBanco = urlBanco;
        this.usuario = usuario;
        this.senha = senha;
    }

    public synchronized Connection abrirConexao() throws SQLException {
        if (!inicializado) {
            inicializarBancoETabelas();
            inicializado = true;
        }
        return DriverManager.getConnection(urlBanco, usuario, senha);
    }

    private void inicializarBancoETabelas() throws SQLException {
        if (urlServidor != null) {
            try (Connection conexaoServidor = DriverManager.getConnection(urlServidor, usuario, senha);
                 Statement stmt = conexaoServidor.createStatement()) {
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + banco
                        + "` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
            }
        }

        try (Connection conexao = DriverManager.getConnection(urlBanco, usuario, senha);
             Statement stmt = conexao.createStatement()) {

            stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS usuarios (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        nome_completo VARCHAR(150) NOT NULL,
                        username VARCHAR(32) NOT NULL,
                        email VARCHAR(150) NOT NULL,
                        data_nascimento DATE NULL,
                        senha_hash VARCHAR(255) NULL,
                        provedor VARCHAR(20) NOT NULL DEFAULT 'LOCAL',
                        google_id VARCHAR(128) NULL,
                        criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        atualizado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                        CONSTRAINT uk_usuarios_username UNIQUE (username),
                        CONSTRAINT uk_usuarios_email UNIQUE (email)
                    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
                    """);

            stmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS codigos_recuperacao (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        usuario_id BIGINT NOT NULL,
                        codigo CHAR(6) NOT NULL,
                        expira_em DATETIME NOT NULL,
                        usado BOOLEAN NOT NULL DEFAULT FALSE,
                        criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                        CONSTRAINT fk_codigos_usuario FOREIGN KEY (usuario_id)
                            REFERENCES usuarios (id) ON DELETE CASCADE,
                        INDEX idx_codigos_usuario_codigo (usuario_id, codigo, usado)
                    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci
                    """);
        }
    }

    public static Properties carregarPropriedades() {
        Properties props = new Properties();
        try (InputStream recurso = ConexaoMySQL.class.getResourceAsStream("/com/sistemalogin/database.properties")) {
            if (recurso != null) {
                props.load(recurso);
            }
        } catch (IOException ignorado) {
        }

        Path arquivoExterno = Path.of("regor.properties");
        if (Files.isRegularFile(arquivoExterno)) {
            try (InputStream externo = Files.newInputStream(arquivoExterno)) {
                props.load(externo);
            } catch (IOException ignorado) {
            }
        }
        return props;
    }

    public static String lerValor(String envKey, String propKey, Properties props, String padrao) {
        String sysProp = System.getProperty(propKey);
        if (sysProp != null && !sysProp.isEmpty()) {
            return sysProp;
        }
        String env = System.getenv(envKey);
        if (env != null && !env.isEmpty()) {
            return env;
        }
        String prop = props.getProperty(propKey);
        if (prop != null) {
            return prop.trim();
        }
        return padrao;
    }

    private static String validarNomeBanco(String nome) {
        if (nome == null || !nome.matches("[A-Za-z0-9_]+")) {
            return BANCO_PADRAO;
        }
        return nome;
    }

    public String getUrlBanco() {
        return urlBanco;
    }
}
