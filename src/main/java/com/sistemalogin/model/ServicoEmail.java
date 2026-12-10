package com.sistemalogin.model;

import java.util.Properties;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

/**
 * Envia o código de recuperação de senha por e-mail via SMTP, caso configurado.
 */
public final class ServicoEmail {

    private ServicoEmail() {
    }

    public static boolean estaConfigurado() {
        Properties config = ConexaoMySQL.carregarPropriedades();
        String host = ConexaoMySQL.lerValor("REGOR_SMTP_HOST", "smtp.host", config, "");
        String user = ConexaoMySQL.lerValor("REGOR_SMTP_USER", "smtp.user", config, "");
        String pass = ConexaoMySQL.lerValor("REGOR_SMTP_PASSWORD", "smtp.password", config, "");
        return !host.isBlank() && !user.isBlank() && !pass.isBlank();
    }

    public static boolean enviarCodigoRecuperacao(String destinatario, String nomeUsuario, String codigo) {
        Properties config = ConexaoMySQL.carregarPropriedades();
        String host = ConexaoMySQL.lerValor("REGOR_SMTP_HOST", "smtp.host", config, "");
        String porta = ConexaoMySQL.lerValor("REGOR_SMTP_PORT", "smtp.port", config, "587");
        String usuario = ConexaoMySQL.lerValor("REGOR_SMTP_USER", "smtp.user", config, "");
        String senha = ConexaoMySQL.lerValor("REGOR_SMTP_PASSWORD", "smtp.password", config, "");
        String remetente = ConexaoMySQL.lerValor("REGOR_SMTP_FROM", "smtp.from", config, usuario);

        if (host.isBlank() || usuario.isBlank() || senha.isBlank()) {
            return false;
        }

        Properties smtp = new Properties();
        smtp.put("mail.smtp.auth", "true");
        smtp.put("mail.smtp.starttls.enable", "true");
        smtp.put("mail.smtp.host", host);
        smtp.put("mail.smtp.port", porta);
        smtp.put("mail.smtp.connectiontimeout", "8000");
        smtp.put("mail.smtp.timeout", "8000");

        Session sessao = Session.getInstance(smtp, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(usuario, senha);
            }
        });

        try {
            MimeMessage mensagem = new MimeMessage(sessao);
            mensagem.setFrom(new InternetAddress(remetente));
            mensagem.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            mensagem.setSubject("Regor — Seu código de recuperação de senha", "UTF-8");

            String saudacao = (nomeUsuario != null && !nomeUsuario.isBlank()) ? nomeUsuario : "usuário";
            String html = """
                    <div style="font-family: 'Noto Sans', Arial, sans-serif; max-width: 480px; margin: 0 auto; padding: 28px; background: #FBF6F4; border-radius: 16px; border: 1px solid #F0C6BC;">
                        <h2 style="color: #3A1218; margin: 0 0 12px 0;">regor.</h2>
                        <p style="color: #3A1218; font-size: 15px;">Olá, <strong>%s</strong>!</p>
                        <p style="color: #6B5D60; font-size: 14px;">Use o código de 6 dígitos abaixo para redefinir sua senha no Regor App (válido por 15 minutos):</p>
                        <div style="margin: 20px 0; padding: 16px; background: #FBE6E2; border-radius: 12px; text-align: center; font-size: 28px; font-weight: bold; letter-spacing: 6px; color: #C4413A;">
                            %s
                        </div>
                        <p style="color: #6B5D60; font-size: 12px;">Se você não solicitou a recuperação de senha, ignore este e-mail.</p>
                    </div>
                    """.formatted(saudacao, codigo);

            mensagem.setContent(html, "text/html; charset=UTF-8");
            Transport.send(mensagem);
            return true;
        } catch (MessagingException erro) {
            return false;
        }
    }
}
