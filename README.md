# ByteBank API

A comprehensive banking REST API built with Spring Boot, featuring JPA/Hibernate, Spring Security with role-based access control, BCrypt password encryption, transaction management, and comprehensive logging.

## Features

- ✅ **REST APIs** - Complete RESTful API with `@RestController`
- ✅ **JPA/Hibernate** - Database persistence with JPA entities and repositories
- ✅ **@Transactional** - Transaction management for data consistency
- ✅ **BCrypt Password Encryption** - Secure password hashing
- ✅ **Role-Based Access Control** - USER and ADMIN roles with method-level security
- ✅ **Exception Handling** - Global exception handler with `@ControllerAdvice`
- ✅ **Logging** - Comprehensive logging with SLF4J

## Technology Stack

- **Spring Boot 4.0.1**
- **Spring Data JPA / Hibernate**
- **Spring Security** (BCrypt password encoding)
- **H2 Database** (Development) / MySQL (Production ready)
- **Maven**

## Project Structure

```
src/main/java/com/bytebank/bytebank_api/
├── model/              # JPA Entities (User, Account, Transaction)
├── repository/         # JPA Repositories
├── service/            # Business Logic with @Transactional
├── controller/         # REST Controllers
├── security/           # Spring Security Configuration
├── exception/          # Global Exception Handler
└── dto/                # Data Transfer Objects
```

## API Endpoints

### User Management

#### Register User (Public)
```
POST /api/users/register
Content-Type: application/json

{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "password123",
  "fullName": "John Doe",
  "roles": ["USER"]
}
```

#### Get User by ID
```
GET /api/users/{id}
Authorization: Basic <credentials>
```

#### Get All Users (ADMIN only)
```
GET /api/users
Authorization: Basic <credentials>
```

#### Update User
```
PUT /api/users/{id}
Authorization: Basic <credentials>
Content-Type: application/json

{
  "email": "newemail@example.com",
  "fullName": "John Updated",
  "password": "newpassword123"
}
```

#### Delete User (ADMIN only)
```
DELETE /api/users/{id}
Authorization: Basic <credentials>
```

### Account Management

#### Create Account
```
POST /api/accounts/{userId}?accountType=SAVINGS
Authorization: Basic <credentials>
```

Account Types: `SAVINGS`, `CHECKING`, `CURRENT`

#### Get Account by Number
```
GET /api/accounts/{accountNumber}
Authorization: Basic <credentials>
```

#### Get Accounts by User ID
```
GET /api/accounts/user/{userId}
Authorization: Basic <credentials>
```

#### Get All Accounts (ADMIN only)
```
GET /api/accounts
Authorization: Basic <credentials>
```

#### Deactivate Account (ADMIN only)
```
PUT /api/accounts/{accountNumber}/deactivate
Authorization: Basic <credentials>
```

### Transaction Management

#### Deposit
```
POST /api/transactions/deposit?accountNumber=1234567890&amount=100.00&description=Initial deposit
Authorization: Basic <credentials>
```

#### Withdraw
```
POST /api/transactions/withdraw?accountNumber=1234567890&amount=50.00&description=ATM withdrawal
Authorization: Basic <credentials>
```

#### Transfer
```
POST /api/transactions/transfer?fromAccountNumber=1234567890&toAccountNumber=0987654321&amount=25.00&description=Payment
Authorization: Basic <credentials>
```

#### Get Transactions by Account
```
GET /api/transactions/account/{accountNumber}
Authorization: Basic <credentials>
```

#### Get Transaction by ID (ADMIN only)
```
GET /api/transactions/{transactionId}
Authorization: Basic <credentials>
```

#### Get All Transactions (ADMIN only)
```
GET /api/transactions
Authorization: Basic <credentials>
```

## Security

### Authentication
The API uses **HTTP Basic Authentication**. Include credentials in the Authorization header:
```
Authorization: Basic base64(username:password)
```

### Role-Based Access Control

- **USER Role**: Can access their own resources (accounts, transactions)
- **ADMIN Role**: Can access all resources

### Default Admin User
```
Username: admin
Password: admin123
Role: ADMIN
```

## Database Configuration

### Development (H2 In-Memory Database)
The application is configured to use H2 database by default. Access the H2 console at:
```
http://localhost:8080/h2-console
```

Connection details:
- JDBC URL: `jdbc:h2:mem:bytebankdb`
- Username: `sa`
- Password: (empty)

### Production (MySQL)
To use MySQL, update `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bytebankdb?createDatabaseIfNotExist=true
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

## Running the Application

1. **Build the project:**
   ```bash
   mvn clean install
   ```

2. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

3. **Access the API:**
   - Base URL: `http://localhost:8080`
   - H2 Console: `http://localhost:8080/h2-console`

## Logging

Logging is configured in `application.properties`:
- Console logging with timestamps
- File logging to `logs/bytebank-api.log`
- Log rotation (10MB max, 30 days history)
- Debug level for application packages
- SQL query logging enabled

## Exception Handling

All exceptions are handled globally by `GlobalExceptionHandler`:
- **Validation Errors**: Returns 400 with field-level error details
- **Access Denied**: Returns 403 Forbidden
- **Authentication Failed**: Returns 401 Unauthorized
- **Runtime Errors**: Returns 400 with error message
- **Unexpected Errors**: Returns 500 with generic message

## Example Usage

### 1. Register a new user
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "jane_doe",
    "email": "jane@example.com",
    "password": "password123",
    "fullName": "Jane Doe",
    "roles": ["USER"]
  }'
```

### 2. Create an account (authenticated)
```bash
curl -X POST "http://localhost:8080/api/accounts/1?accountType=SAVINGS" \
  -u "jane_doe:password123"
```

### 3. Make a deposit
```bash
curl -X POST "http://localhost:8080/api/transactions/deposit?accountNumber=1234567890&amount=1000.00&description=Initial%20deposit" \
  -u "jane_doe:password123"
```

### 4. Transfer money
```bash
curl -X POST "http://localhost:8080/api/transactions/transfer?fromAccountNumber=1234567890&toAccountNumber=0987654321&amount=100.00&description=Payment" \
  -u "jane_doe:password123"
```

## Transaction Management

All service methods are annotated with `@Transactional` to ensure:
- **Atomicity**: All operations succeed or fail together
- **Consistency**: Database remains in a valid state
- **Isolation**: Concurrent transactions don't interfere
- **Durability**: Committed changes are permanent

## Password Security

Passwords are encrypted using **BCrypt** with:
- Automatic salt generation
- Configurable strength (default: 10 rounds)
- One-way hashing (cannot be decrypted)

## License

This project is part of a Spring Boot learning exercise.
