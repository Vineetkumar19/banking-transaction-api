# Banking Transaction API

A Spring Boot REST API for managing customers, bank accounts, deposits, withdrawals, money transfers, and transaction history using Spring Data JPA and MySQL.

## Tech Stack

- Java
- Spring Boot
- Spring Web / REST API
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Jakarta Validation
- Postman

## Main Features

- Customer management
- Bank account management
- Deposit money
- Withdraw money
- Transfer money between accounts
- Transaction history
- Pagination
- Sorting
- Filtering by transaction type
- DTO-based request and response handling
- Input validation
- Custom exception handling
- JPA entity relationships
- Transaction management using @Transactional

## API Endpoints

### Customer APIs

POST /api/customers  
Create a new customer.

GET /api/customers/{id}  
Get customer details by ID.

GET /api/customers  
Get all customers.

### Account APIs

POST /api/accounts  
Create a new bank account.

GET /api/accounts/{id}  
Get account details by ID.

POST /api/accounts/{id}/deposit  
Deposit money into an account.

POST /api/accounts/{id}/withdraw  
Withdraw money from an account.

### Transaction APIs

POST /api/accounts/{id}/transfer  
Transfer money from one account to another account.

GET /api/accounts/{id}/transactions  
Get transaction history for an account.

## Transaction History

Transaction history supports pagination, sorting, and filtering.

Pagination:

GET /api/accounts/1/transactions?page=0&size=5

Filtering by transaction type:

GET /api/accounts/1/transactions?type=DEPOSIT

Transaction types:

- DEPOSIT
- WITHDRAW
- TRANSFER_OUT
- TRANSFER_IN

Sorting:

GET /api/accounts/1/transactions?sort=amount,desc

Pagination + filtering + sorting can also be combined:

GET /api/accounts/1/transactions?type=DEPOSIT&page=0&size=5&sort=amount,desc

## Money Transfer

The transfer feature allows money to be transferred between accounts, including accounts belonging to different customers.

## What I Learned

- Building REST APIs with Spring Boot
- Controller → Service → Repository architecture
- Dependency Injection
- DTOs
- JPA and Hibernate
- Entity relationships
- Spring Data JPA repositories
- @Transactional
- Validation
- Custom exceptions
- Global exception handling
- Pagination
- Sorting
- Filtering
- MySQL integration
- Testing APIs using Postman

## Configuration

Set these environment variables before running (never write them into the code):

- `DB_PASSWORD`: your MySQL password
