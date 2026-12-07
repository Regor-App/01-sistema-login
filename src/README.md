# Código-fonte

Esta pasta contém o código-fonte do módulo de login.

## Organização atual

- `main/java/module-info.java`: declara o módulo `com.sistemalogin`, as dependências do JavaFX e o `java.net.http`, usado para falar com o servidor.
- `main/java/com/sistemalogin/`: `LoginApp`, que inicia a aplicação, monta a página em duas metades e troca as telas, e `Launcher`, que chama o `LoginApp`.
- `main/java/com/sistemalogin/controller/`: a classe abstrata `Tela` e as telas que herdam dela: `TelaLogin`, `TelaCadastro`, `TelaEsqueciSenha`, `TelaCodigo`, `TelaNovaSenha`, `TelaSenhaAlterada` e `TelaCompletarCadastro` (a tela que pede a data de nascimento depois do **Continuar com Google**). Também ficam aqui `CampoSenha` (campo de senha com o olho), `MedidorSenha` (a força da nova senha), `CampoCodigo` (os 6 quadrados do código) e `CampoData` (data de nascimento com as barras automáticas).
- `main/java/com/sistemalogin/model/`: `Usuario`, com os dados de uma conta, a interface `RepositorioUsuarios` e as duas classes que a implementam (`RepositorioServidor`, que fala com o servidor, e `RepositorioMemoria`, que guarda a lista de contas na memória), o enum `ResultadoCadastro`, a exceção `ErroServidorException`, `RecuperacaoSenha`, que guarda o código de recuperação, e `Validacao`, com as regras dos campos.
- `main/resources/com/sistemalogin/css/login.css`: visual das telas (design v6 desde a v0.9.0).
- `main/resources/com/sistemalogin/imagens/`: ilustrações do lado direito do cartão, uma por tela (`ilustracao-*.png`), o fundo rosa da janela (`fundo.png`) e o ícone da janela (`icone-app.png`).
- [`.gitkeep`](.gitkeep): marcador que mantém a pasta no Git.

O `TelaCadastro` guarda as contas no repositório (`RepositorioUsuarios`), e o `TelaLogin` confere o login nele. Desde a v0.7.0 o repositório é um `RepositorioServidor`, que manda os dados para o servidor em `http://127.0.0.1:8080/api/auth` (porta 8080 desde a v1.0.2).

Na recuperação de senha, o `TelaEsqueciSenha` cria uma `RecuperacaoSenha`, que passa pelo `TelaCodigo` e pelo `TelaNovaSenha` até trocar a senha da conta.

[Voltar ao README do projeto](../README.md)
