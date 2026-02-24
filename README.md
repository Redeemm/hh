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

All routes are under `/host2host/api/v1/`. Full interactive documentation available at:
`http://localhost:8080/host2host/api/swagger-ui/index.html#/`

---

### Health

| Method | Path | Description |
|---|---|---|
| `GET` | `/health` | Health check |

---

### Auth

| Method | Path | Description |
|---|---|---|
| `POST` | `/auth/login` | Authenticate user and return JWT |
| `POST` | `/auth/verify2fa` | Verify 2FA code and return JWT |

---

### Institutions

| Method | Path | Description |
|---|---|---|
| `GET` | `/institutions/index` | Retrieve all institutions |
| `GET` | `/institutions/view/{id}` | Retrieve institution by ID |
| `POST` | `/institutions/add` | Create a new institution |
| `PUT` | `/institutions/update/{id}` | Update an institution |

**Query params for `/index`:** `page`, `limit`, `search`, `name`, `location`, `status`

---

### Products

| Method | Path | Description |
|---|---|---|
| `GET` | `/products/index` | Retrieve all products |
| `GET` | `/products/view/{id}` | Retrieve product by ID |
| `POST` | `/products/add` | Create a new product |
| `PUT` | `/products/update/{id}` | Update a product |

**Query params for `/index`:** `page`, `limit`, `search`, `name`, `code`, `status`, `typeId`

---

### Product Types

| Method | Path | Description |
|---|---|---|
| `GET` | `/product-types/index` | Retrieve all product types |
| `GET` | `/product-types/view/{id}` | Retrieve product type by ID |
| `POST` | `/product-types/add` | Create a new product type |
| `PUT` | `/product-types/update/{id}` | Update a product type |

---

### Product Services

| Method | Path | Description |
|---|---|---|
| `GET` | `/product-services/index` | Retrieve all product services |
| `GET` | `/product-services/index/{productId}` | Retrieve product services by product |
| `GET` | `/product-services/view/{id}` | Retrieve product service by ID |
| `POST` | `/product-services/add` | Create a new product service |
| `PUT` | `/product-services/update/{id}` | Update a product service |

**Query params for `/index/{productId}`:** `page`, `limit`

---

### Institution Accounts

| Method | Path | Description |
|---|---|---|
| `GET` | `/institution-accounts/index/{institutionId}` | Retrieve accounts for an institution |
| `GET` | `/institution-accounts/view/{id}` | Retrieve account by ID |
| `POST` | `/institution-accounts/add` | Create a new institution account |
| `PUT` | `/institution-accounts/update/{id}` | Update an institution account |

**Query params for `/index/{institutionId}`:** `page`, `limit`, `search`, `currency`, `label`

---

### Institution Contacts

| Method | Path | Description |
|---|---|---|
| `GET` | `/institution-contacts/index/{institutionId}` | Retrieve contacts for an institution |
| `GET` | `/institution-contacts/view/{id}` | Retrieve contact by ID |
| `POST` | `/institution-contacts/add` | Create a new institution contact |
| `PUT` | `/institution-contacts/update/{id}` | Update an institution contact |

**Query params for `/index/{institutionId}`:** `page`, `limit`, `search`, `type`, `label`

---

### Institution Product Services

| Method | Path | Description |
|---|---|---|
| `GET` | `/institution-product-services/index/{institutionId}` | Retrieve product services for an institution |
| `GET` | `/institution-product-services/view/{id}` | Retrieve institution product service by ID |
| `POST` | `/institution-product-services/add` | Create a new institution product service |
| `PUT` | `/institution-product-services/update/{id}` | Update an institution product service |

**Query params for `/index/{institutionId}`:** `page`, `limit`, `search`, `serviceId`, `productId`, `status`

---

### Institution Product Service Limits

| Method | Path | Description |
|---|---|---|
| `GET` | `/institution-product-service-limits/index/{institutionProductServiceId}` | Retrieve limits for a product service |
| `GET` | `/institution-product-service-limits/view/{id}` | Retrieve limit by ID |
| `POST` | `/institution-product-service-limits/add` | Create a new limit |
| `PUT` | `/institution-product-service-limits/update/{id}` | Update a limit |

**Query params for `/index/{institutionProductServiceId}`:** `page`, `limit`, `search`, `type`

---

### Institution Credentials

| Method | Path | Description |
|---|---|---|
| `POST` | `/institution-credentials/set/{institutionId}` | Create or update institution credentials |
| `POST` | `/institution-credentials/reset` | Reset institution password |
| `POST` | `/institution-credentials/generate-api-key` | Generate a new API key (plain-text returned once) |
| `POST` | `/institution-credentials/api-key/status` | Enable or disable an institution API key |
| `GET` | `/institution-credentials/credentials/{institutionId}` | Get decrypted credentials _(temporal/testing only)_ |
| `GET` | `/institution-credentials/api-key/{institutionId}` | Get decrypted API key for an institution |
| `POST` | `/institution-credentials/token` | Authenticate institution and return JWT |
| `POST` | `/institution-credentials/token/refresh` | Exchange refresh token for new access token |
| `POST` | `/institution-credentials/logout` | Invalidate institution refresh token |
| `POST` | `/institution-credentials/revoke-token/{institutionId}` | Admin: forcefully revoke refresh token |

---

### Audits

| Method | Path | Description |
|---|---|---|
| `GET` | `/audits/index` | Retrieve all audit logs |
| `GET` | `/audits/view/{id}` | Retrieve audit log by ID (UUID) |

**Query params for `/index`:** `page`, `limit`, `search`, `routeId`, `httpMethod`, `action`, `pageName`, `userId`, `institutionId`, `status`, `xRequestId`, `userIp`, `startDate`, `endDate`

---

### User Roles

| Method | Path | Description |
|---|---|---|
| `GET` | `/user-roles/index` | Retrieve all user roles |
| `GET` | `/user-roles/view/{id}` | Retrieve user role by ID |
| `POST` | `/user-roles/add` | Create a new user role |
| `PUT` | `/user-roles/update/{id}` | Update a user role |
