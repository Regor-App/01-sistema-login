# Design

Imagens de cada versão do design com cor e ilustração (designs v2 a v7), separadas em uma pasta por tela. Mostram como cada tela ia ficar, antes de o código ser feito. Os desenhos a lápis (designs v0 e v1) estão em [`wireframes/`](../../wireframes/README.md), e os prints do app rodando, em [`telas/`](../telas/README.md).

## Pastas

| Pasta | Tela | Designs |
| --- | --- | --- |
| [`login/`](login/README.md) | Entrar | v2, v3, v4, v5, v6, v7 |
| [`cadastro/`](cadastro/README.md) | Criar conta | v2, v3, v4, v5, v6 |
| [`esqueceu-senha/`](esqueceu-senha/README.md) | Esqueceu a senha? | v2, v3, v4, v5, v6 |
| [`codigo/`](codigo/README.md) | Digite o código | v2, v3, v4, v5, v6 |
| [`nova-senha/`](nova-senha/README.md) | Criar nova senha | v2, v3, v4, v5, v6 |
| [`senha-alterada/`](senha-alterada/README.md) | Senha alterada! | v2, v3, v4, v5, v6 |
| [`completar-cadastro/`](completar-cadastro/README.md) | Complete seu cadastro | v6 |

## Versões do design

| Design | Como as telas são | Versão do sistema |
| --- | --- | --- |
| **v2** | Preto, branco e cinza, como ficou no app | v0.3.0 |
| **v3** | Cores do Regor e imagem na metade direita | v0.4.0 |
| **v4** | Verde-petróleo e coral, ilustrações, olho na senha | v0.5.0 |
| **v5** | Azul, campos só com uma linha, botões arredondados e passos da recuperação no painel | v0.6.0 |
| **v6** | Design final: rosa e coral, ilustrações novas, entrar com o Google | v0.9.0 |
| **v7** | O design v6 com a logo do Regor no lugar da ilustração do login | v1.1.0 |

O design v6 é o design final. Ele entrou no app na v0.9.0. O design v7, da v1.1.0, muda só a tela de login.

A partir do design v4, as imagens são PNG em 2200 x 1400 (o dobro da janela de 1100 x 700), para ficarem nítidas no GitHub.

## Design v2

O rascunho do design v1 passado para o app, em preto, branco e cinza.

| Entrar | Criar conta | Esqueceu a senha? |
| --- | --- | --- |
| ![Entrar](login/design-v2.jpg) | ![Criar conta](cadastro/design-v2.jpg) | ![Esqueceu a senha](esqueceu-senha/design-v2.jpg) |

| Digite o código | Criar nova senha | Senha alterada! |
| --- | --- | --- |
| ![Digite o código](codigo/design-v2.jpg) | ![Criar nova senha](nova-senha/design-v2.jpg) | ![Senha alterada](senha-alterada/design-v2.jpg) |

## Design v3

O mesmo layout do design v2, com as cores do Regor (fundo claro, botão e links em vermelho) e a imagem do Regor na metade direita.

| Entrar | Criar conta | Esqueceu a senha? |
| --- | --- | --- |
| ![Entrar](login/design-v3.jpg) | ![Criar conta](cadastro/design-v3.jpg) | ![Esqueceu a senha](esqueceu-senha/design-v3.jpg) |

| Digite o código | Criar nova senha | Senha alterada! |
| --- | --- | --- |
| ![Digite o código](codigo/design-v3.jpg) | ![Criar nova senha](nova-senha/design-v3.jpg) | ![Senha alterada](senha-alterada/design-v3.jpg) |

## Design v4

Design que entrou no app na **v0.5.0**. No app, o cadastro também pede nome de usuário e data de nascimento, que não aparecem nestas imagens. As cores mudam para verde-petróleo (`#12353A`) e coral (`#C2412D`), com a fonte Plus Jakarta Sans e o logo "regor." no canto. A foto do Regor dá lugar a uma ilustração diferente em cada tela. Entram ideias novas: olho para mostrar a senha, barra com os 3 passos da recuperação de senha, código em 6 quadrados e barra de força da nova senha.

| Entrar | Criar conta | Esqueceu a senha? |
| --- | --- | --- |
| ![Entrar](login/design-v4.png) | ![Criar conta](cadastro/design-v4.png) | ![Esqueceu a senha](esqueceu-senha/design-v4.png) |

| Digite o código | Criar nova senha | Senha alterada! |
| --- | --- | --- |
| ![Digite o código](codigo/design-v4.png) | ![Criar nova senha](nova-senha/design-v4.png) | ![Senha alterada](senha-alterada/design-v4.png) |

