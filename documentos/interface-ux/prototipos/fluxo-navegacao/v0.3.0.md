# Fluxo de navegação — v0.3.0

Caminho do usuário entre as telas da versão v0.3.0.

## Login e cadastro

```mermaid
flowchart TD
    A(["Abrir o app"]) --> L["Tela Entrar"]

    L -->|"Entrar"| V{"Campos preenchidos?"}
    V -->|"Não"| M1["Mensagem: Preencha todos os campos."]
    V -->|"Sim"| C{"Conta cadastrada e senha certa?"}
    C -->|"Sim"| M2["Mensagem: Login realizado com sucesso!"]
    C -->|"Não"| M3["Mensagem: Usuário ou senha incorretos."]
    M1 --> L
    M2 --> L
    M3 --> L

    L -->|"Ainda não tem conta? Cadastre-se"| K["Tela Criar conta"]
    K -->|"Cadastrar"| W{"Campos preenchidos?"}
    W -->|"Não"| N1["Mensagem: Preencha todos os campos."]
    W -->|"Sim"| S{"Senha e Confirmar senha iguais?"}
    S -->|"Não"| N4["Mensagem: As senhas não são iguais."]
    S -->|"Sim"| E{"E-mail já cadastrado?"}
    E -->|"Sim"| N2["Mensagem: Já existe uma conta com este e-mail."]
    E -->|"Não"| N3["Guarda a conta. Mensagem: Conta criada! Volte para o login."]
    N1 --> K
    N4 --> K
    N2 --> K
    N3 --> K
    K -->|"Já tem conta? Entrar"| L
```

## Recuperação de senha

```mermaid
flowchart TD
    L["Tela Entrar"] -->|"Esqueceu a senha?"| P1["01/03 Esqueceu a senha?"]

    P1 -->|"Enviar código"| Q1{"E-mail preenchido?"}
    Q1 -->|"Não"| R1["Mensagem: Preencha o e-mail."]
    Q1 -->|"Sim"| Q2{"Existe conta com este e-mail?"}
    Q2 -->|"Não"| R2["Mensagem: Não existe conta com este e-mail."]
    Q2 -->|"Sim"| P2["02/03 Digite o código (o código aparece na tela)"]
    R1 --> P1
    R2 --> P1
    P1 -->|"Lembrou a senha? Voltar para o login"| L

    P2 -->|"Verificar código"| Q3{"Código certo?"}
    Q3 -->|"Vazio"| R3["Mensagem: Digite o código."]
    Q3 -->|"Errado"| R4["Mensagem: Código incorreto."]
    Q3 -->|"Certo"| P3["03/03 Criar nova senha"]
    R3 --> P2
    R4 --> P2
    P2 -->|"Não recebeu? Reenviar código"| P2

    P3 -->|"Alterar senha"| Q4{"Campos preenchidos e iguais?"}
    Q4 -->|"Vazio"| R5["Mensagem: Preencha todos os campos."]
    Q4 -->|"Diferentes"| R6["Mensagem: As senhas não são iguais."]
    Q4 -->|"Sim"| P4["Senha alterada!"]
    R5 --> P3
    R6 --> P3
    P3 -->|"Lembrou a senha? Voltar para o login"| L

    P4 -->|"Ir para o login"| L
```

## Observações

- Os títulos das telas mudaram: **Fazer Login** virou **Entrar** e **Criar Conta** virou **Criar conta**.
- Os botões de trocar de tela viraram links: **Cadastre-se**, **Entrar** e **Esqueceu a senha?**.
- O cadastro tem o campo novo **Confirmar senha**. As duas senhas precisam ser iguais.
- O app ainda não manda e-mail. Por isso a tela **Digite o código** mostra o código numa caixa cinza.
- **Reenviar código** sorteia um código novo. O código antigo deixa de valer.
- Depois de trocar a senha, a senha antiga não entra mais.
- As contas ficam guardadas na memória. Ao fechar o app, as contas criadas e as senhas trocadas voltam ao início.

Para comparar, veja o [fluxo da v0.2.0](fluxo-navegacao-v0.2.0.md).

As imagens de cada tela estão em [`mockups/`](../mockups/README.md).

[Voltar à pasta anterior](README.md) · [README do projeto](../../../README.md)
