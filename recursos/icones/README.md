# Ícones

Ícones do sistema de login.

## Conteúdo atual

| Arquivo | O que é | Onde aparece |
| --- | --- | --- |
| [`icone-app.png`](icone-app.png) | Ícone do app: o vaso com coração da logo v7, com os cantos arredondados (256 × 256). | Na janela e na barra de tarefas. |
| [`olho.svg`](olho.svg) | Olho aberto. | Botão de mostrar a senha (`CampoSenha`). |
| [`olho-riscado.svg`](olho-riscado.svg) | Olho com um risco. | O mesmo botão, quando a senha está aparecendo. |
| [`calendario.svg`](calendario.svg) | Calendário. | Botão do campo Data de nascimento (`login.css`). |
| [`seta-voltar.svg`](seta-voltar.svg) | Seta para a esquerda. | **Voltar** em cima do formulário e links de voltar (`Tela`). |
| [`google.svg`](google.svg) | G colorido do Google. | Botão **Continuar com Google** e tela **Complete seu cadastro** (`Tela`). |
| [`concluido.svg`](concluido.svg) | Círculo verde com o sinal de certo. | Tela **Senha alterada** (`Tela`). |
| [`regra-cumprida.svg`](regra-cumprida.svg) | Bolinha verde com o sinal de certo. | Dicas da força da senha na **Criar nova senha** (`MedidorSenha`). |
| [`.gitkeep`](.gitkeep) | Marcador que mantém a pasta no Git. | — |

## Como utilizar

Os SVGs são cópias dos desenhos que estão no código: o app desenha esses ícones com `SVGPath` (e o calendário com `-fx-shape` no `login.css`). Se mudar um ícone no código, mude o SVG daqui também.

O `icone-app.png` também está em `src/main/resources/com/sistemalogin/imagens/`, porque o app só carrega imagens de lá.

[Voltar à pasta anterior](../README.md) · [README do projeto](../../README.md)
