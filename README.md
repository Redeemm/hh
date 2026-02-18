# Host2Host API

A Spring Boot REST API for host-to-host financial institution integration.

**Stack:** Java 17, Spring Boot 3.5.10, Apache Camel 4.17.0, PostgreSQL

- Base API path: `http://localhost:8080/host2host/api/v1`
- Swagger UI: `http://localhost:8080/host2host/api/swagger-ui/index.html#/`

---

## Prerequisites

- Java 17 (JDK)
- Maven 3.9+ (or use the included `./mvnw` wrapper)
- PostgreSQL (running locally)
- AWS CLI (configured with credentials that have CodeArtifact read access)

---

## AWS CodeArtifact Setup — CAMP Dependencies

The `camp-security` and `camp-core` libraries are hosted in AWS CodeArtifact and must be accessible before building.

### Step 1: Authenticate and export the token

```bash
export CODEARTIFACT_AUTH_TOKEN=$(aws codeartifact get-authorization-token \
  --domain corelite-artifact \
  --domain-owner 485231581386 \
  --region eu-west-1 \
  --query authorizationToken \
  --output text)
```

> The token is valid for 12 hours. Re-run this command if you get authentication errors during a build.

### Step 2: Configure Maven settings

Add the following to `~/.m2/settings.xml` (create the file if it doesn't exist):

```xml
<settings>
  <servers>
    <server>
      <id>corelite-artifact-camp</id>
      <username>aws</username>
      <password>${env.CODEARTIFACT_AUTH_TOKEN}</password>
    </server>
  </servers>

  <profiles>
    <profile>
      <id>corelite-artifact-camp</id>
      <activation>
        <activeByDefault>true</activeByDefault>
      </activation>
      <repositories>
        <repository>
          <id>corelite-artifact-camp</id>
          <url>https://corelite-artifact-485231581386.d.codeartifact.eu-west-1.amazonaws.com/maven/camp/</url>
        </repository>
      </repositories>
    </profile>
  </profiles>
</settings>
```

---

## Database Setup

Create a local PostgreSQL database:

```sql
CREATE DATABASE host2host;
-- default credentials assumed: postgres / password
```

Hibernate is configured with `ddl-auto=update`, so the schema is created and updated automatically on startup — no migration scripts need to be run manually.

---

## Application Configuration

The main config file is `src/main/resources/application.properties`. The defaults work for local development out of the box:

| Property | Default | Notes |
|---|---|---|
| `server.port` | `8080` | |
| `spring.datasource.url` | `jdbc:postgresql://localhost:5432/host2host` | |
| `spring.datasource.username` | `postgres` | |
| `spring.datasource.password` | `password` | |
| `enable.camp.authentication` | `false` | Set to `true` to enable JWT auth |
| `enable.camp.authorization` | `false` | Set to `true` to enable role-based access |

---

## Running the Application

Ensure the `CODEARTIFACT_AUTH_TOKEN` environment variable is exported (see above) before building for the first time.

```bash
# Using the Maven wrapper (no local Maven install required)
./mvnw spring-boot:run

# Or with a local Maven install
mvn spring-boot:run
```

The application will be available at `http://localhost:8080`.

---

## Available Endpoints

All routes are under `/host2host/api/v1/`:

| Method | Path | Description |
|---|---|---|
| `GET` | `/health` | Health check |
| `POST` | `/auth/login` | Authenticate and obtain a JWT |
| `POST` | `/auth/verify2fa` | 2FA verification |
| `GET/POST/PUT/DELETE` | `/institutions` | Institution management |
| `GET/POST/PUT/DELETE` | `/products` | Product management |
| `GET/POST/PUT/DELETE` | `/product-types` | Product type management |
| `GET/POST/PUT/DELETE` | `/product-services` | Product service management |
| `GET/POST/PUT/DELETE` | `/institution-accounts` | Institution account sub-resources |
| `GET/POST/PUT/DELETE` | `/institution-contacts` | Institution contact sub-resources |
| `GET/POST/PUT/DELETE` | `/institution-product-services` | Institution product service mappings |
| `GET/POST/PUT/DELETE` | `/institution-product-service-limits` | Institution product service limits |
| `GET/POST/PUT/DELETE` | `/audits` | Audit log management |
| `GET/POST/PUT/DELETE` | `/user-roles` | User role management |

Full interactive documentation is available via Swagger UI at:
`http://localhost:8080/host2host/api/swagger-ui/index.html#/`
