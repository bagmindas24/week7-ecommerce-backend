# E-commerce Backend with Database Integration

## Project Description
A comprehensive e-commerce backend system with complete database integration using Spring Boot, Spring Data JPA, and PostgreSQL. Features include product management, order processing, user management, and payment integration with proper database design and optimization.

## Features
- Complete e-commerce database schema with relationships
- Product catalog with categories, inventory, and pricing
- Shopping cart and order management
- User authentication and profile management
- Payment processing system
- Database migrations with Flyway
- Transaction management for order processing
- Query optimization with indexes and caching
- Connection pooling with HikariCP
- Comprehensive API documentation

## Database Schema
### Core Tables
- **users**: id, email, password, name, role, created_at, updated_at
- **products**: id, name, description, price, stock, category_id, created_at
- **categories**: id, name, description, parent_category_id
- **orders**: id, user_id, total_amount, status, created_at, updated_at
- **order_items**: id, order_id, product_id, quantity, price
- **payments**: id, order_id, amount, method, status, transaction_id

### Relationships
- One User has Many Orders
- One Order has Many OrderItems
- One Product belongs to One Category
- One Category has Many Products
- One Order has One Payment

## Technology Stack
- **Java 17**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **PostgreSQL 15**
- **Flyway** (Database migrations)
- **HikariCP** (Connection pooling)
- **Docker** (Containerization)
- **Lombok** (Reducing boilerplate)
- **MapStruct** (Object mapping)

## API Endpoints
### Products
- `GET /api/products` - Get products with pagination and filtering
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create new product (Admin only)
- `PUT /api/products/{id}` - Update product (Admin only)
- `DELETE /api/products/{id}` - Delete product (Admin only)

### Orders
- `GET /api/orders` - Get user's orders
- `GET /api/orders/{id}` - Get order details
- `POST /api/orders` - Create new order
- `PUT /api/orders/{id}/cancel` - Cancel order

### Users
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login
- `GET /api/users/profile` - Get user profile
- `PUT /api/users/profile` - Update profile

## How to Run
### Using Docker Compose
```bash
# Start PostgreSQL and application
docker-compose up -d

# Application will be available at http://localhost:8080
```

### Manual Setup
```bash
# Start PostgreSQL database
# Update application.yml with database credentials

# Build and run application
mvn clean package
java -jar target/ecommerce-0.0.1-SNAPSHOT.jar
```

## Database Configuration
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/ecommerce_db
    username: postgres
    password: password
    hikari:
      maximum-pool-size: 10
      minimum-idle: 5
      connection-timeout: 30000

  jpa:
    hibernate:
      ddl-auto: validate
    properties:
      hibernate:
        format_sql: true
        jdbc:
          batch_size: 20

  flyway:
    enabled: true
    locations: classpath:db/migration
```
