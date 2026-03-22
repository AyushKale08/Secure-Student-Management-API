# Student Management API – Spring Boot

RESTful backend with **Controller–Service–Repository** layout, **JWT auth**, **Spring Security**, **MySQL + JPA/Hibernate**, **BCrypt** passwords, **validation**, and **global exception handling**.

## Stack

- **Spring Boot 3.3.3** – Web, Data JPA, Validation, Security  
- **MySQL** – Spring Data JPA + Hibernate ORM  
- **JWT (jjwt 0.12.5)** – JSON Web Tokens for auth  
- **Spring Security** – Protected endpoints, stateless sessions  
- **BCrypt** – Password hashing  
- **Bean Validation** – Request validation; global `@RestControllerAdvice` for errors  

## Architecture

- **Controllers**: `AuthController`, `StudentController`, `HealthController`  
- **Services**: `AuthService` (signup/login), `StudentService` (student CRUD)  
- **Repositories**: `UserRepository`, `StudentRepository` (JPA)  
- **Security**: `JwtAuthenticationFilter` + `SecurityConfig` (permit auth + health; require JWT for `/api/**`)  
- **DTOs**: `JwtResponse`, `ApiResponse`, `ApiError` for consistent responses  

## Run

1. **MySQL**: Create DB and set credentials in `src/main/resources/application.properties`:

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/springdb
   spring.datasource.username=root
   spring.datasource.password=Root@1234
   ```

2. **Start app**:

   ```bash
   ./mvnw spring-boot:run
   ```

3. **Optional**: Set `JWT_SECRET` (min 32 chars) in env for production; default is in `application.properties`.  

Server: `http://localhost:8080`

## API

### Public (no auth)

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/health` | Health check |
| POST | `/api/auth/signup` | Register (body: `name`, `email`, `password`) |
| POST | `/api/auth/login` | Login (body: `email`, `password`) → returns `{ "data": { "token", "type", "email" } }` |

### Protected (header: `Authorization: Bearer <token>`)

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/students` | List students |
| POST | `/api/students` | Create student (body: `name`, `age`, `college`) |
| GET | `/api/students/{id}` | Get student by id |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

### Example

```bash
# Signup
curl -s -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@example.com","password":"secret123"}'

# Login
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"john@example.com","password":"secret123"}' | jq -r '.data.token')

# Create student (authenticated)
curl -s -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" -H "Authorization: Bearer $TOKEN" \
  -d '{"name":"Alice","age":22,"college":"MIT"}'
```

## Error responses

- **Validation (400)**: `ApiError` with `validationErrors` map (field → message).  
- **Auth (401)**: `ApiResponse` with `message` (e.g. invalid credentials).  
- **Forbidden (403)**: `ApiResponse` for access denied.  
- **Other (500)**: `ApiError` with status, error, message, path, timestamp.  

---

**Summary**: REST backend with Controller–Service–Repository, JWT auth, Spring Security, MySQL/JPA/Hibernate, BCrypt, validation, and global exception handling.
