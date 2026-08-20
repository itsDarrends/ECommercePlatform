# KopiKup – Coffee Shop Ordering System

A production-ready microservices backend for a Sri Lankan coffee shop ordering platform. Built with Spring Boot 3.x, PostgreSQL, and integrated with PayHere for local payment processing.

## 🎯 Features

- **RESTful Backend** — Clean API design with Spring Boot 3.x
- **PostgreSQL Database** — Persistent data with optimized queries
- **JWT Authentication** — Secure endpoints via Clerk OAuth2
- **Payment Integration** — PayHere gateway for Sri Lankan transactions
- **Redis Caching** — Performance optimization for frequently accessed data
- **Microservices Architecture** — Modular, scalable design
- **Docker Support** — Easy deployment and containerization

## 🛠️ Tech Stack

```
Backend: Spring Boot 3.x | Java 21 | Maven
Database: PostgreSQL | Redis
Auth: Clerk JWT via Spring Security OAuth2
Payment: PayHere (Sri Lankan gateway)
Deployment: Render (backend) | Vercel (frontend)
```

## 📋 API Endpoints

```
GET    /api/products          — Get all coffee products
POST   /api/orders            — Create new order
GET    /api/orders/{id}       — Get order details
POST   /api/payments          — Process payment
GET    /api/orders/user/{uid} — Get user's order history
```

## 🚀 Getting Started

### Prerequisites
- Java 21
- PostgreSQL 14+
- Maven 3.8+
- Docker (optional)

### Local Setup

```bash
# Clone repository
git clone https://github.com/itsDarrends/ECommercePlatform.git
cd ECommercePlatform

# Configure environment
cp .env.example .env
# Update DATABASE_URL, CLERK_SECRET, PAYHEREKEY, REDIS_URL

# Build and run
mvn clean install
mvn spring-boot:run
```

The backend will be available at `http://localhost:8080`

### Docker Deployment

```bash
docker build -t kopikup-backend .
docker run -p 8080:8080 --env-file .env kopikup-backend
```

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/kopikup/
│   │   ├── config/        — Spring configurations
│   │   ├── controller/    — REST endpoints
│   │   ├── service/       — Business logic
│   │   ├── repository/    — JPA repositories
│   │   ├── entity/        — JPA entities
│   │   ├── dto/           — Data transfer objects
│   │   └── exception/     — Custom exceptions
│   └── resources/
│       └── application.yml — Spring config
└── test/ — JUnit + Mockito tests
```

## 🔐 Security

- **Authentication:** JWT via Clerk OAuth2
- **CORS:** Configured for frontend domains
- **Password Hashing:** BCrypt for sensitive data
- **Environment Variables:** Sensitive config in .env

## 📊 Database Schema

### Products Table
```sql
CREATE TABLE products (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10,2),
    image_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Orders Table
```sql
CREATE TABLE orders (
    id SERIAL PRIMARY KEY,
    user_id UUID NOT NULL,
    total_price DECIMAL(10,2),
    status VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## 🧪 Testing

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=OrderServiceTest

# With coverage
mvn test jacoco:report
```

## 🌐 Deployment

### Render (Backend)

```bash
# Connect repo to Render
# Environment variables:
# - DATABASE_URL
# - CLERK_SECRET_KEY
# - PAYHEREKEY
# - REDIS_URL

# Render will auto-deploy on push to main
```

## 🔄 CI/CD

GitHub Actions workflow automatically:
- ✅ Runs tests on PR
- ✅ Builds Docker image
- ✅ Deploys to Render on merge

## 🐛 Troubleshooting

**Port 8080 already in use?**
```bash
lsof -i :8080
kill -9 <PID>
```

**Database connection failed?**
- Verify `DATABASE_URL` in `.env`
- Check PostgreSQL is running
- Ensure IP whitelist allows your machine

**PayHere integration issues?**
- Verify merchant key in `.env`
- Test in sandbox mode first
- Check payment logs

## 📚 Related Repositories

- [KopiKup Frontend](https://github.com/itsDarrends/kopikup-frontend) — Next.js 16 + React
- [Emotional Analytics](https://github.com/itsDarrends/emotional-analytics-engine) — NLP sentiment analysis

## 📝 License

MIT License — See LICENSE file

## 💬 Questions?

Reach out via [email](mailto:itsdarrendsilva@gmail.com) or open an issue!

---

*Built with ☕ and 💻 in Colombo, Sri Lanka*
