package com.sistemalogin.controller;

import com.sistemalogin.LoginApp;
import com.sistemalogin.model.ErroServidorException;
import com.sistemalogin.model.ResultadoCadastro;
import com.sistemalogin.model.Usuario;
import com.sistemalogin.model.Validacao;

import java.time.LocalDate;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TelaCadastro extends Tela {

    public TelaCadastro(LoginApp app) {
        super(app);
    }

    @Override
    public String getIlustracao() {
        return "cadastro";
    }

    @Override
    public Parent getLayout() {
        Label titulo = criarTitulo("Criar conta");
        Label subtitulo = criarSubtitulo("Leva um minuto. Depois é só montar seu perfil.");

        TextField campoNome = new TextField();
        campoNome.setPromptText("Seu nome");

        TextField campoUsername = new TextField();
        campoUsername.setPromptText("seu_usuario");

        TextField campoEmail = new TextField();
        campoEmail.setPromptText("voce@exemplo.com");

        CampoData campoData = new CampoData();

        CampoSenha campoSenha = new CampoSenha("Crie uma senha");

        CampoSenha campoConfirmar = new CampoSenha("Digite de novo");

        Label mensagem = criarMensagem();

        Button btnSalvar = criarBotaoPrincipal("Criar conta");
        btnSalvar.setOnAction(e -> {
            String nome = campoNome.getText().trim();
            String username = campoUsername.getText().trim();
            String email = campoEmail.getText().trim();
            String textoData = campoData.getTexto();
            String senha = campoSenha.getText();
            String confirmar = campoConfirmar.getText();

            if (nome.isEmpty() || username.isEmpty() || email.isEmpty() || textoData.isEmpty()
                    || senha.isEmpty() || confirmar.isEmpty()) {
                mensagem.setText("Preencha todos os campos.");
                return;
            }

            LocalDate dataNascimento = campoData.getData();

            if (!Validacao.usernameValido(username)) {
                mensagem.setText("Nome de usuário inválido: use de 3 a 32 letras, números, ponto ou _, sem espaços.");
            } else if (!Validacao.emailValido(email)) {
                mensagem.setText("E-mail inválido.");
            } else if (dataNascimento == null) {
                mensagem.setText("Data de nascimento inválida. Use dd/mm/aaaa.");
            } else if (!Validacao.dataNascimentoValida(dataNascimento)) {
                mensagem.setText("A data de nascimento não pode ser no futuro nem antes de 1900.");
            } else if (!Validacao.temIdadeMinima(dataNascimento)) {
                mensagem.setText("Você precisa ter " + Validacao.IDADE_MINIMA + " anos ou mais para usar o Regor.");
                marcarErro(campoData);
            } else if (!Validacao.senhaValida(senha)) {
                mensagem.setText("A senha precisa ter pelo menos " + Validacao.TAMANHO_MINIMO_SENHA + " caracteres.");
                marcarErro(campoSenha);
            } else if (!senha.equals(confirmar)) {
                mensagem.setText("As senhas não são iguais.");
                marcarErro(campoConfirmar);
            } else {
                try {
                    ResultadoCadastro resultado = app.getRepositorio()
                            .cadastrar(new Usuario(nome, username, email, dataNascimento, senha));

                    if (resultado == ResultadoCadastro.USERNAME_EM_USO) {
                        mensagem.setText("Este nome de usuário já está em uso.");
                    } else if (resultado == ResultadoCadastro.EMAIL_EM_USO) {
                        mensagem.setText("Já existe uma conta com este e-mail.");
                    } else {
                        mostrarSucesso(mensagem, "Conta criada! Volte para o login.");
                        campoNome.clear();
                        campoUsername.clear();
                        campoEmail.clear();
                        campoData.limpar();
                        campoSenha.clear();
                        campoConfirmar.clear();
                    }
                } catch (ErroServidorException erro) {
                    mensagem.setText(erro.getMessage());
                }
            }
        });

        Button btnVoltar = criarLink("Entrar");
        btnVoltar.setOnAction(e -> app.mostrarTelaLogin());
        HBox linhaLogin = criarLinhaLink("Já tem conta?", btnVoltar);

        VBox cabecalho = new VBox(8, titulo, subtitulo);

        VBox formulario = new VBox(12,
                criarLinhaDupla(
                        criarGrupo("Nome completo", campoNome),
                        criarGrupo("Nome de usuário", campoUsername)),
                criarLinhaDupla(
                        criarGrupo("E-mail", campoEmail),
                        criarGrupo("Data de nascimento", campoData)),
                criarLinhaDupla(
                        criarGrupo("Senha", campoSenha),
                        criarGrupo("Confirmar senha", campoConfirmar)),
                criarDica("Mínimo de " + Validacao.TAMANHO_MINIMO_SENHA + " caracteres."),
                btnSalvar,
                mensagem,
                criarEntrarComGoogle(mensagem));

        return criarColuna(cabecalho, formulario, linhaLogin);
    }
}
