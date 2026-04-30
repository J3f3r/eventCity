# EventCity System: TDD and CRUD Operations / Sistema EventCity: TDD e Operações CRUD


### Project Overview
This project is a back-end system developed with Spring Boot, focusing on the management of cities and events. The core goal was to implement robust business logic using **Test-Driven Development (TDD)** and clean architecture principles.

### What is TDD?
Test-Driven Development is a software development process where you write tests before the actual functional code.
*   🔴 **Red**: Write a failing test.
*   🟢 **Green**: Write the minimum code to make it pass.
*   🔵 **Refactor**: Clean and optimize the code.



### Implemented Features
#### 🏙️ City Entity (Standard CRUD)
*   **Find All**: Retrieve all cities sorted by name.
*   **Insert**: Add new cities to the database.
*   **Delete**: Remove cities (including handling of referential integrity).

#### 📅 Event Entity (TDD Focus)
*   **Update**: Implemented using the TDD cycle. This endpoint updates event data and validates city associations.

---


### Visão Geral do Projeto
Este projeto é um sistema back-end desenvolvido com Spring Boot, focado na gestão de cidades e eventos. O objetivo principal foi implementar uma lógica de negócio robusta utilizando **Desenvolvimento Orientado a Testes (TDD)** e princípios de arquitetura limpa.

### O que é TDD?
O TDD é um processo onde escrevemos os testes antes do código funcional.
*   🔴 **Red**: Escrever um teste que falha.
*   🟢 **Green**: Escrever o código mínimo para o teste passar.
*   🔵 **Refactor**: Limpar e otimizar o código.

### Funcionalidades Implementadas
#### 🏙️ Entidade City (Cidades)
*   **Find All (Listagem)**: Recupera todas as cidades ordenadas por nome.
*   **Insert (Inserção)**: Adiciona novas cidades ao banco de dados.
*   **Delete (Exclusão)**: Remove cidades (incluindo o tratamento de integridade referencial).

#### 📅 Entidade Event (Eventos)
*   **Update (Atualização)**: Implementado seguindo rigorosamente o ciclo do TDD. Este endpoint atualiza os dados do evento e valida a associação com as cidades.

---

## Technical Stack / Stack Técnica
*   **Java 11/17** & **Spring Boot 2.x**
*   **Spring Data JPA** & **H2 Database**
*   **JUnit 5** & **Mockito** (Testing Frameworks)
*   **Maven** (Dependency Management)