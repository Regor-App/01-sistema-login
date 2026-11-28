# Mockups

Imagens das telas tiradas do app em execução, separadas pela versão do sistema (`v0.X.0-*.png`).

## Conteúdo atual

| Arquivo | Tela | Versão |
| --- | --- | --- |
| [`v0.0.0-login.png`](v0.0.0-login.png) | Login | v0.0.0 |
| [`v0.0.0-cadastro.png`](v0.0.0-cadastro.png) | Cadastro (igual na v0.1.0) | v0.0.0 e v0.1.0 |
| [`v0.1.0-login-campos-vazios.png`](v0.1.0-login-campos-vazios.png) | Login com campo vazio | v0.1.0 |
| [`v0.1.0-login-erro.png`](v0.1.0-login-erro.png) | Login com dados errados | v0.1.0 |
| [`v0.1.0-login-sucesso.png`](v0.1.0-login-sucesso.png) | Login com `root` / `toor` | v0.1.0 |
| [`v0.2.0-cadastro-sucesso.png`](v0.2.0-cadastro-sucesso.png) | Cadastro com conta criada | v0.2.0 |
| [`v0.2.0-cadastro-email-repetido.png`](v0.2.0-cadastro-email-repetido.png) | Cadastro com e-mail já usado | v0.2.0 |
| [`v0.2.0-login-conta-nova.png`](v0.2.0-login-conta-nova.png) | Login com a conta criada | v0.2.0 |
| [`v0.3.0-login.png`](v0.3.0-login.png) | Login | v0.3.0 |
| [`v0.3.0-cadastro.png`](v0.3.0-cadastro.png) | Cadastro | v0.3.0 |
| [`v0.3.0-cadastro-senhas-diferentes.png`](v0.3.0-cadastro-senhas-diferentes.png) | Cadastro com senhas diferentes | v0.3.0 |
| [`v0.3.0-esqueceu-senha.png`](v0.3.0-esqueceu-senha.png) | Esqueceu a senha (passo 1) | v0.3.0 |
| [`v0.3.0-codigo.png`](v0.3.0-codigo.png) | Digite o código (passo 2) | v0.3.0 |
| [`v0.3.0-nova-senha.png`](v0.3.0-nova-senha.png) | Criar nova senha (passo 3) | v0.3.0 |
| [`v0.3.0-senha-alterada.png`](v0.3.0-senha-alterada.png) | Senha alterada | v0.3.0 |
| [`v0.4.0-login.png`](v0.4.0-login.png) | Login | v0.4.0 |
| [`v0.4.0-cadastro.png`](v0.4.0-cadastro.png) | Cadastro | v0.4.0 |
| [`v0.4.0-cadastro-senhas-diferentes.png`](v0.4.0-cadastro-senhas-diferentes.png) | Cadastro com senhas diferentes | v0.4.0 |
| [`v0.4.0-esqueceu-senha.png`](v0.4.0-esqueceu-senha.png) | Esqueceu a senha (passo 1) | v0.4.0 |
| [`v0.4.0-codigo.png`](v0.4.0-codigo.png) | Digite o código (passo 2) | v0.4.0 |
| [`v0.4.0-nova-senha.png`](v0.4.0-nova-senha.png) | Criar nova senha (passo 3) | v0.4.0 |
| [`v0.4.0-senha-alterada.png`](v0.4.0-senha-alterada.png) | Senha alterada | v0.4.0 |

- [`.gitkeep`](.gitkeep): marcador que mantém a pasta no Git.

As imagens foram tiradas do aplicativo em execução. Até a v0.2.0 as telas usam o visual padrão do JavaFX, sem CSS. A partir da v0.3.0 elas usam o `login.css`.

## Comparação v0.0.0 e v0.1.0

A v0.1.0 mantém o desenho da v0.0.0. A única mudança visual é a mensagem abaixo dos botões.

| v0.0.0 | v0.1.0 |
| --- | --- |
| ![Login v0.0.0](v0.0.0-login.png) | ![Login v0.1.0 com sucesso](v0.1.0-login-sucesso.png) |

### Mensagens da v0.1.0

| Campo vazio | Dados errados | `root` / `toor` |
| --- | --- | --- |
| ![Campo vazio](v0.1.0-login-campos-vazios.png) | ![Dados errados](v0.1.0-login-erro.png) | ![Sucesso](v0.1.0-login-sucesso.png) |

## Novidades da v0.2.0

O desenho das telas não mudou. A tela de cadastro ganhou uma mensagem abaixo dos botões.

| Conta criada | E-mail repetido | Login com a conta nova |
| --- | --- | --- |
| ![Conta criada](v0.2.0-cadastro-sucesso.png) | ![E-mail repetido](v0.2.0-cadastro-email-repetido.png) | ![Login com a conta nova](v0.2.0-login-conta-nova.png) |

## Novidades da v0.3.0: design v2 (preto, branco e cinza)

Primeira versão do design, feita do zero, no formato notebook (janela de 1100 x 700). É um rascunho em preto, branco e cinza: a página tem duas metades, com o formulário à esquerda e o espaço da imagem à direita. A cada versão o design chega mais perto do design final, previsto para a v1.0.0.

O rascunho a lápis destas telas (design v1) e as imagens do design v2 estão em [`wireframes/`](../wireframes/README.md) (`design-v1.jpg` e `design-v2.jpg` na pasta de cada tela). Os desenhos das telas da v0.0.0 também estão lá (`design-v0.jpg`).

| Login | Cadastro | Senhas diferentes |
| --- | --- | --- |
| ![Login v0.3.0](v0.3.0-login.png) | ![Cadastro v0.3.0](v0.3.0-cadastro.png) | ![Senhas diferentes](v0.3.0-cadastro-senhas-diferentes.png) |

### Recuperação de senha

| 1. Esqueceu a senha | 2. Digite o código | 3. Criar nova senha | Senha alterada |
| --- | --- | --- | --- |
| ![Esqueceu a senha](v0.3.0-esqueceu-senha.png) | ![Digite o código](v0.3.0-codigo.png) | ![Criar nova senha](v0.3.0-nova-senha.png) | ![Senha alterada](v0.3.0-senha-alterada.png) |

## Novidades da v0.4.0: design v3 (cores do Regor)

O layout das telas é o mesmo da v0.3.0 (design v2). Mudaram as cores: fundo claro, textos escuros e botão, links e campo selecionado em vermelho. A metade direita ganhou a imagem do Regor, que cobre o espaço todo sem esticar.

| Login | Cadastro | Senhas diferentes |
| --- | --- | --- |
| ![Login v0.4.0](v0.4.0-login.png) | ![Cadastro v0.4.0](v0.4.0-cadastro.png) | ![Senhas diferentes](v0.4.0-cadastro-senhas-diferentes.png) |

### Recuperação de senha

| 1. Esqueceu a senha | 2. Digite o código | 3. Criar nova senha | Senha alterada |
| --- | --- | --- | --- |
| ![Esqueceu a senha](v0.4.0-esqueceu-senha.png) | ![Digite o código](v0.4.0-codigo.png) | ![Criar nova senha](v0.4.0-nova-senha.png) | ![Senha alterada](v0.4.0-senha-alterada.png) |

## Como utilizar

Registre cores, tipografia, botões e estados visuais. Identifique tela e versão em cada arquivo.

[Voltar à pasta anterior](../README.md) · [README do projeto](../../../README.md)
