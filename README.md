
# 🏦 Mini Bank

A small banking backend built with Java 21 and Spring Boot, designed to explore modern backend engineering technologies and architecture through practical development.

The project will support account management, deposits, money transfers, currency conversion, transaction history and event-driven notifications.

> 🚧 In active development.

## 📱 Features

- [x] Immutable Money value object with precise decimal arithmetic
- [x] Currency validation and monetary equality
- [x] Maven multi-module project
- [x] Spring Boot application and health endpoint
- [ ] Open accounts and deposit money
- [ ] Safe transfers with database transactions, row locks and idempotency
- [ ] Cross-currency transfers using the Frankfurter API
- [ ] Transaction history
- [ ] Kafka notifications stored in Cassandra
- [ ] Authentication and account-level authorization

## 🛠 Tech stack

| Technology | Purpose | Status |
| --- | --- | --- |
| Java 21 + Maven | Language and multi-module build | ✅ |
| JUnit 6 | Automated testing | ✅ |
| Spring Boot 4.1.3 | Backend application framework | ✅ |
| Spring Web MVC | REST API development | 🚧 |
| Validation + Actuator | Request validation and monitoring | 🚧 |
| Spring Modulith | Feature module boundaries | Planned |
| PostgreSQL + Spring Data JPA + Flyway | Persistence and migrations | Planned |
| Docker + Compose | Local infrastructure | Planned |
| RestClient | External FX API integration | Planned |
| Spring Security | Authentication and authorization | Planned |
| Apache Kafka | Event-driven communication | Planned |
| Apache Cassandra | Notification history | Planned |
| Jenkins | CI/CD | Planned |
| Kubernetes | Container orchestration | Planned |
| AWS | Cloud deployment | Planned |
| Claude Code | AI-assisted development | Planned |

## 🏗 Current architecture

```text
mini-bank/
├── bank-core/          # Framework-independent Money domain class
├── account-service/    # Spring Boot application
├── .mvn/               # Maven Wrapper configuration
├── mvnw
├── mvnw.cmd
└── pom.xml             # Shared Maven configuration
```

The account-service module depends on bank-core, keeping monetary
business logic independent of Spring Boot and infrastructure.

## Planned architecture

Package by feature, with controller, service and repository layers
inside each feature. Spring Modulith will enforce module boundaries.

```text
Client --> account-service --> PostgreSQL
                 |
                 +--> Frankfurter FX API
                 |
                 +--> Kafka --> notification-service --> Cassandra
```

## ▶️ How to run

### Requirements

- Java 21
- Git

Maven is automatically managed by the Maven Wrapper.

### Build the project

Windows:

```powershell
.\mvnw.cmd clean package
```

Linux/macOS:

```bash
./mvnw clean package
```

### Start the application

```bash
java -jar account-service/target/account-service-0.1.0-SNAPSHOT.jar
```

Alternatively, run `MiniBankApplication.java` directly from IntelliJ IDEA.

### Verify application health

Open:

http://localhost:8080/actuator/health

The JSON response should contain `"status": "UP"`.

## 🧪 Tests

Windows:

```powershell
.\mvnw.cmd test
```

Linux/macOS:

```bash
./mvnw test
```

Tests currently cover floating-point precision, monetary arithmetic,
currency validation, immutability, equality, hash codes and Spring Boot
application startup.