## Design v5

Design que entrou no app na **v0.6.0**. No app, o cadastro também pede nome de usuário e data de nascimento, que não aparecem nestas imagens. Muda a cor e o formato. As cores são azul-marinho (`#0F2A4A`) no texto e no painel da direita, azul (`#1D5FD1`) nos botões e links, e amarelo (`#F5B841`) só nos detalhes. O formato: os campos não têm caixa, só uma linha embaixo, com o nome em letras maiúsculas pequenas; os botões são bem arredondados e têm uma seta; o link de troca ("Cadastre-se", "Entrar", "Voltar para o login") fica no canto de cima; nas telas de recuperação, o painel da direita mostra os 3 passos em lista; o código fica em 6 dígitos grandes sobre uma linha; e a tela de senha alterada fica centralizada.

| Entrar | Criar conta | Esqueceu a senha? |
| --- | --- | --- |
| ![Entrar](login/design-v5.png) | ![Criar conta](cadastro/design-v5.png) | ![Esqueceu a senha](esqueceu-senha/design-v5.png) |

| Digite o código | Criar nova senha | Senha alterada! |
| --- | --- | --- |
| ![Digite o código](codigo/design-v5.png) | ![Criar nova senha](nova-senha/design-v5.png) | ![Senha alterada](senha-alterada/design-v5.png) |

## Design v6

O design final, que entrou no app na **v0.9.0**. Ele parte das telas da pasta de design final do grupo e foi ajustado para o sistema de login. As cores são rosa (`#E9A296`) no fundo, coral (`#C4413A`) nos botões e links e vinho (`#3A1218`) no texto, com a fonte Noto Sans e o logo "regor." no canto. O formulário fica à esquerda e a ilustração à direita, dentro de um cartão com cantos arredondados.

O que mudou em relação às telas originais do design final:

- **Entrar com o Google:** o login e o cadastro ganharam uma linha com "ou" e o botão **Continuar com Google**.
- **Tela nova, Complete seu cadastro:** aparece na primeira vez que a pessoa entra com o Google, para pedir a data de nascimento.
- **Idade mínima de 15 anos** no cadastro e na tela nova.
- **Saíram** o "Manter conectado" do login e a caixa "Concordo com os Termos de Uso" do cadastro.

No app, algumas partes ficaram diferentes das imagens do design: o login pede o **nome de usuário** (o servidor só aceita o nome de usuário) e o cadastro também tem o campo **Nome de usuário**; a tela do código mostra o código, porque o app ainda não manda e-mail, e não tem o tempo para reenviar; e a **Senha alterada!** não tem a caixa com os avisos, porque o app ainda não faz o que ela diz. As imagens do app estão em [`telas`](../telas/README.md#novidades-da-v090-design-v6-e-continuar-com-google).
- **Barra de força da nova senha** com o nome do nível: Senha fraca, média, boa e forte.
- **Ilustrações:** o homem foi redesenhado, e a logo do vaso com coração aparece na notificação do código. No notebook da tela Criar nova senha aparece a logo da empresa.

O nome de usuário, que o app pede desde a v0.5.0, não aparece nestas imagens.

| Entrar | Criar conta | Complete seu cadastro |
| --- | --- | --- |
| ![Entrar](login/design-v6.png) | ![Criar conta](cadastro/design-v6.png) | ![Complete seu cadastro](completar-cadastro/design-v6.png) |

| Esqueceu a senha? | Digite o código | Criar nova senha |
| --- | --- | --- |
| ![Esqueceu a senha](esqueceu-senha/design-v6.png) | ![Digite o código](codigo/design-v6.png) | ![Criar nova senha](nova-senha/design-v6.png) |

| Senha alterada! | Senha forte | Menos de 15 anos |
| --- | --- | --- |
| ![Senha alterada](senha-alterada/design-v6.png) | ![Senha forte](nova-senha/design-v6-forte.png) | ![Menos de 15 anos](completar-cadastro/design-v6-erro.png) |

## Design v7

Design que entrou no app na **v1.1.0**. Mantém tudo do design v6 e muda só a tela **Entrar**: a ilustração da direita virou a logo do Regor, no estilo do painel do app do projeto livre. O rosto com óculos, em vinho (`#6E2A27`), fica num círculo branco com uma borda rosa, e embaixo aparecem o nome **Regor** e a frase **Seu espaço para conexões.** O fundo rosa-claro (`#FBE6E2`) e as formas nos cantos continuam.

| Entrar |
| --- |
| ![Entrar](login/design-v7.png) |

[Voltar à pasta anterior](../README.md) · [README do projeto](../../../../README.md)
