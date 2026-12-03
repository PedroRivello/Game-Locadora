# GameVault — Sistema de gerenciamento de acervo de jogos

Projeto Java 17 + MySQL com interface CLI, inspirado em uma biblioteca gamer/locadora de videogames. Permite cadastrar usuários, cadastrar jogos físicos e digitais, listar, pesquisar, emprestar, devolver e consultar relatórios.

## Herança e diagrama
- `ItemJogo` é uma classe abstrata.
- `JogoFisico` e `JogoDigital` herdam de `ItemJogo` e implementam seus próprios atributos e prazo de empréstimo.
- `GameVault` administra o acervo; `Usuario` representa quem utiliza o sistema.
- Relacionamentos: um acervo contém vários jogos; um usuário pode estar associado a vários jogos emprestados; cada jogo pode estar emprestado para zero ou um usuário.

## Requisitos
JDK 17+, Maven 3.8+ e MySQL 8+.

## Como executar
1. No MySQL Workbench, execute `sql/gamevault.sql`.
2. Edite `src/main/resources/db.properties` e informe usuário/senha do MySQL.
3. Abra o terminal na pasta do projeto e rode `mvn clean compile exec:java`.

## Funcionalidades
Cadastro e listagem de usuários; cadastro de jogos físicos/digitais; listagem geral e de disponíveis; busca parcial por Titulo; empréstimo e devolução; consulta de jogos emprestados por usuário; devolução em lote; contagem por tipo e plataforma; cálculo do prazo médio de empréstimo geral e por tipo.

## Regras adotadas
Para demonstrar polimorfismo, jogo físico tem prazo de 7 dias e jogo digital 3 dias. São regras de exemplo, não regras fornecidas pelo enunciado. O banco armazena os dados específicos de cada subtipo em colunas próprias e usa `tipo` como discriminador.
