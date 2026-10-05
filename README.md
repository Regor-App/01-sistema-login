# 🔐 Regor App — Sistema de Login

Sistema de autenticação do projeto **Regor App**, desenvolvido como parte do Projeto Final da disciplina de **Programação Orientada a Objetos (POO)**.

O projeto utiliza **Java** e **Java Swing** para construir uma interface gráfica que permita ao usuário fazer login e acessar os módulos desenvolvidos pela equipe.

**Status:** em desenvolvimento.

---

## 🎯 Objetivo

Desenvolver um sistema simples de autenticação que permita:

- receber e validar o usuário e a senha;
- informar quando os campos estiverem vazios ou as credenciais estiverem incorretas;
- apresentar a tela de seleção após um login válido;
- disponibilizar o acesso à **Agenda de Contatos** e ao **Regor App**;
- encerrar a sessão e retornar à tela de login.

---

## ⚙️ Funcionamento

Ao iniciar a aplicação, o usuário encontra a **Tela de Login**. Depois de preencher os campos e clicar em **Entrar**, o sistema verifica as credenciais.

- **Credenciais corretas:** abre a Tela de Seleção.
- **Credenciais incorretas:** exibe uma mensagem e permite uma nova tentativa.
- **Campos vazios:** solicita o preenchimento dos dados.

Na Tela de Seleção, o usuário escolhe um dos módulos disponíveis ou clica em **Sair do sistema**, que encerra a sessão e retorna ao login.

### Credenciais da versão inicial

| Campo | Valor |
| --- | --- |
| Usuário | `root` |
| Senha | `toor` |

As credenciais são fixas e utilizadas para fins didáticos. A validação da primeira versão utiliza uma estrutura condicional `if`.

---

## 🖥️ Telas e módulos

### Tela de Login

Responsável por receber as credenciais e permitir a entrada no sistema. Contém campos de usuário e senha, opção para mostrar a senha, botão **Entrar** e mensagens de validação.

### Tela de Seleção

Apresenta três opções organizadas lado a lado:

| Opção | Função |
| --- | --- |
| **Agenda de Contatos** | Acessar o módulo de consulta e organização de contatos. |
| **Regor App** | Acessar o aplicativo de relacionamento, desenvolvido como Projeto Livre da equipe. |
| **Sair do sistema** | Encerrar a sessão e retornar à Tela de Login. |

**A Agenda de Contatos e o Regor App serão integrados posteriormente.** Até essa integração, seus botões informam que os módulos ainda não estão disponíveis nesta central.

---

## 🎨 Interface

A interface segue um **tema escuro**, com fundo em cinza-chumbo, textos claros e detalhes em coral.

- Nomes dos botões sempre visíveis.
- Dicas explicativas (*tooltips*) ao passar o mouse sobre cada opção.
- Logo da equipe aplicada à identidade visual.
- Logo em coral no botão **Regor App**.
- Indicação visual de foco para navegação pelo teclado.

Os estudos de layout, wireframes, mockups e protótipos serão organizados em [`documentos/interface-ux/`](documentos/interface-ux/README.md).

---

## 🛠️ Tecnologias

- **Java:** linguagem de programação.
- **Java Swing:** construção das interfaces gráficas.
- **Apache NetBeans:** ambiente de desenvolvimento.
- **Git:** controle de versões.
- **GitHub:** hospedagem do repositório e colaboração entre os integrantes.

---

## 📂 Estrutura do projeto

As pastas versionadas utilizam os nomes abaixo. Cada pasta e subpasta possui um README explicando sua finalidade e os materiais que deve receber.

| Pasta | Conteúdo |
| --- | --- |
| [`src/`](src/README.md) | Código-fonte Java previsto para a aplicação. |
| [`recursos/`](recursos/README.md) | Ícones, logos e imagens usados no sistema. |
| [`documentos/`](documentos/README.md) | UML, diagramas, estudos de interface e apresentações. |
| [`apoio/`](apoio/README.md) | Documentos de apoio, tutoriais, vídeos e referências. |

Os estudos de interface ficam em [`documentos/interface-ux/`](documentos/interface-ux/README.md), com subpastas para wireframes, mockups e protótipos.

**Situação dos arquivos:** a estrutura está preparada com marcadores `.gitkeep`, mas ainda não há classes Java ou recursos de interface versionados nesta branch. O funcionamento e as telas descritos acima representam a proposta da aplicação, que será implementada nesta estrutura.

---

## 🌿 Desenvolvimento colaborativo

O desenvolvimento será organizado em branches específicas:

- `main`: versão principal do projeto.
- `feature/tela-login`: desenvolvimento da tela e da validação de login.
- `feature/tela-selecao`: desenvolvimento da seleção de módulos e da saída do sistema.

As alterações deverão ser revisadas e integradas à `main` por meio de **Pull Requests**.

---

## 👥 Equipe

Projeto desenvolvido pela equipe **Regor App**.

### Integrantes

- Sócrates
- Wilson
- Mateus
- Philips

---

## 📚 Disciplina

**Programação Orientada a Objetos — POO**  
**Instituto Federal de Educação, Ciência e Tecnologia do Ceará — IFCE**  
**Semestre: 2026.2**
