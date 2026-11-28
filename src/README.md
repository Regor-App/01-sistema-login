# Código-fonte

Esta pasta contém o código-fonte do módulo de login.

## Organização atual

- `main/java/module-info.java`: declara o módulo `com.sistemalogin` e as dependências do JavaFX.
- `main/java/com/sistemalogin/`: `LoginApp`, que inicia a aplicação, monta a página em duas metades e troca as telas, e `Launcher`, que chama o `LoginApp`.
- `main/java/com/sistemalogin/controller/`: a classe abstrata `Tela` e as telas que herdam dela: `TelaLogin`, `TelaCadastro`, `TelaEsqueciSenha`, `TelaCodigo`, `TelaNovaSenha` e `TelaSenhaAlterada`.
- `main/java/com/sistemalogin/model/`: `Usuario`, com os dados de uma conta, `RepositorioUsuarios`, que guarda a lista de contas, e `RecuperacaoSenha`, que guarda o código de recuperação.
- `main/resources/com/sistemalogin/css/login.css`: visual das telas (rascunho do design da v0.3.0, com as cores do Regor desde a v0.4.0).
- `main/resources/com/sistemalogin/imagens/`: imagens usadas pelas telas (a imagem do lado direito).
- `main/resources/com/sistemalogin/view/`: arquivos FXML de uma versão anterior. Não são usados por este código.
- [`.gitkeep`](.gitkeep): marcador que mantém a pasta no Git.

O `TelaCadastro` guarda as contas no `RepositorioUsuarios`, e o `TelaLogin` confere o login nele. A conta `root` / `toor` já vem cadastrada.

Na recuperação de senha, o `TelaEsqueciSenha` cria uma `RecuperacaoSenha`, que passa pelo `TelaCodigo` e pelo `TelaNovaSenha` até trocar a senha da conta.

[Voltar ao README do projeto](../README.md)
