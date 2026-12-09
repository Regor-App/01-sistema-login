# 🔐 Regor App — Sistema de Login

Sistema de autenticação do projeto **Regor App**, desenvolvido para a disciplina de **Programação Orientada a Objetos (POO)**.

O módulo utiliza **Java 21, JavaFX e Maven**. As telas são montadas direto no código Java. A versão atual possui telas de login, cadastro e recuperação de senha no formato notebook, e o login e o cadastro já são feitos pelo servidor do Regor.

**Status:** v1.1.0 - Falta testar com o banco de dados · **Design:** v7 (rosa e coral, com a logo do Regor no login)

### O que já está funcionando (v0.0.0)
- Estrutura inicial do projeto em Java 21 com JavaFX e Maven
- Tela de Login("TelaLogin")
- Tela de Cadastro("TelaCadastro")
- Navegação entre as telas login e cadastro via "LoginApp"

### O que entrou na v0.1.0
- Pacotes organizados em `com.sistemalogin` e `com.sistemalogin.controller`
- Validação de campos vazios no login
- Login com usuário e senha fixos (`root` / `toor`), conferidos com `if`
- Mensagem de resultado na tela de login
- Documentação: diagrama de classes, fluxo de navegação e imagens das telas em [`documentos/`](documentos/README.md)

### O que entrou na v0.2.0
- Classes `Usuario` e `RepositorioUsuarios` no pacote `com.sistemalogin.model`
- Cadastro que guarda a conta, com validação de campos vazios e de e-mail repetido
- Login que aceita as contas cadastradas (o `root` / `toor` continua funcionando)
- Mensagens de resultado na tela de cadastro

### O que entrou na v0.3.0
- Rascunho do design, feito do zero, no formato notebook (janela de 1100 x 700)
- Página em duas metades: formulário à esquerda e espaço da imagem à direita (por enquanto, um fundo cinza)
- O arquivo `login.css` foi refeito e agora é usado pelas telas
- Classe abstrata `Tela`, base de todas as telas: cria título, campos, botões e links com as classes do CSS
- Campo **Confirmar senha** no cadastro, com a mensagem **As senhas não são iguais.**
- Recuperação de senha em 3 passos: **Esqueceu a senha?**, **Digite o código** e **Criar nova senha**, mais a tela **Senha alterada!**
- Classe `RecuperacaoSenha`, que sorteia o código de 6 dígitos e troca a senha da conta
- Imagens das telas em [`documentos/interface-ux/mockups/`](documentos/interface-ux/mockups/README.md)

O design vai evoluir a cada versão até chegar ao design final na v1.0.0.

### O que entrou na v0.3.1
- Numeração própria para o design, igual aos logos: o rascunho da v0.3.0 é o **design v0**
- Desenhos à mão renomeados para `design-v0-*.jpg` em [`documentos/interface-ux/wireframes/`](documentos/interface-ux/wireframes/README.md)
- READMEs das pastas atualizados (documentos, interface-ux, mockups, protótipos, UML, recursos e apoio)
- O código não mudou

### O que entrou na v0.3.2
- Os desenhos voltam a usar o número da versão do sistema, igual às imagens de `mockups` (sem numeração própria do design)
- Desenhos a lápis das telas da v0.0.0: `v0.0.0-login.jpg` e `v0.0.0-cadastro.jpg`
- Fotos novas e mais nítidas de "Esqueceu a senha?", "Criar nova senha" e "Senha alterada!"
- O código não mudou

### O que entrou na v0.3.3
- Nomes finais dos desenhos: o rascunho das 6 telas é o **design v0** (`design-v0-*.jpg`), e os desenhos da tela antiga do JavaFX são `javafx-login.jpg` e `javafx-cadastro.jpg`
- O código não mudou

### Depois da v0.3.3 (sem versão nova)
- O visual padrão do JavaFX passou a ser o **design v0** (`design-v0-login.jpg` e `design-v0-cadastro.jpg`), e o rascunho das 6 telas passou a ser o **design v1** (`design-v1-*.jpg`)
- O código não mudou

