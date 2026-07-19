Online Food Ordering System

A full-stack backend for an online food ordering platform, built with **Spring Boot**. It supports secure user authentication, cart management, and product categorization — the core building blocks of a real-world food delivery app (like Swiggy or Zomato).

Tech Stack

- Java 17
- Spring Boot 3.5.4
- Spring Security— authentication & role-based authorization
- Spring Data JPA — database persistence
- MySQL — relational database
- JWT (JSON Web Token)** — stateless token-based authentication
- Lombok— reduces boilerplate code
- Maven — dependency & build management

Features

- User Authentication & Authorization
    - JWT-based login/signup flow
    - Role-based access control (e.g. `USER`, `ADMIN`)
    - Custom `UserDetailsService` implementation with Spring Security

- Cart Management
    - Add/manage items in a shopping cart
    - Cart and CartItem entity relationships

- Category Management
    - Organize food items by category

- Address Management
    - Store and manage user delivery addresses

- Application Configuration
    - Centralized app config via `AppConfig`
    - Environment-based `application.properties`

Project Structure

```
src/main/java/com/thulshani/
 ├── config/          # App & security configuration
 ├── controller/       # REST API controllers (Auth, Cart, etc.)
 ├── model/            # JPA entities (User, Cart, CartItem, Category, Address)
 ├── repository/       # Spring Data JPA repositories
 ├── request/           # Request DTOs (e.g. LoginRequest)
 ├── response/          # Response DTOs (e.g. AuthResponse)
 ├── security/          # JWT provider, filters, constants
 └── service/            # Business logic (e.g. CustomerUserDetailService)
```

Getting Started

Prerequisites
- Java 17+
- Maven
- MySQL Server

Setup

1. Clone the repository
   ```bash
   git clone https://github.com/Thulshani/Online-Food-ordering.git
   cd Online-Food-ordering
   ```

2. Configure your database in `src/main/resources/application.properties`
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/your_db_name
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. Build and run the project
   ```bash
   ./mvnw spring-boot:run
   ```

4. The application will start on `http://localhost:8080`

Authentication Flow

1. User registers/logs in via `/auth` endpoints
2. Server validates credentials and issues a **JWT token**
3. Client includes the token in the `Authorization` header for subsequent requests
4. Spring Security filters validate the token and authorize access based on user role

Future Improvements

- Order placement & tracking
- Payment gateway integration
- Restaurant/menu management
- Frontend client (React/Angular)

Author

Thulshani
[GitHub](https://github.com/Thulshani)

