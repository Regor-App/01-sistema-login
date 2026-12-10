-- ============================================================
-- Regor App — Sistema de Login (MySQL 8+)
-- Criação do banco de dados e tabelas de usuários e recuperação
-- ============================================================

CREATE DATABASE IF NOT EXISTS regor_login
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE regor_login;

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
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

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
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
