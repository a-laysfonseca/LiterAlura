# LiterAlura - Catálogo de Livros Pessoal

> Status: Concluído ✔️
> Data: 17/08/2025

## 📝 Descrição
LiterAlura é uma aplicação de console (via terminal) para criar um catálogo de livros pessoal. O projeto foi desenvolvido como parte do Challenge de Back-End do programa Oracle Next Education (ONE) em parceria com a Alura. A aplicação consome a API gratuita Gutendex para buscar informações de livros e as armazena em um banco de dados PostgreSQL para consulta posterior, praticando conceitos de consumo de API e persistência de dados.

## ⚙️ Funcionalidades
A aplicação oferece um menu interativo com 5 opções:

1.  **Buscar livro pelo título:** Realiza uma busca na API Gutendex e salva o primeiro resultado encontrado no banco de dados local.
2.  **Listar livros registrados:** Exibe todos os livros que já foram salvos no banco de dados.
3.  **Listar autores registrados:** Exibe todos os autores dos livros que foram salvos.
4.  **Listar autores vivos em um determinado ano:** Pede um ano ao usuário e exibe os autores que estavam vivos naquele ano.
5.  **Listar livros em um determinado idioma:** Pede um código de idioma (ex: 'pt', 'en') e lista os livros salvos naquele idioma.

## 🛠️ Tecnologias Utilizadas
- **Java 17**
- **Spring Boot 3** (com `CommandLineRunner` para a interface de console)
- **Spring Data JPA** (Persistência de dados)
- **Maven** (Gerenciador de dependências)
- **PostgreSQL** (Banco de Dados Relacional)
- **Gutendex API** (Fonte de dados externa para os livros)

## 🚀 Como Executar o Projeto

**Pré-requisitos:**
* Java JDK 17 ou superior
* Maven 4 ou superior
* PostgreSQL 13 ou superior

**1. Clone o Repositório:**
```bash
git clone [https://github.com/a-laysfonseca/LiterAlura.git](https://github.com/a-laysfonseca/LiterAlura.git) 
```
*(Confirme se esta é a URL correta do seu repositório LiterAlura)*

**2. Configure o Banco de Dados:**
* Crie um banco de dados no PostgreSQL com o nome `literalura_db`.
* O Spring Data JPA (com a configuração `ddl-auto=update`) cuidará da criação das tabelas automaticamente.

**3. Configure as Variáveis de Ambiente:**
* Crie uma variável de ambiente chamada `DB_PASSWORD` com a senha do seu usuário do PostgreSQL.

**4. Execute a Aplicação:**
* Abra o projeto na sua IDE de preferência (ex: IntelliJ).
* Deixe o Maven baixar todas as dependências do projeto.
* Execute a classe principal `LiteraluraApplication.java`.
* Interaja com a aplicação diretamente pelo console/terminal da sua IDE.

## ✒️ Autor
Lays Fonseca