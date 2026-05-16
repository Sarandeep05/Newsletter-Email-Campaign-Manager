# Email API Project

A Spring Boot REST API for managing email campaigns, mailing lists, and subscribers with JWT-based authentication.

## 🚀 Features
- **Security**: JWT Authentication for secure API access.
- **User Management**: Register and login functionality.
- **Mailing Lists**: Create and manage multiple mailing lists.
- **Subscribers**: Add/remove subscribers from mailing lists with duplicate prevention.
- **Campaigns**: Create, schedule, and view email campaigns.

---

## 🛠️ Tech Stack
- **Language**: Java 17
- **Framework**: Spring Boot 4.0.5
- **Database**: MySQL
- **Security**: Spring Security + JJWT
- **Build Tool**: Maven

---

## ⚙️ Configuration

### Prerequisites
- **MySQL Server**: Running on `localhost:3306`.
- **Database Name**: `emailapi`.
- **Java**: JDK 17 or higher.

### Database Connection
Configure your `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/emailapi
    username: root
    password: YourPassword
```

### Email Configuration
Configure your SMTP settings in `src/main/resources/application.properties`:
```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

---

## 🛣️ API Endpoints

### Authentication (Public)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Register a new user |
| `POST` | `/api/auth/login` | Login and receive a JWT token |

### Mailing Lists (Protected)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/mailinglists` | Create a new mailing list |
| `GET` | `/api/mailinglists` | Get all mailing lists |
| `POST` | `/api/mailinglists/{listId}/subscribers` | Add a subscriber to a list |

### Campaigns (Protected)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/campaigns/{listId}` | Create a campaign for a specific list |
| `GET` | `/api/campaigns` | List all campaigns |
| `POST` | `/api/campaigns/{id}/send` | Send a campaign |
| `POST` | `/api/campaigns/{id}/schedule` | Schedule a campaign for later |

---

## 🏃 How to Run

1. Clone the project.
2. Ensure MySQL is running and the `emailapi` database exists.
3. Run the following command in the terminal:
   ```bash
   ./mvnw spring-boot:run
   ```

---

## 🧪 Quick Test (cURL)

**1. Register a User**
```bash
curl -X POST http://localhost:8080/api/auth/register \
     -H "Content-Type: application/json" \
     -d '{"name": "Admin", "email": "admin@example.com", "password": "password123"}'
```

**2. Login**
```bash
curl -X POST http://localhost:8080/api/auth/login \
     -H "Content-Type: application/json" \
     -d '{"email": "admin@example.com", "password": "password123"}'
```

**3. Use Token to get Mailing Lists**
```bash
curl -X GET http://localhost:8080/api/mailinglists \
     -H "Authorization: Bearer YOUR_TOKEN_HERE"
```
