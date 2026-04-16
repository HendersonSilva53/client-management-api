<div align="center">

# 📋 Client Management API

**RESTful API for client management built with Spring Boot**

[![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org)
[![H2](https://img.shields.io/badge/H2_Database-0000BB?style=for-the-badge&logo=h2&logoColor=white)](https://www.h2database.com)

> 🇺🇸 [English](#-english) · 🇧🇷 [Português](#-português)

</div>

---

## 🇺🇸 English

### About

This project is part of the **Formação Desenvolvedor Moderno** course by [DevSuperior](https://devsuperior.com.br). It implements a complete RESTful CRUD for a `Client` resource, following REST principles, layered architecture, global exception handling, and Bean Validation.

---

### 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 17+ | Language |
| Spring Boot | Application framework |
| Spring Data JPA / Hibernate | ORM & persistence |
| H2 Database | In-memory test database |
| Bean Validation | Input validation |
| Maven | Dependency management |

---

### 📐 Domain Model

```
Client
├── id        : Long (PK)
├── name      : String
├── cpf       : String
├── income    : Double
├── birthDate : LocalDate
└── children  : Integer
```

---

### 📡 Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/clients/{id}` | Find client by ID |
| `GET` | `/clients?page=0&size=6&sort=name` | List clients (paginated) |
| `POST` | `/clients` | Create a new client |
| `PUT` | `/clients/{id}` | Update an existing client |
| `DELETE` | `/clients/{id}` | Delete a client |

---

### 📸 API in Action

#### 🔍 GET /clients/{id}
![Get client by ID](docs/images/get-client.png)

#### ➕ POST /clients
![Create new client](docs/images/post-client.png)

#### ⚠️ Validation Error (422)
![Validation error response](docs/images/erro-422.png)

---

### 📥 Request Body (POST / PUT)

```json
{
  "name": "Maria Silva",
  "cpf": "12345678901",
  "income": 6500.0,
  "birthDate": "1994-07-20",
  "children": 2
}
```

---

### ⚠️ Exception Handling

| Scenario | HTTP Status |
|---|---|
| Client ID not found (GET, PUT, DELETE) | `404 Not Found` |
| Validation error (blank name, future birthDate) | `422 Unprocessable Entity` |

**Validation error response body:**

```json
{
  "timestamp": "2024-01-01T10:00:00Z",
  "status": 422,
  "error": "Validation error",
  "path": "/clients",
  "errors": [
    { "field": "name", "message": "Name cannot be blank" },
    { "field": "birthDate", "message": "Birth date cannot be a future date" }
  ]
}
```

---

### ✅ Checklist (Requirements)

- [x] Find client by ID returns existing client
- [x] Find client by ID returns 404 for non-existing client
- [x] Paginated list returns correctly
- [x] Create client with valid data
- [x] Create client returns 422 with custom messages for invalid data
- [x] Update client with valid data
- [x] Update client returns 404 for non-existing client
- [x] Update client returns 422 with custom messages for invalid data
- [x] Delete existing client
- [x] Delete returns 404 for non-existing client

---

### 🗂️ Project Structure

```
client-management-api/
└── src/
    └── main/
        ├── java/
        │   └── com/example/clientapi/
        │       ├── controllers/       # REST Controllers
        │       ├── dto/               # Data Transfer Objects
        │       ├── entities/          # JPA Entities
        │       ├── repositories/      # Spring Data Repositories
        │       ├── services/          # Business logic
        │       └── exceptions/        # Global exception handler
        └── resources/
            ├── application.properties
            └── import.sql             # Database seed (10+ clients)
```

---

### ▶️ Running the project

**Prerequisites:** Java 17+ and Maven installed.

```bash
# Clone the repository
git clone https://github.com/HendersonSilva53/client-management-api
cd client-management-api/client-management-api

# Run the application
./mvnw spring-boot:run
```

The API will be available at: `http://localhost:8080`

**H2 Console:** `http://localhost:8080/h2-console`
```
JDBC URL:  jdbc:h2:mem:testdb
Username:  sa
Password:  (empty)
```

---

## 🇧🇷 Português

### Sobre

Este projeto faz parte da **Formação Desenvolvedor Moderno** da [DevSuperior](https://devsuperior.com.br). Implementa um CRUD RESTful completo para o recurso `Client`, seguindo boas práticas de API REST, arquitetura em camadas, tratamento global de exceções e Bean Validation.

---

### 🛠️ Tecnologias

| Tecnologia | Finalidade |
|---|---|
| Java 17+ | Linguagem |
| Spring Boot | Framework da aplicação |
| Spring Data JPA / Hibernate | ORM e persistência |
| H2 Database | Banco em memória para testes |
| Bean Validation | Validação de dados |
| Maven | Gerenciamento de dependências |

---

### 📡 Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/clients/{id}` | Buscar cliente por ID |
| `GET` | `/clients?page=0&size=6&sort=name` | Listagem paginada |
| `POST` | `/clients` | Inserir novo cliente |
| `PUT` | `/clients/{id}` | Atualizar cliente |
| `DELETE` | `/clients/{id}` | Deletar cliente |

---

### 📸 API em funcionamento

#### 🔍 GET /clients/{id}
![Buscar cliente por ID](docs/images/get-client.png)

#### ➕ POST /clients
![Inserir novo cliente](docs/images/post-client.png)

#### ⚠️ Erro de Validação (422)
![Resposta de erro de validação](docs/images/erro-422.png)

---

### 📥 Corpo da requisição (POST / PUT)

```json
{
  "name": "Maria Silva",
  "cpf": "12345678901",
  "income": 6500.0,
  "birthDate": "1994-07-20",
  "children": 2
}
```

---

### ⚠️ Tratamento de Exceções

| Situação | Status HTTP |
|---|---|
| ID não encontrado (GET, PUT, DELETE) | `404 Not Found` |
| Erro de validação (nome vazio, data futura) | `422 Unprocessable Entity` |

**Exemplo de resposta de erro de validação:**

```json
{
  "timestamp": "2024-01-01T10:00:00Z",
  "status": 422,
  "error": "Dados inválidos",
  "path": "/clients",
  "errors": [
    { "field": "name", "message": "Nome não pode ser vazio" },
    { "field": "birthDate", "message": "Data de nascimento não pode ser futura" }
  ]
}
```

---

### ✅ Checklist de Requisitos

- [x] Busca por id retorna cliente existente
- [x] Busca por id retorna 404 para cliente inexistente
- [x] Busca paginada retorna listagem corretamente
- [x] Inserção de cliente com dados válidos
- [x] Inserção retorna 422 e mensagens customizadas com dados inválidos
- [x] Atualização de cliente com dados válidos
- [x] Atualização retorna 404 para cliente inexistente
- [x] Atualização retorna 422 e mensagens customizadas com dados inválidos
- [x] Deleção de cliente existente
- [x] Deleção retorna 404 para cliente inexistente

---

### ▶️ Como executar

**Pré-requisitos:** Java 17+ e Maven instalados.

```bash
# Clone o repositório
git clone https://github.com/HendersonSilva53/client-management-api
cd client-management-api/client-management-api

# Execute a aplicação
./mvnw spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

**Console H2:** `http://localhost:8080/h2-console`
```
JDBC URL:  jdbc:h2:mem:testdb
Username:  sa
Password:  (vazio)
```

---

<div align="center">

Made by [Henderson Silva](https://github.com/HendersonSilva53)

</div>
