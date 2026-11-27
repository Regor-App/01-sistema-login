# Diagrama de classes — v0.2.0

Classes do sistema de login na versão v0.2.0.

```mermaid
classDiagram
    class Application {
        <<JavaFX>>
    }

    class LoginApp {
        -Stage stage
        -RepositorioUsuarios repositorio
        +start(Stage primaryStage) void
        +getRepositorio() RepositorioUsuarios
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

    class RepositorioUsuarios {
        -List~Usuario~ usuarios
        +RepositorioUsuarios()
        +cadastrar(Usuario novo) boolean
        +buscarPorEmail(String email) Usuario
        +autenticar(String email, String senha) Usuario
    }

    class Usuario {
        -String nome
        -String email
        -String senha
        +Usuario(String nome, String email, String senha)
        +getNome() String
        +getEmail() String
        +getSenha() String
    }

    Application <|-- LoginApp : herda
    Launcher ..> LoginApp : chama main()
    LoginApp ..> TelaLogin : cria
    LoginApp ..> TelaCadastro : cria
    LoginApp *-- RepositorioUsuarios : repositorio
    RepositorioUsuarios o-- Usuario : usuarios
    TelaLogin --> LoginApp : app
    TelaCadastro --> LoginApp : app
    TelaCadastro ..> Usuario : cria
```

## Pacotes

| Pacote | Classes |
| --- | --- |
| `com.sistemalogin` | `LoginApp`, `Launcher` |
| `com.sistemalogin.controller` | `TelaLogin`, `TelaCadastro` |
| `com.sistemalogin.model` | `Usuario`, `RepositorioUsuarios` |

## Responsabilidades

| Classe | Responsabilidade |
| --- | --- |
| `LoginApp` | Herda de `Application` (JavaFX). Abre a janela, troca as telas e guarda o único `RepositorioUsuarios` do app. |
| `Launcher` | Só chama `LoginApp.main()`. |
| `TelaLogin` | Monta a tela de login e confere a conta com `autenticar(...)`. |
| `TelaCadastro` | Monta a tela de cadastro, valida os campos e cria a conta com `cadastrar(...)`. |
| `Usuario` | Guarda nome, e-mail e senha de uma conta. Os atributos são `private` e só podem ser lidos pelos getters. |
| `RepositorioUsuarios` | Guarda a lista de contas na memória. Já começa com `root` / `toor`. |

## Relações

- **Herança:** `LoginApp` herda de `Application`.
- **Composição:** `LoginApp` cria e guarda o `RepositorioUsuarios`. O repositório existe enquanto o app está aberto.
- **Agregação:** `RepositorioUsuarios` guarda uma lista de objetos `Usuario`.
- **Associação:** `TelaLogin` e `TelaCadastro` guardam o `LoginApp` e chegam ao repositório por `app.getRepositorio()`. Assim as duas telas usam a mesma lista.

## O que mudou desde a v0.1.0

- Pacote novo `com.sistemalogin.model`, com as classes `Usuario` e `RepositorioUsuarios`.
- `LoginApp` ganhou o atributo `repositorio` e o método `getRepositorio()`.
- `TelaLogin` deixou de usar o `if` fixo com `root` / `toor` e passou a chamar `autenticar(...)`.
- `TelaCadastro` passou a guardar a conta e a mostrar mensagens na tela.

Veja também o [diagrama da v0.1.0](diagrama-classes-v0.1.0.md).

[Voltar à pasta anterior](README.md) · [README do projeto](../../README.md)