### O que entrou na v0.4.0
- Cores do Regor nas telas (`login.css`): fundo claro, botão e links em vermelho
- Imagem do Regor na metade direita (`src/main/resources/com/sistemalogin/imagens/perfil-regor.jpg`), sem esticar quando a janela muda de tamanho
- As duas metades da tela ficam sempre com 50% da largura

### O que entrou na v0.5.0
- Visual do **design v4**: verde-petróleo e coral, logo "regor." no canto e uma ilustração diferente em cada tela (no lugar da foto do Regor)
- Olho para mostrar e esconder a senha (classe `CampoSenha`)
- Código de recuperação em 6 quadrados (classe `CampoCodigo`) e barra com os 3 passos da recuperação
- Cadastro com **nome de usuário** e **data de nascimento**, iguais às colunas `username` e `birth_date` do banco do servidor
- `Usuario` com nome completo, nome de usuário, e-mail, data de nascimento e senha (sem `id`: o `id` fica só no servidor)
- Login pelo **e-mail** ou pelo **nome de usuário**; o cadastro não deixa repetir nenhum dos dois

### O que entrou na v0.5.1
- Classe `Validacao`, com as regras dos campos num lugar só
- Cadastro confere o nome de usuário (3 a 32 letras, números, ponto ou `_`, sem espaços), o e-mail (com `@` e ponto) e a data de nascimento (entre 1900 e hoje)
- Senha com pelo menos 8 caracteres no cadastro e na nova senha, com a dica "Mínimo de 8 caracteres."

### O que entrou na v0.5.2
- `RepositorioUsuarios` virou **interface**, e a lista de contas na memória foi para a classe `RepositorioMemoria`. Assim, quando o servidor ficar pronto, basta trocar a classe que o `LoginApp` cria
- Limpeza: saiu a mensagem de teste "Tentando logar com: ..." do console, os arquivos FXML antigos e a dependência `javafx.fxml`
- O app funciona igual à v0.5.1

### O que entrou na v0.6.0
- Visual do **design v5** (azul): azul-marinho e azul, campos só com uma linha embaixo, botões arredondados com seta
- Link de troca de tela no canto de cima: **Cadastre-se**, **Entrar** e **Voltar para o login**
- Painel azul do lado direito com o logo "regor." e, na recuperação de senha, os 3 passos (o atual em amarelo, os feitos com ✓)
- A tela do código ganhou **Voltar para o login**, e o **Reenviar código** fica ao lado do botão
- A janela fica dividida em 60% para o formulário e 40% para o painel

### O que entrou na v0.7.0
- Login e cadastro pelo **servidor do Regor** (`regor_backend`, do projeto livre), com a classe nova `RepositorioServidor`, que manda JSON pelo `HttpClient` do Java para `POST /api/auth/login` e `POST /api/auth/register`
- O login pede só o **nome de usuário**, porque a rota de login do servidor não aceita o e-mail
- O token que o servidor devolve no login fica guardado no `RepositorioServidor`, para as próximas versões
- Enum `ResultadoCadastro` (conta criada, nome de usuário já usado ou e-mail já usado) e exceção `ErroServidorException`
- Mensagens novas: **Não foi possível conectar ao servidor.**, **O servidor teve um erro. Tente de novo mais tarde.** e, na recuperação de senha, **A recuperação de senha ainda não funciona pelo servidor.**

### O que entrou na v0.7.1
- Data de nascimento com as barras automáticas: a pessoa digita só os números (`10052005` vira `10/05/2005`), com a classe nova `CampoData`
- Quando o erro é da senha (senha errada no login, senha curta ou senhas diferentes), o campo da senha e o nome dele ficam vermelhos e o campo treme. O vermelho some quando a pessoa digita de novo

### O que entrou na v0.8.0
- Classe nova `Sessao`: guarda o token do login num arquivo do computador (`.regor/sessao.txt`, na pasta do usuário). O arquivo tem só o token: nem a senha nem os dados da conta
- Da próxima vez que o app abrir, se o token estiver guardado, a pessoa entra direto, sem digitar a senha
- Tela nova `TelaInicio`, que aparece depois do login, com o botão **Sair**. Sair apaga o token e volta para o login
- A interface `RepositorioUsuarios` ganhou `getToken()`

