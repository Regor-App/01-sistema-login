# Fluxo de navegação — v0.2.0

Caminho do usuário entre as telas da versão v0.2.0.

```mermaid
flowchart TD
    A(["Abrir o app"]) --> L["Tela Fazer Login"]

    L -->|"Entrar"| V{"Campos preenchidos?"}
    V -->|"Não"| M1["Mensagem: Preencha todos os campos."]
    V -->|"Sim"| C{"Conta cadastrada e senha certa?"}
    C -->|"Sim"| M2["Mensagem: Login realizado com sucesso!"]
    C -->|"Não"| M3["Mensagem: Usuário ou senha incorretos."]
    M1 --> L
    M2 --> L
    M3 --> L

    L -->|"Não tem conta? Cadastre-se"| K["Tela Criar Conta"]
    K -->|"Cadastrar"| W{"Campos preenchidos?"}
    W -->|"Não"| N1["Mensagem: Preencha todos os campos."]
    W -->|"Sim"| E{"E-mail já cadastrado?"}
    E -->|"Sim"| N2["Mensagem: Já existe uma conta com este e-mail."]
    E -->|"Não"| N3["Guarda a conta. Mensagem: Conta criada! Volte para o login."]
    N1 --> K
    N2 --> K
    N3 --> K
    K -->|"Voltar para Login"| L
```

## Observações

- O login aceita qualquer conta cadastrada e também `root` / `toor`, que já vem pronta.
- As contas ficam guardadas na memória. Ao fechar o app, as contas criadas somem.
- O e-mail é comparado sem diferenciar maiúsculas e minúsculas.
- Depois de cadastrar, a tela de cadastro continua aberta e os campos são limpos.

Para comparar, veja o [fluxo da v0.1.0](fluxo-navegacao-v0.1.0.md).

As imagens de cada tela estão em [`mockups/`](../mockups/README.md).

[Voltar à pasta anterior](README.md) · [README do projeto](../../../README.md)
