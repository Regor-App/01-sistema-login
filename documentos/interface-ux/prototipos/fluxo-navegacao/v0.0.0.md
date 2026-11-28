# Fluxo de navegação — v0.0.0

Caminho do usuário entre as telas da versão original (v0.0.0).

```mermaid
flowchart TD
    A(["Abrir o app"]) --> L["Tela Fazer Login"]

    L -->|"Entrar"| C["Console: Tentando logar com: (e-mail)"]
    C --> L

    L -->|"Não tem conta? Cadastre-se"| K["Tela Criar Conta"]
    K -->|"Cadastrar"| S["Console: Usuário cadastrado: (nome)"]
    S --> L
    K -->|"Voltar para Login"| L
```

## Observações

- Nesta versão, o botão **Entrar** não confere nada: só escreve o e-mail digitado no console e continua na tela de login.
- Na tela **Criar Conta**, o botão **Cadastrar** escreve o nome no console e volta ao login. Nada é salvo.
- Nenhuma mensagem aparece na tela.

Para comparar, veja o [fluxo da v0.1.0](fluxo-navegacao-v0.1.0.md), que acrescenta a validação do login.

As imagens das telas estão em [`mockups/`](../mockups/README.md).

[Voltar à pasta anterior](README.md) · [README do projeto](../../../README.md)