### O que entrou na v0.9.0
- Saíram a tela **Início**, o botão **Sair** e o token guardado no computador (classe `Sessao`). A tela depois do login, o **Sair** e o entrar direto ficam para o projeto livre. O app sempre abre no login, e o login mostra de novo **Login realizado com sucesso!**, agora em verde
- Visual do **design v6** (rosa e coral, o design final): fundo rosa com um cartão, formulário à esquerda e ilustração à direita, campos com borda, fonte Noto Sans e os passos da recuperação em cima do formulário (`01/03`, `02/03`, `03/03`), com o **Voltar**
- Idade mínima de **15 anos** no cadastro: **Você precisa ter 15 anos ou mais para usar o Regor.** O campo da data fica vermelho e treme
- Força da senha na **Criar nova senha**: 4 barrinhas com o nome (**Senha fraca**, **Senha média**, **Senha boa** ou **Senha forte**) e 4 dicas que ficam verdes (classe nova `MedidorSenha`). Só os 8 caracteres continuam obrigatórios
- Botão **Continuar com Google** no login e no cadastro, e a tela nova **Complete seu cadastro** (`TelaCompletarCadastro`), que pede a data de nascimento na primeira vez. O servidor ainda não tem rota para o Google, então com ele aparece **O login com o Google ainda não funciona pelo servidor.** Com o `RepositorioMemoria`, o botão usa uma conta de exemplo

