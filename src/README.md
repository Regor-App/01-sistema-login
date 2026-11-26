# Código-fonte

Esta pasta contém o código-fonte do módulo de login.

## Organização atual

- `main/java/module-info.java`: declara o módulo `com.sistemalogin` e as dependências do JavaFX.
- `main/java/com/sistemalogin/`: `LoginApp`, que inicia a aplicação e troca as telas, e `Launcher`, que chama o `LoginApp`.
- `main/java/com/sistemalogin/controller/`: `TelaLogin` e `TelaCadastro`, que montam as telas no código Java.
- `main/resources/com/sistemalogin/`: arquivos FXML e CSS de uma versão anterior. Não são usados por este código.

O login confere usuário e senha fixos (`root` / `toor`) com um `if`, no `TelaLogin`.

[Voltar ao README do projeto](../README.md)
