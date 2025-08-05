# Jaiki Quarkus Template

A modern, minimal Quarkus starter template for building robust Java backends quickly.

## Features

- ⚡️ **Quxarkus** - Supersonic, Subatomic Java framework
- 🗄️ **JPA & Hibernate** - ORM for database access
- 🔒 **JWT Authentication** - Secure endpoints
- 🧩 **Modular Structure** - Clean package organization
- 🧪 **JUnit 5** - Unit and integration testing
- 🗃️ **Flyway** - Database migration management
- 🔍 **Liveness/Health Checks** - Built-in endpoints
- 📦 **Maven Wrapper** - Consistent builds

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.8+

### Installation

1. Clone this repository:
   ```bash
   git clone https://github.com/xjaiki/quarkus-template.git my-quarkus-app
   cd my-quarkus-app
   ```

2. Configure your environment:
   - Edit `src/main/resources/application.yml` for DB, ports, and other settings
   - (Optional) Update SQL migrations in `src/main/resources/db/migration/`

3. Start the development server:
   ```bash
   ./mvnw quarkus:dev
   # or
   mvn quarkus:dev
   ```

4. Open your browser and navigate to `http://localhost:8080`

## Project Structure

```
jaiki-quarkus-template/
├── mvnw                 # Maven wrapper script
├── pom.xml              # Maven project descriptor
├── src/
│   ├── main/
│   │   ├── java/        # Java source code
│   │   │   └── it/jaiki/
│   │   │       ├── config/
│   │   │       ├── data/           # DTOs
│   │   │       ├── exception/      # Custom exceptions
│   │   │       ├── model/          # Entities
│   │   │       ├── repository/     # Data access
│   │   │       ├── resource/       # REST endpoints
│   │   │       └── service/        # Business logic
│   │   ├── resources/
│   │   │   ├── application.yml     # Main config
│   │   │   ├── import.sql          # Initial data
│   │   │   ├── privatekey.pem      # JWT private key
│   │   │   ├── META-INF/resources/publickey.pem # JWT public key
│   │   │   └── db/migration/       # Flyway migrations
│   └── test/
│       └── java/it/jaiki/          # Test classes
└── README.md
```

## Available Scripts

- `./mvnw quarkus:dev` - Start development server
- `./mvnw package` - Build the application
- `./mvnw test` - Run tests

## Customization

### Database
- Configure connection in `application.yml`
- Add/modify migration files in `src/main/resources/db/migration/`

### Security
- JWT keys in `src/main/resources/privatekey.pem` and `META-INF/resources/publickey.pem`
- Secure endpoints in `resource/` package

## Acknowledgments

- [Quarkus](https://quarkus.io/)
- [Hibernate](https://hibernate.org/)
- [Flyway](https://flywaydb.org/)
- [JUnit 5](https://junit.org/junit5/)
