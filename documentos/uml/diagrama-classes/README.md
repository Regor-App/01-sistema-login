# Diagramas de classes

Um diagrama de classes para cada versão do sistema, em Mermaid (aparece desenhado no GitHub). Cada arquivo tem o nome da versão do sistema.

| Arquivo | O que mostra |
| --- | --- |
| [`v0.0.0.md`](v0.0.0.md) | Diagrama de classes da versão original v0.0.0 (pacote `com.example.demo`). |
| [`v0.1.0.md`](v0.1.0.md) | Diagrama de classes da versão v0.1.0 (`LoginApp`, `Launcher`, `TelaLogin`, `TelaCadastro`). |
| [`v0.2.0.md`](v0.2.0.md) | Diagrama de classes da versão v0.2.0, com `Usuario` e `RepositorioUsuarios`. |
| [`v0.3.0.md`](v0.3.0.md) | Diagrama de classes da versão v0.3.0, com a classe `Tela` e a recuperação de senha. Vale também para a v0.4.0, que não criou nem mudou classes (só o visual). |
| [`v0.5.0.md`](v0.5.0.md) | Diagrama de classes da versão v0.5.0: `Usuario` com nome de usuário e data de nascimento, e as classes novas `CampoSenha` e `CampoCodigo` do design v4. |
| [`v0.5.1.md`](v0.5.1.md) | Diagrama de classes da versão v0.5.1, com a classe `Validacao`. |
| [`v0.5.2.md`](v0.5.2.md) | Diagrama de classes da versão v0.5.2: `RepositorioUsuarios` vira interface e a lista na memória vai para `RepositorioMemoria`. |
| [`v0.6.0.md`](v0.6.0.md) | Diagrama de classes da versão v0.6.0, com o design v5 (painel com os passos e link no canto). |
| [`v0.7.0.md`](v0.7.0.md) | Diagrama de classes da versão v0.7.0, com o `RepositorioServidor`, o enum `ResultadoCadastro` e a `ErroServidorException`. |
| [`v0.7.1.md`](v0.7.1.md) | Diagrama de classes da versão v0.7.1, com o `CampoData` e o `marcarErro(...)`. |
| [`v0.8.0.md`](v0.8.0.md) | Diagrama de classes da versão v0.8.0, com a `Sessao`, a `TelaInicio` e o `getToken()` na interface. |
| [`v0.9.0.md`](v0.9.0.md) | Diagrama de classes da versão v0.9.0: sem a `Sessao` e a `TelaInicio`, com a `TelaCompletarCadastro`, o `MedidorSenha` e o Google na interface. Vale também para a v1.0.0 e a v1.0.1, que não mudaram o código. |

Para uma versão nova, crie `v0.X.0.md` nesta pasta.

[Voltar à pasta anterior](../README.md) · [README do projeto](../../../README.md)
