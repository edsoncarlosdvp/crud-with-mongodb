# 📋 Edcorps - Sistema de Gerenciamento de Usuários

## 🎯 Visão Geral

**Edcorps** é uma aplicação backend desenvolvida com **Spring Boot 4.0.6** e **Java 25**, projetada para gerenciar usuários de forma eficiente. A aplicação utiliza **MongoDB** como banco de dados NoSQL, oferecendo escalabilidade e flexibilidade no armazenamento de dados.

Este projeto implementa uma **API RESTful** completa com operações CRUD (Create, Read, Update, Delete) para gerenciamento de usuários, seguindo as melhores práticas de arquitetura em camadas.

**Observação**
Esta aplicação visa aplicar estudos com o MongoDB.

---

## 🏗️ Arquitetura do Projeto

A aplicação segue uma **arquitetura em camadas** bem definida, promovendo separação de responsabilidades e facilitando manutenção e testes:

```
┌─────────────────────────────────────────────────────┐
│               CONTROLLER LAYER                       │
│            (UserController)                          │
│      - Gerencia requisições HTTP                     │
│      - Validação de entrada                          │
│      - Respostas HTTP                                │
└──────────────┬──────────────────────────────────────┘
               │
┌──────────────▼──────────────────────────────────────┐
│               BUSINESS LAYER                         │
│            (UserService)                             │
│      - Lógica de negócio                             │
│      - Regras de negócio                             │
│      - Orquestração de dados                         │
└──────────────┬──────────────────────────────────────┘
               │
┌──────────────▼──────────────────────────────────────┐
│           INFRASTRUCTURE LAYER                       │
│      - Entities: Modelos de dados                    │
│      - Repository: Acesso ao banco                   │
│      - Persistência de dados                         │
└─────────────────────────────────────────────────────┘
```

### 📁 Estrutura de Diretórios

```
edcorps/
├── src/
│   ├── main/
│   │   ├── java/com/edcarlos/edcorps/
│   │   │   ├── EdcorpsApplication.java          # Classe principal da aplicação
│   │   │   ├── controller/
│   │   │   │   └── UserController.java          # Endpoints REST
│   │   │   ├── bussiness/
│   │   │   │   └── UserService.java             # Lógica de negócio
│   │   │   └── infrastructure/
│   │   │       ├── entities/
│   │   │       │   └── User.java                # Modelo de dados
│   │   │       └── repository/
│   │   │           └── UserRepository.java      # Acesso a dados
│   │   └── resources/
│   │       └── application.properties           # Configurações
│   └── test/
│       └── java/com/edcarlos/edcorps/
│           └── EdcorpsApplicationTests.java     # Testes
├── pom.xml                                      # Gerenciador de dependências
└── README.md                                    # Este arquivo
```

---

## 🚀 Tecnologias Utilizadas

| Tecnologia | Versão | Descrição |
|---|---|---|
| **Java** | 25 | Linguagem de programação |
| **Spring Boot** | 4.0.6 | Framework web e IoC |
| **MongoDB** | - | Banco de dados NoSQL |
| **Maven** | - | Gerenciador de dependências |

### Dependências Principais

- **spring-boot-starter-data-mongodb**: Integração com MongoDB
- **spring-boot-starter-webmvc**: Framework web MVC
- **spring-boot-starter-data-mongodb-test**: Testes com MongoDB
- **spring-boot-starter-webmvc-test**: Testes unitários e de integração

---

## 📦 Modelos e Entidades

### User (Entidade Principal)

```java
@Document(collation="user")
public class User {
  @Id
  String id;           // Identificador único (MongoDB ObjectId)
  String name;         // Nome do usuário
  String email;        // Email do usuário
}
```

**Coleção MongoDB**: `user`

**Campos**:
- **id**: Identificador único gerado automaticamente pelo MongoDB
- **name**: Nome completo do usuário
- **email**: Endereço de email do usuário

---

## 🔌 API REST - Endpoints

### Base URL
```
http://localhost:8080/user
```

### Endpoints Disponíveis

#### 1️⃣ **Criar Novo Usuário**
```http
POST /user
Content-Type: application/json

{
  "name": "João Silva",
  "email": "joao@example.com"
}
```
**Resposta (201 Created)**:
```json
{
  "id": "507f1f77bcf86cd799439011",
  "name": "João Silva",
  "email": "joao@example.com"
}
```

---

