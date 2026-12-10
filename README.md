# 🔐 Regor App — Sistema de Login

Sistema de autenticação do projeto **Regor App**, desenvolvido para a disciplina de **Programação Orientada a Objetos (POO)**.

O módulo utiliza **Java 21, JavaFX, MySQL e Maven**. As telas são montadas direto no código Java. A versão atual possui telas de login, cadastro, login com Google e recuperação de senha integradas ao banco de dados **MySQL** (`regor_login`) e empacotamento em `.jar` executável (`RegorLogin.jar`).

**Status:** v1.2.0 - Integrado com MySQL, Google, Esqueceu a Senha e JAR executável · **Design:** v7 (rosa e coral, com a logo do Regor no login)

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

### O que entrou na v1.2.0
- **Banco de dados MySQL (`RepositorioMySQL` e `ConexaoMySQL`):** conexão direta ao MySQL (`localhost:3306/regor_login`) via JDBC (`mysql-connector-j`), criando automaticamente o banco `regor_login` e as tabelas `usuarios` e `codigos_recuperacao` (script também disponível em [`database/schema.sql`](database/schema.sql))
- **Criptografia de senhas (`CriptografiaSenha`):** senhas salvas com hash `PBKDF2WithHmacSHA256` e sal aleatório
- **Login por nome de usuário ou e-mail:** a tela de login autentica tanto pelo `username` quanto pelo `email` cadastrados no MySQL
- **Conectar com o Google (`AutenticadorGoogle` e `DialogoContaGoogle`):** suporta OAuth 2.0 real com PKCE no navegador (`http://127.0.0.1:53682/auth/callback`) quando `google.client.id` / `GOOGLE_CLIENT_ID` está configurado, além de janela integrada de conta Google que salva/autentica direto no MySQL e redireciona para **Complete seu cadastro** na primeira vez
- **Esqueceu a senha no MySQL (`ServicoEmail` e `codigos_recuperacao`):** gera código de 6 dígitos com validade de 15 minutos salvo no MySQL, invalida códigos anteriores ao reenviar, envia por e-mail via SMTP quando configurado (ou exibe na tela) e atualiza o hash da nova senha no banco
- **Executável `.jar` (`RegorLogin.jar`):** empacotamento standalone multiplataforma (Windows e Linux) com `maven-shade-plugin`, pronto para abrir com `java -jar target/RegorLogin.jar`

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

Veja mais em [`documentos/interface-ux/`](documentos/interface-ux/README.md).

## Objetivo

Este repositório reúne o módulo responsável pela entrada no sistema. Nesta etapa, o foco é manter uma estrutura organizada, documentada e simples de demonstrar em sala.

## Funcionamento atual (MySQL)

Ao iniciar a aplicação, o `LoginApp` usa o `RepositorioMySQL`, que conecta ao MySQL (`127.0.0.1:3306`, banco `regor_login`) e cria automaticamente o banco e as tabelas caso ainda não existam.

- **Login:** aceita **nome de usuário ou e-mail** + senha, validando o hash `PBKDF2WithHmacSHA256` salvo na tabela `usuarios`.
- **Cadastro:** valida todos os campos (idade mínima de 15 anos, formato de usuário/e-mail e senha de no mínimo 8 caracteres), impede duplicidade de `username` e `email` e grava no MySQL.
- **Continuar com Google:**
  - Se `google.client.id` (ou variável `GOOGLE_CLIENT_ID`) estiver configurado, abre o navegador oficial do Google com OAuth 2.0 + PKCE e recebe o retorno local em `http://127.0.0.1:53682/auth/callback`.
  - Caso não haja chave configurada, abre a janela integrada **Entrar com o Google** para informar nome e e-mail Google sem depender de credenciais externas.
  - No primeiro acesso, abre **Complete seu cadastro** para salvar a data de nascimento no MySQL.
- **Esqueceu a senha?:**
  - Verifica se o e-mail existe no MySQL, grava um código de 6 dígitos na tabela `codigos_recuperacao` (expiração de 15 minutos) e invalida códigos anteriores.
  - Se o SMTP estiver configurado em `regor.properties`, envia o código para o e-mail do usuário; caso contrário, exibe o código na tela para verificação imediata.
  - Ao confirmar o código e definir a nova senha (com `MedidorSenha`), atualiza `senha_hash` no MySQL e marca o código como usado.

