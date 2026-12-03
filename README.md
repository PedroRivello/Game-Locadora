# 🎮 GameVault — Sistema de Gerenciamento de Acervo Gamer

O **GameVault** é um sistema desenvolvido em Java com integração ao banco de dados MySQL, com o objetivo de gerenciar um acervo de videogames, permitindo o cadastro, a consulta, a listagem e o controle de empréstimos de jogos físicos e digitais.

O projeto foi desenvolvido com foco na aplicação dos conceitos de Programação Orientada a Objetos (POO), principalmente herança, encapsulamento e polimorfismo.

## 🚀 Funcionalidades

- Cadastro de usuários.
- Listagem de usuários cadastrados.
- Cadastro de jogos físicos.
- Cadastro de jogos digitais.
- Listagem de todos os jogos.
- Listagem de jogos disponíveis.
- Busca de jogos pelo título.
- Empréstimo de jogos para usuários.
- Devolução de jogos.
- Consulta de jogos emprestados por usuário.
- Devolução de todos os jogos de um usuário.
- Contagem de jogos por categoria e plataforma.
- Cálculo do prazo médio de empréstimo.

## 🧬 Conceitos de Programação Orientada a Objetos

O sistema utiliza uma estrutura de herança para representar os diferentes tipos de jogos.

**Classe abstrata:**
- `ItemJogo`: representa os atributos e comportamentos comuns aos jogos.

**Classes filhas:**
- `JogoFisico`: herda de `ItemJogo` e possui o atributo `estadoConservacao`.
- `JogoDigital`: herda de `ItemJogo` e possui o atributo `tamanhoGB`.

**Demais classes:**
- `Usuario`: representa os usuários do sistema.
- `GameVault`: responsável pelo gerenciamento do acervo de jogos.

## 🛠️ Tecnologias utilizadas

- Java 17
- MySQL
- JDBC
- Maven
- MySQL Workbench
- Git e GitHub

## 🗄️ Banco de Dados

O projeto utiliza o MySQL para armazenar as informações dos usuários e dos jogos.

**Banco de dados:** `gamevault_db`

**Tabelas:**
- `usuario`: armazena os usuários cadastrados.
- `gamevault`: representa o acervo de jogos.
- `item_jogo`: armazena os jogos físicos e digitais, incluindo seus dados específicos e informações de empréstimo.

O script de criação do banco está disponível na pasta `sql`, no arquivo `gamevault.sql`.

## ⚙️ Como executar o projeto

**1. Pré-requisitos**

- JDK 17 ou superior.
- MySQL 8 ou superior.
- Maven.
- IDE de sua preferência (IntelliJ IDEA, Eclipse ou VS Code).

**2. Configurar o banco de dados**

Abra o MySQL Workbench e execute o script:

`sql/gamevault.sql`

**3. Configurar a conexão**

Acesse o arquivo:

`src/main/resources/db.properties`

Configure suas credenciais do MySQL:

```properties
db.url=jdbc:mysql://localhost:3306/gamevault_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
db.user=root
db.password=SUA_SENHA
```

## 🎯 Objetivo do Projeto

Aplicar na prática os conceitos de desenvolvimento Java, manipulação de banco de dados relacional e Programação Orientada a Objetos, desenvolvendo um sistema funcional para gerenciamento de um acervo de videogames.

---

**GameVault** 🎮  
Projeto acadêmico desenvolvido para praticar Java, POO e integração com MySQL.
