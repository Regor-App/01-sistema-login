# Código-fonte

Esta pasta contém o código-fonte do módulo de login.

## Organização atual

- `main/java/module-info.java`: declara o módulo `com.sistemalogin` e as dependências do JavaFX.
- `main/java/com/sistemalogin/`: `LoginApp`, que inicia a aplicação, monta a página em duas metades e troca as telas, e `Launcher`, que chama o `LoginApp`.
- `main/java/com/sistemalogin/controller/`: a classe abstrata `Tela` e as telas que herdam dela: `TelaLogin`, `TelaCadastro`, `TelaEsqueciSenha`, `TelaCodigo`, `TelaNovaSenha` e `TelaSenhaAlterada`. Também ficam aqui `CampoSenha` (campo de senha com o olho) e `CampoCodigo` (os 6 quadrados do código).
- `main/java/com/sistemalogin/model/`: `Usuario`, com os dados de uma conta, a interface `RepositorioUsuarios` e a classe `RepositorioMemoria`, que guarda a lista de contas na memória, `RecuperacaoSenha`, que guarda o código de recuperação, e `Validacao`, com as regras dos campos.
- `main/resources/com/sistemalogin/css/login.css`: visual das telas (design v5 desde a v0.6.0).
- `main/resources/com/sistemalogin/imagens/`: ilustrações da metade direita, uma por tela (`ilustracao-*.png`).
- [`.gitkeep`](.gitkeep): marcador que mantém a pasta no Git.

O `TelaCadastro` guarda as contas no repositório (`RepositorioUsuarios`), e o `TelaLogin` confere o login nele. Hoje o repositório é um `RepositorioMemoria`. A conta `root` / `toor` já vem cadastrada.

Na recuperação de senha, o `TelaEsqueciSenha` cria uma `RecuperacaoSenha`, que passa pelo `TelaCodigo` e pelo `TelaNovaSenha` até trocar a senha da conta.

[Voltar ao README do projeto](../README.md)
