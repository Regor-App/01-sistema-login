# Fluxo de navegação — v0.1.0

Caminho do usuário entre as telas da versão v0.1.0.

```mermaid
flowchart TD
    A(["Abrir o app"]) --> L["Tela Fazer Login"]

    L -->|"Entrar"| V{"Campos preenchidos?"}
    V -->|"Não"| M1["Mensagem: Preencha todos os campos."]
    V -->|"Sim"| C{"Usuário root e senha toor?"}
    C -->|"Sim"| M2["Mensagem: Login realizado com sucesso!"]
    C -->|"Não"| M3["Mensagem: Usuário ou senha incorretos."]
    M1 --> L
    M2 --> L
    M3 --> L

    L -->|"Não tem conta? Cadastre-se"| K["Tela Criar Conta"]
    K -->|"Cadastrar"| L
    K -->|"Voltar para Login"| L
```

## Observações

- As mensagens aparecem na própria tela de login, abaixo dos botões.
- O login aceita apenas o usuário fixo `root` com a senha `toor`.
- Na tela **Criar Conta**, o botão **Cadastrar** escreve o nome no console e volta ao login. Nesta versão nada é salvo.

As imagens de cada tela estão em [`mockups/`](../mockups/README.md).

[Voltar à pasta anterior](README.md) · [README do projeto](../../../README.md)
