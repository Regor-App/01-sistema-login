# Diagrama de classes — v0.0.0

Classes do sistema de login na versão original (v0.0.0).

```mermaid
classDiagram
    class Application {
        <<JavaFX>>
    }

    class LoginApp {
        -Stage stage
        +start(Stage primaryStage) void
        +mostrarTelaLogin() void
        +mostrarTelaCadastro() void
        +main(String[] args)$ void
    }

    class Launcher {
        +main(String[] args)$ void
    }

    class TelaLogin {
        -LoginApp app
        +TelaLogin(LoginApp app)
        +getLayout() Parent
    }

    class TelaCadastro {
        -LoginApp app
        +TelaCadastro(LoginApp app)
        +getLayout() Parent
    }

    Application <|-- LoginApp : herda
    Launcher ..> LoginApp : chama main()
    LoginApp ..> TelaLogin : cria
    LoginApp ..> TelaCadastro : cria
    TelaLogin --> LoginApp : app
    TelaCadastro --> LoginApp : app
```

## Pacote

Nesta versão, as quatro classes declaravam o mesmo pacote: `com.example.demo`.

## Responsabilidades

| Classe | Responsabilidade |
| --- | --- |
| `LoginApp` | Herda de `Application` (JavaFX). Abre a janela e troca entre as telas de login e cadastro. |
| `Launcher` | Só chama `LoginApp.main()`. |
| `TelaLogin` | Monta a tela de login. O botão **Entrar** só escreve o e-mail no console. |
| `TelaCadastro` | Monta a tela de cadastro. O botão **Cadastrar** escreve o nome no console e volta ao login. |

## O que mudou na v0.1.0

As classes e as relações continuam as mesmas. As mudanças foram:

- os pacotes passaram a ser `com.sistemalogin` (`LoginApp`, `Launcher`) e `com.sistemalogin.controller` (`TelaLogin`, `TelaCadastro`);
- o `TelaLogin` passou a conferir os campos e o login `root` / `toor`, mostrando uma mensagem na tela.

Veja o [diagrama da v0.1.0](diagrama-classes-v0.1.0.md).

[Voltar à pasta anterior](README.md) · [README do projeto](../../README.md)
