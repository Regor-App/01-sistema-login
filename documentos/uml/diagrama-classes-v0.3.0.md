# Diagrama de classes — v0.3.0

Classes do sistema de login na versão v0.3.0.

```mermaid
classDiagram
    class Application {
        <<JavaFX>>
    }

    class LoginApp {
        -int LARGURA$
        -int ALTURA$
        -Stage stage
        -RepositorioUsuarios repositorio
        +start(Stage primaryStage) void
        +getRepositorio() RepositorioUsuarios
        +mostrarTelaLogin() void
        +mostrarTelaCadastro() void
        +mostrarTelaEsqueciSenha() void
        +mostrarTelaCodigo(RecuperacaoSenha recuperacao) void
        +mostrarTelaNovaSenha(RecuperacaoSenha recuperacao) void
        +mostrarTelaSenhaAlterada() void
        -trocarTela(Parent formulario) void
        +main(String[] args)$ void
    }

    class Launcher {
        +main(String[] args)$ void
    }

    class Tela {
        <<abstract>>
        -double LARGURA_FORMULARIO$
        #LoginApp app
        +Tela(LoginApp app)
        +getLayout()* Parent
        #criarTitulo(String texto) Label
        #criarSubtitulo(String texto) Label
        #criarMensagem() Label
        #criarGrupo(String nome, TextInputControl campo) VBox
        #criarBotaoPrincipal(String texto) Button
        #criarLink(String texto) Button
        #criarLinhaLink(String pergunta, Button link) HBox
        #criarColuna(VBox cabecalho, VBox formulario) VBox
        #criarColuna(VBox cabecalho, VBox formulario, HBox linhaDeBaixo) VBox
    }

    class TelaLogin {
        +getLayout() Parent
    }
    class TelaCadastro {
        +getLayout() Parent
    }
    class TelaEsqueciSenha {
        +getLayout() Parent
    }
    class TelaCodigo {
        -RecuperacaoSenha recuperacao
        +getLayout() Parent
    }
    class TelaNovaSenha {
        -RecuperacaoSenha recuperacao
        +getLayout() Parent
    }
    class TelaSenhaAlterada {
        +getLayout() Parent
    }

    class RepositorioUsuarios {
        -List~Usuario~ usuarios
        +cadastrar(Usuario novo) boolean
        +buscarPorEmail(String email) Usuario
        +autenticar(String email, String senha) Usuario
    }

    class Usuario {
        -String nome
        -String email
        -String senha
        +getNome() String
        +getEmail() String
        +getSenha() String
        +setSenha(String senha) void
    }

    class RecuperacaoSenha {
        -Usuario usuario
        -String codigo
        +RecuperacaoSenha(Usuario usuario)
        -sortearCodigo() String
        +getUsuario() Usuario
        +getCodigo() String
        +codigoConfere(String digitado) boolean
        +trocarSenha(String novaSenha) void
    }

    Application <|-- LoginApp : herda
    Launcher ..> LoginApp : chama main()
    Tela <|-- TelaLogin
    Tela <|-- TelaCadastro
    Tela <|-- TelaEsqueciSenha
    Tela <|-- TelaCodigo
    Tela <|-- TelaNovaSenha
    Tela <|-- TelaSenhaAlterada
    Tela --> LoginApp : app
    LoginApp ..> Tela : cria as telas
    LoginApp *-- RepositorioUsuarios : repositorio
    RepositorioUsuarios o-- Usuario : usuarios
    TelaCadastro ..> Usuario : cria
    TelaEsqueciSenha ..> RecuperacaoSenha : cria
    TelaCodigo --> RecuperacaoSenha : recuperacao
    TelaNovaSenha --> RecuperacaoSenha : recuperacao
    RecuperacaoSenha --> Usuario : usuario
```

No diagrama, `#` é `protected`, `*` depois do método quer dizer `abstract` e `$` quer dizer `static`.

## Pacotes

| Pacote | Classes |
| --- | --- |
| `com.sistemalogin` | `LoginApp`, `Launcher` |
| `com.sistemalogin.controller` | `Tela`, `TelaLogin`, `TelaCadastro`, `TelaEsqueciSenha`, `TelaCodigo`, `TelaNovaSenha`, `TelaSenhaAlterada` |
| `com.sistemalogin.model` | `Usuario`, `RepositorioUsuarios`, `RecuperacaoSenha` |

## Responsabilidades

| Classe | Responsabilidade |
| --- | --- |
| `LoginApp` | Herda de `Application` (JavaFX). Abre a janela de 1100 x 700, monta a página em duas metades, liga o `login.css`, troca as telas e guarda o único `RepositorioUsuarios` do app. |
| `Tela` | Classe abstrata, base de todas as telas. Guarda o `LoginApp` e cria as partes que se repetem (título, campos, botões, links e a coluna). |
| `TelaLogin` | Monta a tela de login e confere a conta com `autenticar(...)`. Tem os links **Esqueceu a senha?** e **Cadastre-se**. |
| `TelaCadastro` | Monta a tela de cadastro, confere se as duas senhas são iguais e cria a conta com `cadastrar(...)`. |
| `TelaEsqueciSenha` | Passo 1: procura a conta pelo e-mail e cria a `RecuperacaoSenha`. |
| `TelaCodigo` | Passo 2: mostra o código (o app ainda não manda e-mail) e confere o código digitado. |
| `TelaNovaSenha` | Passo 3: confere a nova senha e troca a senha da conta. |
| `TelaSenhaAlterada` | Avisa que a senha foi trocada e volta para o login. |
| `Usuario` | Guarda nome, e-mail e senha de uma conta. Ganhou `setSenha(...)` para a recuperação de senha. |
| `RepositorioUsuarios` | Guarda a lista de contas na memória. Já começa com `root` / `toor`. |
| `RecuperacaoSenha` | Guarda a conta e o código de 6 dígitos sorteado. Confere o código e troca a senha. |

## Conceitos de POO usados

- **Herança:** as 6 telas herdam de `Tela` (`extends Tela`) e chamam `super(app)` no construtor.
- **Classe abstrata:** `Tela` não pode ser criada sozinha. O método `getLayout()` é `abstract`, então cada tela é obrigada a escrever o seu.
- **Sobrescrita:** cada tela escreve o seu `getLayout()` com `@Override`.
- **Sobrecarga:** `Tela` tem dois métodos `criarColuna(...)`, um com a linha de baixo e outro sem.
- **Encapsulamento:** `protected` deixa as telas filhas usarem `app` e os métodos de `Tela`. O código de `RecuperacaoSenha` é `private` e só é conferido por `codigoConfere(...)`.

## O que mudou desde a v0.2.0

- Classe nova `Tela`, base de todas as telas.
- `TelaLogin` e `TelaCadastro` passaram a herdar de `Tela`.
- `LoginApp` ganhou `LARGURA`, `ALTURA`, `trocarTela(...)` e os métodos das telas de recuperação de senha.
- Telas novas: `TelaEsqueciSenha`, `TelaCodigo`, `TelaNovaSenha` e `TelaSenhaAlterada`.
- Classe nova `RecuperacaoSenha` e método novo `Usuario.setSenha(...)`.

Veja também o [diagrama da v0.2.0](diagrama-classes-v0.2.0.md).

[Voltar à pasta anterior](README.md) · [README do projeto](../../README.md)