### O que entrou na v1.0.0
- Primeira versão completa do sistema de login: login, cadastro, recuperação de senha e **Continuar com Google**, no design v6
- O código é o mesmo da v0.9.0. Só a versão do `pom.xml` mudou para `1.0.0`
- O diagrama de classes e o fluxograma da v0.9.0 valem também para a v1.0.0
- As telas foram testadas de novo com o `RepositorioMemoria`, e o teste passou inteiro
- Ainda falta testar com o banco de dados de verdade (veja a [situação do servidor](#situação-do-servidor)). Se aparecer erro nesse teste, a correção sai na v1.0.1

### O que entrou na v1.0.1
- Saiu o print da tela **Início**, que era da v0.8.0
- A pasta `mockups` foi dividida em duas: `mockups/design`, com as imagens dos designs v2 a v6 (como cada tela ia ficar), e `mockups/telas`, com os prints do app (como cada tela ficou)
- As imagens dos designs v2 a v6 saíram de `wireframes`, porque têm cor e ilustração. Em `wireframes` ficaram só os desenhos a lápis (designs v0 e v1)
- O código não mudou

### O que entrou na v1.0.2
- O app agora aponta para o servidor novo do projeto livre, na porta **8080** (`http://127.0.0.1:8080/api/auth`). Antes era a 8081, do servidor antigo
- O cadastro manda o nome completo no campo `displayName`, que é o nome que o servidor novo procura. Antes ia como `fullName`, e o servidor novo não achava o nome
- O cadastro também aceita a resposta **202** do servidor novo (pedido recebido, confirmação pelo e-mail) como conta criada
- O login ainda depende da rota `POST /api/auth/login`, que o servidor novo ainda não tem (veja a [situação do servidor](#situação-do-servidor))

### O que entrou na v1.1.0
- **Design v7:** a ilustração da tela de login virou a logo do Regor, com o rosto com óculos num círculo branco, o nome **Regor** e a frase **Seu espaço para conexões.**, no estilo do painel do projeto livre
- As cores, o cartão e o formulário continuam os do design v6. As outras telas não mudaram
- Imagem do design em [`documentos/interface-ux/mockups/design/login/design-v7.png`](documentos/interface-ux/mockups/design/login/README.md)
- Print do app em [`documentos/interface-ux/mockups/telas/login/v1.1.0.png`](documentos/interface-ux/mockups/telas/login/README.md)
- O código não mudou: só a imagem `ilustracao-login.png` foi trocada

## Evolução do design

O design tem numeração própria (v0, v1, v2...), separada da versão do sistema.

| Design | Como as telas são | Versão do sistema | Imagens do design | Telas no app |
| --- | --- | --- | --- | --- |
| v0 | Visual padrão do JavaFX (janela pequena) | v0.0.0 a v0.2.0 | [`*/design-v0.jpg`](documentos/interface-ux/wireframes/README.md) | [`*/v0.0.0*.png` a `*/v0.2.0*.png`](documentos/interface-ux/mockups/telas/README.md) |
| v1 | Rascunho a lápis (notebook) | v0.3.0 | [`*/design-v1.jpg`](documentos/interface-ux/wireframes/README.md) | — |
| v2 | Preto, branco e cinza, como ficou no app | v0.3.0 | [`*/design-v2.jpg`](documentos/interface-ux/mockups/design/README.md#design-v2) | [`*/v0.3.0*.png`](documentos/interface-ux/mockups/telas/README.md) |
| v3 | Cores do Regor e imagem na metade direita | v0.4.0 | [`*/design-v3.jpg`](documentos/interface-ux/mockups/design/README.md#design-v3) | [`*/v0.4.0*.png`](documentos/interface-ux/mockups/telas/README.md) |
| v4 | Verde-petróleo e coral, ilustrações, olho na senha | v0.5.0 | [`*/design-v4.png`](documentos/interface-ux/mockups/design/README.md#design-v4) | [`*/v0.5.0*.png`](documentos/interface-ux/mockups/telas/README.md) |
| v5 | Azul, campos só com uma linha, botões arredondados e passos da recuperação no painel | v0.6.0 | [`*/design-v5.png`](documentos/interface-ux/mockups/design/README.md#design-v5) | [`*/v0.6.0*.png`](documentos/interface-ux/mockups/telas/README.md) |
| v6 | Design final: rosa e coral, cartão com a ilustração à direita, entrar com o Google | v0.9.0 | [`*/design-v6.png`](documentos/interface-ux/mockups/design/README.md#design-v6) | [`*/v0.9.0*.png`](documentos/interface-ux/mockups/telas/README.md#novidades-da-v090-design-v6-e-continuar-com-google) |
| v7 | O design v6 com a logo do Regor no lugar da ilustração do login | v1.1.0 | [`login/design-v7.png`](documentos/interface-ux/mockups/design/README.md#design-v7) | [`login/v1.1.0.png`](documentos/interface-ux/mockups/telas/README.md#novidades-da-v110-design-v7) |

O design v4 entrou no app na v0.5.0, o design v5 (azul), na v0.6.0, e o design v6, que é o design final, na v0.9.0. O design v7, na v1.1.0, mantém o design v6 e troca só a ilustração do login pela logo do Regor.

No app, algumas partes ficaram diferentes das imagens do design: o login pede o **nome de usuário** (o servidor só aceita o nome de usuário) e o cadastro também tem o campo **Nome de usuário**; a tela do código mostra o código, porque o app ainda não manda e-mail, e não tem o tempo para reenviar; e a **Senha alterada!** não tem a caixa com os avisos, porque o app ainda não faz o que ela diz.

Veja mais em [`documentos/interface-ux/`](documentos/interface-ux/README.md).

## Objetivo

Este repositório reúne o módulo responsável pela entrada no sistema. Nesta etapa, o foco é manter uma estrutura organizada, documentada e simples de demonstrar em sala.

## Funcionamento atual

Ao iniciar a aplicação, o usuário encontra a tela de login. Desde a v0.7.0, o login e o cadastro são feitos pelo servidor do Regor, do projeto livre. Desde a v1.0.2, o endereço é `http://127.0.0.1:8080/api/auth`.

- Campos vazios exibem uma mensagem de validação.
- O login pede o **nome de usuário** e a senha, que vão para a rota `POST /api/auth/login`. Se o servidor aceitar, aparece **Login realizado com sucesso!** em verde. O token que o servidor devolve fica só na memória do `RepositorioServidor`: o app não guarda nada no computador.
- Nome de usuário ou senha errados exibem **Usuário ou senha incorretos.** O olho no campo de senha mostra o que foi digitado.
- O link **Cadastre-se** abre a tela de cadastro, que pede nome completo, nome de usuário, e-mail, data de nascimento (só os números: as barras aparecem sozinhas), senha e confirmar senha. Campos vazios, nome de usuário ou e-mail em formato errado, data inválida ou no futuro, menos de 15 anos, senha com menos de 8 caracteres e senhas diferentes exibem mensagem antes de ir ao servidor. Depois, os dados vão para a rota `POST /api/auth/register`, e o servidor responde se o nome de usuário ou o e-mail já existem. Uma conta nova exibe **Conta criada! Volte para o login.**
- Quando o erro é da senha (senha errada no login, senha curta ou senhas diferentes), o campo da senha e o nome dele ficam vermelhos e o campo treme.
- Se o servidor estiver desligado, aparece **Não foi possível conectar ao servidor.** Se ele responder com erro (por exemplo, com o banco fora do ar), aparece **O servidor teve um erro. Tente de novo mais tarde.**
- O link **Esqueceu a senha?** abre a recuperação de senha. O servidor ainda não tem rota para ela, então aparece **A recuperação de senha ainda não funciona pelo servidor.** As telas do código e da nova senha continuam no código e funcionam com o `RepositorioMemoria`. Na **Criar nova senha**, as barrinhas mostram a força da senha enquanto a pessoa digita.
- A integração com a Agenda de Contatos e com o Projeto Livre é uma etapa futura.

O `RepositorioMemoria` continua no projeto: guarda as contas numa lista (`ArrayList`), com a senha sem criptografia, e já vem com `root` / `toor`. Ele serve para testar as telas sem servidor.

### Situação do servidor

**O banco de dados ainda não foi feito.** Por isso, o login e o cadastro pelo servidor (v0.7.0) ainda não foram testados com o banco de dados de verdade. Eles foram testados só com um servidor de teste, no computador. Quando o banco de dados ficar pronto, essas partes podem precisar de ajustes.

A v0.7.0 foi feita para as rotas do servidor antigo do projeto livre (`regor_backend`, em `http://127.0.0.1:8081/api/auth`). Depois dela, o projeto livre foi refeito, e o servidor novo ainda não está pronto para o login deste app:

- ainda não tem rota de login no servidor (o login é feito direto no Supabase, pelo e-mail);
- a tabela de perfis ainda não tem nome de usuário nem data de nascimento;
- o cadastro recebe só nome, e-mail e senha;
- ainda não tem as rotas da recuperação de senha;
- ainda não tem a rota do login com o Google para este app.

Na v1.0.2, o `RepositorioServidor` foi ajustado ao servidor novo: porta 8080, nome no campo `displayName` e a resposta 202 aceita no cadastro. O nome de usuário e a data de nascimento continuam indo junto, mas o servidor novo ainda não guarda esses dados.

Com o servidor novo ligado:

- o cadastro vai para o servidor, que pede a confirmação pelo e-mail;
- o login mostra **O servidor teve um erro. Tente de novo mais tarde.**, porque a rota de login ainda não existe lá.

Com o servidor desligado, os dois mostram **Não foi possível conectar ao servidor.**

## Estrutura

| Caminho | Finalidade |
| --- | --- |
| `pom.xml` | Configuração Maven e dependências do JavaFX. |
| [`src/`](src/README.md) | Código-fonte Java, o CSS das telas e as ilustrações do lado direito. |
| [`documentos/`](documentos/README.md) | Diagramas de classes, fluxogramas de navegação, desenhos do design e imagens das telas. |
| [`recursos/`](recursos/README.md) | Logos do Regor, ícone do app e ícones das telas. |
| [`apoio/`](apoio/README.md) | Referências, tutoriais e materiais auxiliares. |

## Código atual

A implementação Java está organizada em `src/main/java`.

Entre os arquivos atuais estão:

- `LoginApp.java`: inicia a aplicação e troca entre as telas
- `Launcher.java`: chama o `LoginApp`
- `controller/Tela.java`: classe abstrata, base de todas as telas
- `controller/TelaLogin.java`: tela de login e validação do acesso
- `controller/TelaCadastro.java`: tela de cadastro
- `controller/TelaEsqueciSenha.java`, `TelaCodigo.java`, `TelaNovaSenha.java` e `TelaSenhaAlterada.java`: telas da recuperação de senha
- `controller/TelaCompletarCadastro.java`: tela **Complete seu cadastro**, depois do **Continuar com Google**
- `controller/CampoSenha.java`: campo de senha com o olho para mostrar a senha
- `controller/MedidorSenha.java`: barrinhas da força da senha e as 4 dicas da nova senha
- `controller/CampoCodigo.java`: os 6 quadrados do código de recuperação
- `controller/CampoData.java`: campo da data de nascimento, que põe as barras sozinho
- `model/Usuario.java`: dados de uma conta (nome completo, nome de usuário, e-mail, data de nascimento e senha)
- `model/RepositorioUsuarios.java`: interface com o que um repositório de contas faz (cadastrar, autenticar, buscar pelo e-mail, devolver o token do login, entrar com o Google e completar o cadastro)
- `model/RepositorioServidor.java`: faz o login e o cadastro pelo servidor (implementa `RepositorioUsuarios`)
- `model/RepositorioMemoria.java`: guarda as contas numa lista na memória (implementa `RepositorioUsuarios`), para testar sem servidor
- `model/ResultadoCadastro.java`: enum com as respostas do cadastro
- `model/ErroServidorException.java`: exceção usada quando o servidor não responde ou responde com erro
- `model/RecuperacaoSenha.java`: código de recuperação e troca da senha
- `model/Validacao.java`: regras dos campos (e-mail, nome de usuário, senha, força da senha, data de nascimento e idade mínima)
- `module-info.java`: módulo `com.sistemalogin`

O arquivo `login.css` em `src/main/resources` define o visual das telas, e as ilustrações e o fundo rosa ficam em `src/main/resources/com/sistemalogin/imagens/`. As telas usam a fonte **Noto Sans** quando ela está instalada no computador. Se não estiver, o JavaFX usa a fonte padrão do sistema.

## Documentação da versão atual (v1.1.0)

As classes e as telas da v1.1.0 são as mesmas da v0.9.0, então o diagrama de classes e o fluxograma são os da v0.9.0. Na v1.0.2 mudaram o endereço do servidor (agora na porta 8080) e o campo do nome no cadastro. Na v1.1.0 mudou só a ilustração do login (design v7).

- [Diagrama de classes v0.9.0](documentos/uml/diagrama-classes/v0.9.0.md)
- [Fluxograma de navegação v0.9.0](documentos/interface-ux/prototipos/fluxo-navegacao/v0.9.0.md)
- [Imagens das telas, por tela](documentos/interface-ux/mockups/telas/README.md)
- [Imagens do design, por tela](documentos/interface-ux/mockups/design/README.md)
- [Desenhos a lápis, por tela](documentos/interface-ux/wireframes/README.md)

## Como executar

Requisito: **JDK 21** e Maven (o IntelliJ já traz o Maven).

```bash
mvn clean javafx:run
```

No IntelliJ: aba **Maven** → **Plugins** → **javafx** → **javafx:run**.

Para o login e o cadastro funcionarem, o servidor precisa estar ligado em `http://127.0.0.1:8080`. Veja a [situação do servidor](#situação-do-servidor).

## Fluxo de contribuição

A branch `main` representa a versão principal. Alterações devem ser feitas em branches com nomes descritivos e integradas por **Pull Request**.

Exemplos:

```text
feature/login
docs/readme
fix/validacao-login
```

Antes do merge, o Pull Request deve descrever o que foi alterado e, quando houver outro integrante disponível, solicitar revisão.

## Equipe

- Sócrates
- Wilson
- Mateus
- Philips

## Disciplina

**Programação Orientada a Objetos — POO**  
**Instituto Federal de Educação, Ciência e Tecnologia do Ceará — IFCE**  
**Semestre: 2026.2**

## Licença

Consulte [LICENSE](LICENSE).