## Estrutura

| Caminho | Finalidade |
| --- | --- |
| `pom.xml` | Configuração Maven, JavaFX multiplataforma, MySQL Connector/J, Jakarta Mail e `maven-shade-plugin`. |
| [`database/schema.sql`](database/schema.sql) | Script SQL de criação do banco `regor_login` e tabelas `usuarios` e `codigos_recuperacao`. |
| [`regor.properties.example`](regor.properties.example) | Modelo de configuração externa para MySQL, Google OAuth2 e SMTP. |
| [`src/`](src/README.md) | Código-fonte Java, o CSS das telas e as ilustrações do lado direito. |
| [`documentos/`](documentos/README.md) | Diagramas de classes, fluxogramas de navegação, desenhos do design e imagens das telas. |
| [`recursos/`](recursos/README.md) | Logos do Regor, ícone do app e ícones das telas. |
| [`apoio/`](apoio/README.md) | Referências, tutoriais e materiais auxiliares. |

## Código atual

A implementação Java está organizada em `src/main/java`.

Entre os arquivos atuais estão:

- `LoginApp.java`: inicia a aplicação com `RepositorioMySQL` e troca entre as telas
- `Launcher.java`: ponto de entrada principal do `.jar` executável (chama `LoginApp.main`)
- `controller/Tela.java`: classe abstrata, base de todas as telas
- `controller/TelaLogin.java`: tela de login por nome de usuário ou e-mail
- `controller/TelaCadastro.java`: tela de cadastro
- `controller/TelaEsqueciSenha.java`, `TelaCodigo.java`, `TelaNovaSenha.java` e `TelaSenhaAlterada.java`: fluxo completo de recuperação de senha integrado ao MySQL
- `controller/TelaCompletarCadastro.java`: tela **Complete seu cadastro**, depois do **Continuar com Google**
- `controller/DialogoContaGoogle.java`: orquestra o login OAuth2 no navegador ou a janela integrada do Google
- `controller/CampoSenha.java`, `MedidorSenha.java`, `CampoCodigo.java`, `CampoData.java`: componentes visuais customizados
- `model/ConexaoMySQL.java`: conexão JDBC e criação automática do banco e tabelas no MySQL
- `model/RepositorioMySQL.java`: persistência de contas, login Google e códigos de recuperação no MySQL
- `model/CriptografiaSenha.java`: geração e verificação de hash `PBKDF2WithHmacSHA256`
- `model/AutenticadorGoogle.java`: fluxo OAuth 2.0 Desktop (PKCE) com servidor local de callback
- `model/ServicoEmail.java`: envio opcional do código de recuperação via SMTP (Jakarta Mail)
- `model/Usuario.java`, `RepositorioUsuarios.java`, `RepositorioMemoria.java`, `RepositorioServidor.java`, `ResultadoCadastro.java`, `ErroServidorException.java`, `RecuperacaoSenha.java`, `Validacao.java`
- `module-info.java`: módulo `com.sistemalogin`

## Como configurar e executar

### 1. Banco de dados MySQL (com modo local automático)
- Se o **MySQL Server** estiver ligado localmente na porta `3306`, o app conecta direto em `127.0.0.1:3306` e cria o banco `regor_login` e as tabelas automaticamente.
- Se o computador **não tiver MySQL instalado ou ele estiver desligado**, o `ConexaoMySQL` ativa sozinho o banco SQL embutido em modo de compatibilidade MySQL (`~/.regor/regor_login`), salvando todas as contas e códigos de recuperação no computador sem precisar instalar nada.
- Para personalizar usuário/senha/host do MySQL, copie `regor.properties.example` para `regor.properties` ao lado do `.jar`.

### 2. Gerar e rodar o executável `.jar`
Requisito: **JDK 21** e Maven.

```bash
mvn clean package
java -jar target/RegorLogin.jar
```

No Windows, basta dar dois cliques em `RegorLogin.jar` (com Java 21 instalado) ou rodar `java -jar RegorLogin.jar` no terminal.

### 3. Executar em modo desenvolvimento
```bash
mvn clean javafx:run
```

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
