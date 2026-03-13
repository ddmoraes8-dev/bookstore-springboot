# Online Bookstore - Spring Boot 3 + Java 17

Projeto backend para o teste técnico de **Java Senior**, adaptado para **Spring Boot 3**, **Java 17**, **PostgreSQL**, **Redis**, **JMS (Artemis)** e **Liquibase**.

## O que foi implementado

- CRUD de livros
- CRUD de clientes
- carrinho em Redis com TTL
- criação de pedido a partir do carrinho
- atualização de status do pedido
- cálculo de total e preço sem VAT
- notificação JMS simulada para:
  - mudança de status do pedido
  - estoque zerado
- migrations com Liquibase
- scripts SQL separados em `database/`
- dados fake de seed
- testes unitários básicos

## Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Spring Data Redis
- Spring JMS + Artemis
- PostgreSQL
- Liquibase
- Maven

## Estrutura principal

```text
src/main/java/com/example/bookstore
├── cart
├── config
├── controller
├── domain
├── dto
├── entity
├── exception
├── mapper
├── messaging
├── repository
└── service
```

## Como subir a infraestrutura

```bash
docker compose up -d
```

Isso sobe:

- PostgreSQL em `localhost:5432`
- Redis em `localhost:6379`
- Artemis em `localhost:61616`

## Como rodar a aplicação

```bash
mvn spring-boot:run
```

Ou gerar o jar:

```bash
mvn clean package
java -jar target/online-bookstore-1.0.0.jar
```

## Configuração padrão

- banco: `bookstore`
- usuário: `bookstore`
- senha: `bookstore`
- redis: `localhost:6379`
- artemis: `localhost:61616`

## Endpoints principais

### Books
- `POST /api/books`
- `GET /api/books`
- `GET /api/books/{id}`
- `PUT /api/books/{id}`
- `DELETE /api/books/{id}`

### Customers
- `POST /api/customers`
- `GET /api/customers`
- `GET /api/customers/{id}`
- `PUT /api/customers/{id}`
- `DELETE /api/customers/{id}`

### Carts
- `POST /api/carts/{customerId}`
- `GET /api/carts/{customerId}`
- `PUT /api/carts/{customerId}/items`
- `DELETE /api/carts/{customerId}`
- `DELETE /api/carts/{customerId}/items/{bookId}`

### Orders
- `POST /api/orders/from-cart/{customerId}`
- `GET /api/orders`
- `GET /api/orders/{id}`
- `PATCH /api/orders/{id}/status`

## Exemplos de uso

### Criar livro
```bash
curl -X POST http://localhost:8080/api/books   -H "Content-Type: application/json"   -d '{
    "name": "Domain-Driven Design",
    "isbn": "9780321125217",
    "publicationHouse": "Addison-Wesley",
    "category": "TECHNOLOGY",
    "price": 189.90,
    "stock": 15
  }'
```

### Criar cliente
```bash
curl -X POST http://localhost:8080/api/customers   -H "Content-Type: application/json"   -d '{
    "firstName": "João",
    "lastName": "Pereira",
    "email": "joao.pereira@example.com",
    "mobilePhone": "+55 11 99999-9999",
    "address": "Rua Exemplo, 123 - São Paulo/SP"
  }'
```

### Adicionar item ao carrinho
```bash
curl -X PUT http://localhost:8080/api/carts/1/items   -H "Content-Type: application/json"   -d '{
    "bookId": 1,
    "quantity": 2
  }'
```

### Criar pedido a partir do carrinho
```bash
curl -X POST http://localhost:8080/api/orders/from-cart/1   -H "Content-Type: application/json"   -d '{
    "deliveryAddress": "Rua das Flores, 100 - São Paulo/SP",
    "paymentMethod": "PIX"
  }'
```

### Atualizar status do pedido
```bash
curl -X PATCH http://localhost:8080/api/orders/1/status   -H "Content-Type: application/json"   -d '{
    "status": "SHIPPED"
  }'
```

## Scripts de banco

Além do Liquibase, existem scripts SQL prontos em:

- `database/schema.sql`
- `database/seed.sql`