#### 2️⃣ **Listar Todos os Usuários**
```http
GET /user
```
**Resposta (200 OK)**:
```json
[
  {
    "id": "507f1f77bcf86cd799439011",
    "name": "João Silva",
    "email": "joao@example.com"
  },
  {
    "id": "507f1f77bcf86cd799439012",
    "name": "Maria Santos",
    "email": "maria@example.com"
  }
]
```

---

#### 3️⃣ **Atualizar Usuário Existente**
```http
PUT /user
Content-Type: application/json

{
  "id": "507f1f77bcf86cd799439011",
  "name": "João Silva Atualizado",
  "email": "joao.novo@example.com"
}
```
**Resposta (200 OK)**:
```json
{
  "id": "507f1f77bcf86cd799439011",
  "name": "João Silva Atualizado",
  "email": "joao.novo@example.com"
}
```

---

#### 4️⃣ **Deletar Usuário**
```http
DELETE /user?id=507f1f77bcf86cd799439011
```
**Resposta (202 Accepted)**:
```
(Vazio - sem corpo na resposta)
```

---

## 🔧 Configuração e Execução

### Pré-requisitos

- ✅ Java 25 instalado
- ✅ Maven 3.6+ instalado
- ✅ MongoDB instalado e rodando localmente

### Variáveis de Ambiente

Editar o arquivo [application.properties](src/main/resources/application.properties):

```properties
spring.application.name=edcorps
spring.mongodb.uri=mongodb://localhost:27017/local
```

**Configurações disponíveis**:
- `spring.application.name`: Nome da aplicação (padrão: edcorps)
- `spring.mongodb.uri`: URI de conexão com MongoDB (padrão: mongodb://localhost:27017/local)

### Instalação de Dependências

```bash
mvn clean install
```

### Execução da Aplicação

```bash
mvn spring-boot:run
```

Ou via terminal do Windows:

```bash
mvnw.cmd spring-boot:run
```

A aplicação iniciará em: `http://localhost:8080`

---

## 🧪 Testes

### Executar Testes

```bash
mvn test
```

### Teste de Integração Completo

```bash
mvn integration-test
```

**Arquivo de testes**: [EdcorpsApplicationTests.java](src/test/java/com/edcarlos/edcorps/EdcorpsApplicationTests.java)

---

## 📋 Fluxo de Requisições

```
Client HTTP Request
    ↓
[UserController] - Recebe requisição, valida e roteia
    ↓
[UserService] - Aplica lógica de negócio
    ↓
[UserRepository] - Interage com o banco MongoDB
    ↓
[MongoDB] - Persiste/Recupera dados
    ↓
Response JSON
```

---

## 🔍 Explicação das Camadas

### 1️⃣ **Controller Layer** (UserController)
- **Responsabilidade**: Gerenciar requisições HTTP
- **Operações**:
  - `POST /user`: Salvar novo usuário
  - `GET /user`: Listar todos os usuários
  - `PUT /user`: Atualizar usuário existente
  - `DELETE /user?id={id}`: Deletar usuário

### 2️⃣ **Business Layer** (UserService)
- **Responsabilidade**: Aplicar lógica de negócio
- **Operações**:
  - Validar antes de salvar
  - Verificar existência antes de atualizar
  - Orquestrar chamadas ao repositório

### 3️⃣ **Infrastructure Layer**
- **Repository**: Interface com MongoDB via Spring Data
- **Entities**: Modelos de dados que mapeiam coleções MongoDB

---

## 📝 Convenções de Código

- **Pacotes**: `com.edcarlos.edcorps.*` 
- **Naming**: PascalCase para classes, camelCase para variáveis
- **Arquitetura**: Camadas bem definidas (Controller → Business → Repository)
- **Injeção de Dependência**: Utiliza construtor para melhor testabilidade

---

## 🚨 Troubleshooting

### Erro: "Connection to MongoDB failed"
```
Solução: Verifique se MongoDB está rodando
- Windows: net start MongoDB
- Validate URI em application.properties
```

### Erro: "Port 8080 already in use"
```
Solução: Mude a porta em application.properties
server.port=8081
```

### Erro: "Java version incompatibility"
```
Solução: Verifique versão do Java
java -version
# Esperado: openjdk 25 ou similar
```

---

## 📄 Licença

FREE.

---

## 🔗 Recursos Úteis

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [MongoDB Documentation](https://docs.mongodb.com/)
- [Spring Data MongoDB](https://spring.io/projects/spring-data-mongodb)
- [RESTful API Best Practices](https://restfulapi.net/)

---

**Última atualização**: Maio 2026

