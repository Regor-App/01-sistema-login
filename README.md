# 🔐 Regor App — Sistema de Login

Sistema de autenticação do projeto **Regor App**, desenvolvido para a disciplina de **Programação Orientada a Objetos (POO)**.

O módulo utiliza **Java 21, JavaFX, FXML e Maven**. A versão atual possui telas de login e cadastro e uma autenticação didática com credenciais fixas.

**Status:** v.0.0.0 - Em desenvolvimento

### O que já está funcionando (v0.0.0)
- Estrutura inicial do projeto em Java 21 com JavaFX e Maven
- Tela de Login("TelaLogin")
- Tela de Cadastro("TelaCadastro")
- Navegação entre as telas login e cadastro via "LoginApp"

## Objetivo

Este repositório reúne o módulo responsável pela entrada no sistema. Nesta etapa, o foco é manter uma estrutura organizada, documentada e simples de demonstrar em sala.

## Funcionamento atual

Ao iniciar a aplicação, o usuário encontra a tela de login.

- Campos vazios exibem uma mensagem de validação.
- Credenciais inválidas exibem **Usuário ou senha incorretos**.
- As credenciais válidas da versão didática são:
  - **Usuário:** `root`
  - **Senha:** `toor`
- O botão de cadastro abre a tela de cadastro.
- A integração com a Agenda de Contatos e com o Projeto Livre é uma etapa futura.

A autenticação atual é propositalmente simples e utiliza uma condição `if`, conforme o escopo desta versão acadêmica.

## Estrutura

| Caminho | Finalidade |
| --- | --- |
| `pom.xml` | Configuração Maven e dependências do JavaFX. |
| [`src/`](src/README.md) | Código-fonte Java e recursos FXML/CSS. |
| [`documentos/`](documentos/README.md) | Materiais de documentação e estudos de interface. |
| [`recursos/`](recursos/README.md) | Área de apoio para imagens e ícones do projeto. |
| [`apoio/`](apoio/README.md) | Referências, tutoriais e materiais auxiliares. |

## Código atual

A implementação Java está organizada em `src/main/java`, enquanto FXML e CSS ficam em `src/main/resources`.

Entre os arquivos atuais estão:

- `Main.java`
- `LoginController.java`
- `CadastroController.java`
- `login.fxml`
- `cadastro.fxml`
- arquivos CSS das telas

## Como executar

Requisito: **JDK 21** e Maven.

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
