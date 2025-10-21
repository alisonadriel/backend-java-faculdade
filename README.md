# API de Tarefas - Spring Boot

Esta é uma API RESTful para gerenciamento de tarefas desenvolvida em Java com Spring Boot.

## Pré-requisitos

- Java 17 ou superior
- Maven 3.6+
- MySQL 8.0+
- Postman (para testes)

## Configuração do Banco de Dados

1. Instale e configure o MySQL
2. Crie um banco de dados chamado `api_tarefas`:
   ```sql
   CREATE DATABASE api_tarefas;
   ```
3. Configure as credenciais no arquivo `application.properties` se necessário

## Como Executar

1. Clone ou baixe o projeto
2. Execute o comando para baixar as dependências:
   ```bash
   mvn clean install
   ```
3. Execute a aplicação:
   ```bash
   mvn spring-boot:run
   ```
4. A API estará disponível em: `http://localhost:8080`

## Endpoints da API

### Base URL: `http://localhost:8080/api/tarefas`

| Método | Endpoint                                 | Descrição                      |
| ------ | ---------------------------------------- | ------------------------------ |
| POST   | `/api/tarefas`                           | Criar nova tarefa              |
| GET    | `/api/tarefas`                           | Listar todas as tarefas        |
| GET    | `/api/tarefas/{id}`                      | Buscar tarefa por ID           |
| PUT    | `/api/tarefas/{id}`                      | Atualizar tarefa               |
| DELETE | `/api/tarefas/{id}`                      | Deletar tarefa                 |
| GET    | `/api/tarefas/responsavel/{responsavel}` | Buscar tarefas por responsável |

## Estrutura da Tarefa

```json
{
  "nome": "Nome da tarefa",
  "dataEntrega": "2024-01-15",
  "responsavel": "Nome do responsável"
}
```

## Exemplos de Uso

### Criar Tarefa (POST)

```json
{
  "nome": "Implementar API REST",
  "dataEntrega": "2024-01-20",
  "responsavel": "Alison Adriel"
}
```

### Atualizar Tarefa (PUT)

```json
{
  "nome": "Implementar API REST - Atualizado",
  "dataEntrega": "2024-01-25",
  "responsavel": "Alison Adriel"
}
```

## Testes no Postman

Importe a coleção do Postman que será criada ou teste manualmente os endpoints acima.

## Tecnologias Utilizadas

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL 8.0
- Maven
- Spring Web
- Spring Validation
