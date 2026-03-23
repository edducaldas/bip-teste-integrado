# 🚀 Backend - Gestão de Benefícios

Este projeto é o backend da aplicação de gestão de benefícios, desenvolvido com **Spring Boot**, integrando com um módulo **EJB** responsável pela lógica de transferência e CRUD.

---

## 📌 Objetivo

Fornecer uma API REST para:

- Exposição dos endpoints de benefícios
- Integração com o módulo EJB
- Execução de operações de CRUD
- Transferência de valores com consistência transacional
---

## 🧱 Arquitetura

A aplicação segue uma arquitetura em camadas:

```
Frontend → Spring Boot REST API → EJB → Database
```

### Tecnologias utilizadas

* Java 17
* Spring Boot 2.7.x
* Spring Data JPA
* H2 Database (ou outro banco relacional)
* EJB (Jakarta EE)
* Maven
* Swagger / OpenAPI

---

## 🗄️ Banco de Dados

Execute os scripts disponíveis na pasta `/db`:

```bash
db/schema.sql
db/seed.sql
```

Isso irá:

* Criar a tabela `BENEFICIO`
* Inserir registros iniciais para testes

---

## ▶️ Como rodar o projeto

### 1. Backend

```bash
cd backend-module
mvn clean install
mvn spring-boot:run
```

A aplicação estará disponível em:

```
http://localhost:8081
```

---

## 📚 Documentação da API

Swagger disponível em:

```
http://localhost:8081/swagger-ui.html
```

---

## 🔗 Endpoints

### 📌 Benefícios

| Método | Endpoint                  | Descrição     |
| ------ | ------------------------- | ------------- |
| GET    | `/api/v1/beneficios`      | Listar todos  |
| GET    | `/api/v1/beneficios/{id}` | Buscar por ID |
| POST   | `/api/v1/beneficios`      | Criar novo    |
| PUT    | `/api/v1/beneficios/{id}` | Atualizar     |
| DELETE | `/api/v1/beneficios/{id}` | Excluir       |

---

### 💸 Transferência

| Método | Endpoint                            | Descrição        |
| ------ | ----------------------------------- | ---------------- |
| POST   | `/api/v1/beneficios/transferencias` | Transferir valor |

#### Exemplo de requisição:

```json
{
  "fromId": 1,
  "toId": 2,
  "amount": 100.00
}
```

---

## ⚙️ Regras de Negócio

* IDs de origem e destino são obrigatórios
* Origem e destino devem ser diferentes
* Valor da transferência deve ser maior que zero
* Deve haver saldo suficiente no benefício de origem
* Operação é transacional (rollback em caso de erro)
* Controle de concorrência com **Optimistic Locking (@Version)**

---

## 🧠 Integração com EJB

A operação de transferência é delegada ao módulo EJB, que:

* Aplica validações de negócio
* Garante consistência transacional
* Utiliza controle de concorrência
* Evita inconsistências em cenários concorrentes

---

## ❗ Tratamento de Erros

A API possui tratamento global de exceções:

### Exemplos de resposta

```json
{
  "timestamp": "2026-03-21T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Saldo insuficiente."
}
```

---

## 🧪 Testes

Para executar os testes:

```bash
mvn test
```

### Cenários cobertos

* Criação de benefício
* Atualização
* Exclusão
* Transferência com sucesso
* Transferência com saldo insuficiente
* Validações de entrada

---

## 📂 Estrutura do Projeto

```
backend-module/
├── client/
├── controller/
├── service/
├── dto/
├── exception/
└── config/
```
---

## 👨‍💻 Autor

Desenvolvido por **Eduardo Caldas**
