# Diagrama de classes — v0.1.0

Classes do sistema de login na versão v0.1.0.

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

## Pacotes

| Pacote | Classes |
| --- | --- |
| `com.sistemalogin` | `LoginApp`, `Launcher` |
| `com.sistemalogin.controller` | `TelaLogin`, `TelaCadastro` |

## Responsabilidades

| Classe | Responsabilidade |
| --- | --- |
| `LoginApp` | Herda de `Application` (JavaFX). Abre a janela e troca entre as telas de login e cadastro. |
| `Launcher` | Só chama `LoginApp.main()`. Serve para iniciar o app fora do sistema de módulos. |
| `TelaLogin` | Monta a tela de login. O botão **Entrar** confere os campos com `if` e mostra a mensagem na tela. |
| `TelaCadastro` | Monta a tela de cadastro. Nesta versão os dados não são salvos. |

## Relações

- **Herança:** `LoginApp` herda de `Application`, a classe base de todo app JavaFX.
- **Associação:** `TelaLogin` e `TelaCadastro` guardam uma referência ao `LoginApp` (atributo `app`). É por ela que pedem a troca de tela.
- **Dependência:** `LoginApp` cria um objeto `TelaLogin` ou `TelaCadastro` sempre que precisa mostrar a tela.

[Voltar à pasta anterior](README.md) · [README do projeto](../../README.md)
