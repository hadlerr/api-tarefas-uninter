# 📋 API de Gerenciamento de Tarefas

API RESTful desenvolvida para gerenciamento de tarefas (CRUD), com persistência em banco de dados relacional e tratamento de exceções. Projeto acadêmico com foco em boas práticas de arquitetura Back-end.

## 🚀 Tecnologias Utilizadas

* **Java 21 (LTS)**
* **Spring Boot 3** (Framework Web)
* **Spring Data JPA** (Persistência)
* **MySQL** (Banco de Dados)
* **Lombok** (Redução de código boilerplate)
* **Maven** (Gerenciador de dependências)

## ⚙️ Funcionalidades

- [x] **Criar Tarefa** (POST): Cadastro com nome, data e responsável.
- [x] **Listar Tarefas** (GET): Retorna todas as tarefas salvas.
- [x] **Buscar por ID** (GET): Retorna uma tarefa específica ou **Erro 404** caso não exista.
- [x] **Atualizar Tarefa** (PUT): Atualiza dados de uma tarefa existente.
- [x] **Deletar Tarefa** (DELETE): Remove registros do banco de dados.

## 🛠️ Como rodar o projeto

### Pré-requisitos
* Java 17 ou superior instalado.
* MySQL instalado e rodando na porta 3306.

### Configuração do Banco de Dados
1. Crie um banco de dados no MySQL:
```sql
CREATE DATABASE tarefas_db;
Configure suas credenciais no arquivo src/main/resources/application.properties.

Executando
Clone o repositório e execute o projeto via IDE (IntelliJ/Eclipse) ou terminal:

Bash

mvn spring-boot:run
A API estará disponível em: http://localhost:8080/tarefas
```
Desenvolvido por Hadler Souza 🎓
