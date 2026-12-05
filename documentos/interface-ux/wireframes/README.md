# Wireframes

Imagens de cada versão do design, separadas em uma pasta por tela. Os designs v0 e v1 são desenhos a lápis, feitos à mão. A partir do v2, são as telas do jeito que ficaram no app. Cada versão do design tem um número (v0, v1, v2...), separado da versão do sistema.

## Pastas

| Pasta | Tela | Designs |
| --- | --- | --- |
| [`login/`](login/README.md) | Entrar | v0, v1, v2, v3, v4, v5, v6 |
| [`cadastro/`](cadastro/README.md) | Criar conta | v0, v1, v2, v3, v4, v5, v6 |
| [`esqueceu-senha/`](esqueceu-senha/README.md) | Esqueceu a senha? | v1, v2, v3, v4, v5, v6 |
| [`codigo/`](codigo/README.md) | Digite o código | v1, v2, v3, v4, v5, v6 |
| [`nova-senha/`](nova-senha/README.md) | Criar nova senha | v1, v2, v3, v4, v5, v6 |
| [`senha-alterada/`](senha-alterada/README.md) | Senha alterada! | v1, v2, v3, v4, v5, v6 |
| [`completar-cadastro/`](completar-cadastro/README.md) | Complete seu cadastro | v6 |

Dentro de cada pasta, cada arquivo tem o nome do design: `design-v0.jpg`, `design-v1.jpg`...

## Versões do design

| Design | Como as telas são | Versão do sistema |
| --- | --- | --- |
| **v0** | Desenho a lápis do visual padrão do JavaFX | v0.0.0 a v0.2.0 |
| **v1** | Rascunho a lápis, formato notebook | v0.3.0 |
| **v2** | Preto, branco e cinza, como ficou no app | v0.3.0 |
| **v3** | Cores do Regor e imagem na metade direita | v0.4.0 |
| **v4** | Verde-petróleo e coral, ilustrações, olho na senha | v0.5.0 |
| **v5** | Azul, campos só com uma linha, botões arredondados e passos da recuperação no painel | v0.6.0 |
| **v6** | Design final: rosa e coral, ilustrações novas, entrar com o Google | v0.9.0 |

O design v6 é o design final. Ele entrou no app na v0.9.0.

A partir do design v4, as imagens são PNG em 2200 x 1400 (o dobro da janela de 1100 x 700), para ficarem nítidas no GitHub.

## Design v0

Nessa época o sistema só tinha login e cadastro.

| Fazer Login | Criar Conta |
| --- | --- |
| ![Fazer Login](login/design-v0.jpg) | ![Criar Conta](cadastro/design-v0.jpg) |

## Design v1

Cada tela tem o formulário na metade esquerda e o espaço da imagem (o X) na metade direita. A recuperação de senha começa neste design.

| Entrar | Criar conta | Esqueceu a senha? |
| --- | --- | --- |
| ![Entrar](login/design-v1.jpg) | ![Criar conta](cadastro/design-v1.jpg) | ![Esqueceu a senha](esqueceu-senha/design-v1.jpg) |

| Digite o código | Criar nova senha | Senha alterada! |
| --- | --- | --- |
| ![Digite o código](codigo/design-v1.jpg) | ![Criar nova senha](nova-senha/design-v1.jpg) | ![Senha alterada](senha-alterada/design-v1.jpg) |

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

No app, algumas partes ficaram diferentes das imagens do design: o login pede o **nome de usuário** (o servidor só aceita o nome de usuário) e o cadastro também tem o campo **Nome de usuário**; a tela do código mostra o código, porque o app ainda não manda e-mail, e não tem o tempo para reenviar; e a **Senha alterada!** não tem a caixa com os avisos, porque o app ainda não faz o que ela diz. As imagens do app estão em [`mockups`](../mockups/README.md#novidades-da-v090-design-v6-e-continuar-com-google).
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

Mais telas tiradas do app, com mensagens de erro, estão em [`mockups/`](../mockups/README.md) (uma pasta por tela: `v0.0.0*.png` a `v0.2.0*.png` para o design v0, `v0.3.0*.png` para o design v2 e `v0.4.0*.png` para o design v3).

- [`.gitkeep`](.gitkeep): marcador que mantém a pasta no Git.

## Como utilizar

Cada tela tem a sua pasta. Para um design novo, salve a imagem de cada tela como `design-vN.png` dentro da pasta da tela.

[Voltar à pasta anterior](../README.md) · [README do projeto](../../../README.md)
