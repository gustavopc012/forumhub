# ForumHub

## 📖 Sobre o projeto

O **ForumHub** é uma API REST desenvolvida com **Spring Boot** que permite o gerenciamento de tópicos de um fórum.
O projeto foi desenvolvido como parte do desafio do programa **Oracle Next Education (ONE)** em parceria com a **Alura**.

A aplicação permite criar, listar, atualizar e remover tópicos utilizando requisições HTTP.

---

## 🚀 Tecnologias utilizadas

* Java 17+
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* IntelliJ IDEA

---

## 📂 Estrutura do projeto

```
src
 └ main
     ├ java
     │   └ br/com/alura/forumhub
     │        ├ controller
     │        ├ model
     │        ├ repository
     │        └ ForumhubApplication.java
     │
     └ resources
         └ application.properties
```

---

## ⚙️ Configuração do banco de dados

Antes de executar o projeto, é necessário criar um banco de dados no MySQL.

Exemplo:

```sql
CREATE DATABASE forumhub;
```

Depois configure o arquivo **application.properties**:

```
spring.datasource.url=jdbc:mysql://localhost:3306/forumhub
spring.datasource.username=root
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```

---

## ▶️ Como executar o projeto

1. Clone o repositório

```
git clone https://github.com/seu-usuario/forumhub.git
```

2. Abra o projeto no IntelliJ

3. Execute a classe:

```
ForumhubApplication.java
```

O servidor iniciará em:

```
http://localhost:8080
```

---

## 📌 Funcionalidades

* Criar tópico
* Listar tópicos
* Atualizar tópico
* Deletar tópico

---

## 📄 Licença

Este projeto foi desenvolvido para fins educacionais durante o programa **Oracle Next Education (ONE)**.
