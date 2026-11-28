# Vídeos

Vídeos para estudar o que o código do sistema de login usa. Cada vídeo aponta para a parte do projeto onde aquele assunto aparece. Todos são gratuitos, no YouTube.

## Programação orientada a objetos

| Vídeo | Canal | Onde aparece no projeto |
| --- | --- | --- |
| [Curso POO Java #02b - Criando Classes e Objetos em Java](https://www.youtube.com/watch?v=wNaoX6VOj54) | Curso em Vídeo | `Usuario`, `RepositorioUsuarios` e `RecuperacaoSenha` são classes; cada conta é um objeto `Usuario` |
| [Curso POO Java #04b - Métodos Getter, Setter e Construtor](https://www.youtube.com/watch?v=6i-_R5cAcEc) | Curso em Vídeo | construtor e `getNome()`, `getEmail()`, `getSenha()`, `setSenha()` em `Usuario` |
| [Curso POO Java #06b - Encapsulamento](https://www.youtube.com/watch?v=x4JfzV0Wb5w) | Curso em Vídeo | atributos `private` em `Usuario` e `RepositorioUsuarios` |
| [Curso POO Java #10b - Herança (Parte 1)](https://www.youtube.com/watch?v=19IGAeoFKlU) | Curso em Vídeo | `TelaLogin`, `TelaCadastro` e as outras telas herdam (`extends`) de `Tela` |
| [Curso POO Teoria #11a - Herança (Parte 2)](https://www.youtube.com/watch?v=He887D2WGVw) | Curso em Vídeo | explica classe abstrata, superclasse e subclasse: `Tela` é a superclasse abstrata |
| [84 - Orientação Objetos - Classes abstratas pt 01](https://www.youtube.com/watch?v=ws1NVBGeegs) | DevDojo | `public abstract class Tela` em `controller/Tela.java` |

Curso completo: [Curso de POO Java](https://www.youtube.com/playlist?list=PLHz_AreHm4dkqe2aR0tQK74m8SFe-aGsY) (Curso em Vídeo).

## Recursos do Java

| Vídeo | Canal | Onde aparece no projeto |
| --- | --- | --- |
| [Como usar ArrayList no Java - Curso Java POO Aula #10](https://www.youtube.com/watch?v=FeLl_JsjRSo) | Academia dos Devs | a lista de contas em `RepositorioUsuarios` (`new ArrayList<>()`) |
| [Expressões Lambda em Java - Tutorial Simples Completo](https://www.youtube.com/watch?v=ErMqk3Cqtr0) | Manual da Programação | o `e -> ...` dentro de `setOnAction` nos botões das telas |

## JavaFX

Os vídeos do Bora Codar e do Descompila montam as telas com FXML e Scene Builder. No nosso projeto as telas são montadas direto no código Java, mas os componentes (`Button`, `TextField`, `PasswordField`, `VBox`, `HBox`, `StackPane`) e os eventos funcionam do mesmo jeito.

| Vídeo | Canal | Onde aparece no projeto |
| --- | --- | --- |
| [Curso de JavaFX #01 - O que é o JavaFX e por que usá-lo?](https://www.youtube.com/watch?v=-CzHs0AW68Y) | Bora Codar | `LoginApp` herda de `Application`, a classe base de um app JavaFX |
| [Curso de JavaFX #05 - Como adicionar um botão na sua interface gráfica (Button)](https://www.youtube.com/watch?v=ifx-SgTZ3Sk) | Bora Codar | botões "Entrar", "Cadastrar", "Enviar código"... |
| [Curso de JavaFX #06 - Como adicionar uma interação no botão (Evento no JavaFX)](https://www.youtube.com/watch?v=VZ3-QD80cK8) | Bora Codar | `setOnAction` nos botões e links das telas |
| [Curso de JavaFX #08 - Como adicionar um campo de texto (TextField)](https://www.youtube.com/watch?v=pL6XQL5Zn7Y) | Bora Codar | campos de nome, e-mail e código |
| [Curso de JavaFX #10 - Campo de Senha no JavaFX (PasswordField)](https://www.youtube.com/watch?v=gVLVX8_V5S0) | Bora Codar | campos Senha e Confirmar senha |
| [JavaFX para iniciantes - #11 - HBox e VBox](https://www.youtube.com/watch?v=1RV6__8ksJY) | Descompila | a coluna do formulário (`VBox`) e as duas metades da página (`HBox`) |
| [JavaFX para iniciantes - #12 - StackPane](https://www.youtube.com/watch?v=cnDrt_PAyEg) | Descompila | cada metade da página é um `StackPane` |
| [Como Trocar de Janela no JavaFX (Guia Completo para Iniciantes)](https://www.youtube.com/watch?v=Vs7Enzt6TDw) | Bora Codar | troca de telas; no projeto, o `trocarTela(...)` troca a `Scene` na mesma janela |
| [JavaFX CSS styling (em inglês)](https://www.youtube.com/watch?v=o-lAsVuskKI) | Bro Code | `login.css` e `getStyleClass().add(...)`: cores, botões e a imagem do lado direito |

Curso completo: [Curso de JavaFX](https://www.youtube.com/playlist?list=PLPAvKzk_ynNjaKOyzdB3ysTURUvZnu0X8) (Bora Codar).

## Ferramentas

| Vídeo | Canal | Onde aparece no projeto |
| --- | --- | --- |
| [Maven: o básico para trabalhar com projetos Java](https://www.youtube.com/watch?v=J9y5Spv8WsE) | Prof. Thomás da Costa | `pom.xml` e o comando `mvn clean javafx:run` |
| [O que é Git? O que é versionamento? - Curso de Git e GitHub](https://www.youtube.com/watch?v=xEKo29OWILE) | Curso em Vídeo | versões `v0.1.0`, `v0.2.0`... e os commits do repositório |

- [`.gitkeep`](.gitkeep): marcador que mantém a pasta no Git.

## Como utilizar

Para cada vídeo novo, coloque o título com o link, o canal e onde o assunto aparece no projeto. Quando houver uma gravação do próprio sistema, identifique a versão demonstrada.

[Voltar à pasta anterior](../README.md) · [README do projeto](../../README.md)
