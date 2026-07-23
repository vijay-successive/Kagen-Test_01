# Java API Testing Boilerplate

![Java 17](https://img.shields.io/badge/Java-17+-orange.svg)
![Maven](https://img.shields.io/badge/Maven-3.8%2B-blue.svg)
![REST Assured](https://img.shields.io/badge/REST%20Assured-5.4.0-green.svg)
![JUnit 5](https://img.shields.io/badge/JUnit%205-5.10.2-brightgreen.svg)
![Allure](https://img.shields.io/badge/Allure-2.25.0-ff69b4.svg)

A production-ready Java API testing boilerplate providing a clean, extensible foundation for REST API test automation. This project includes multi-environment configuration, reusable base classes and utilities, sample tests demonstrating common API testing patterns, and Allure HTML reporting integration.

Clone, configure your API endpoint, and run `mvn test` immediately — no additional scaffolding required.

---

## Prerequisites

Before running tests, ensure you have the following installed on your machine:

- **Java 17 or higher**
  - Verify installation: `java -version`
  - Download from: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html (or use OpenJDK)

- **Maven 3.8 or higher**
  - Verify installation: `mvn -version`
  - Download from: https://maven.apache.org/download.cgi

- **Internet Access**
  - Tests require access to external APIs; default development target is `https://jsonplaceholder.typicode.com`
  - Verify connectivity: `curl -I https://jsonplaceholder.typicode.com` (expect HTTP 200)

---

## Getting Started

### 1. Clone the Project

```bash
git clone <repository-url>
cd java-api-testing-boilerplate
```

### 2. Verify Maven Setup

```bash
mvn clean
```

This cleans any previous build artifacts and downloads dependencies.

### 3. Run Tests

```bash
mvn test
```

All tests will execute against the default `dev` environment (base URL: `https://jsonplaceholder.typicode.com`).

---

## Running Tests

### Run All Tests

```bash
mvn test
```

Executes all test classes and methods discovered under `src/test/java/com/apitesting/tests/`.

### Run Against Different Environments

```bash
# Run against staging environment
mvn test -Denv=staging

# Run against production environment
mvn test -Denv=prod
```

The `-Denv` flag switches which properties file is loaded (see [Environment Configuration](#environment-configuration) below).

### Run a Specific Test Class

```bash
# Run only UserApiTest
mvn test -Dtest=UserApiTest

# Run only HealthCheckTest
mvn test -Dtest=HealthCheckTest
```

### Run a Specific Test Method

```bash
# Run a single test method
mvn test -Dtest=UserApiTest#getUsers_returns200
```

### Combine Options

```bash
# Run UserApiTest against staging environment
mvn test -Denv=staging -Dtest=UserApiTest

# Run HealthCheckTest against production environment
mvn test -Denv=prod -Dtest=HealthCheckTest
```

### Useful Maven Options

- `-X` or `--debug`: Print debug logging (verbose output for troubleshooting)
- `-q` or `--quiet`: Quiet output (only errors are displayed)
- `-DskipTests`: Compile but skip test execution

---

## Environment Configuration

### Understanding the `-Denv` Flag

The boilerplate supports multiple environments (dev, staging, prod) via the `-Denv` system property. When you run:

```bash
mvn test -Denv=staging
```

Maven passes the `staging` value to the JVM, and `ConfigLoader` uses it to load the correct properties file:

```
-Denv=dev        →  src/test/resources/config-dev.properties
-Denv=staging    →  src/test/resources/config-staging.properties
-Denv=prod       →  src/test/resources/config-prod.properties
```

If no `-Denv` is specified, it defaults to `dev`.

### Configuration Files

Three environment-specific properties files exist under `src/test/resources/`:

#### `config-dev.properties`
```properties
base.url=https://jsonplaceholder.typicode.com
api.key=
auth.token=
timeout.connect=5000
timeout.read=10000
```

#### `config-staging.properties`
```properties
base.url=https://staging-api.example.com
api.key=
auth.token=
timeout.connect=5000
timeout.read=10000
```

#### `config-prod.properties`
```properties
base.url=https://api.example.com
api.key=
auth.token=
timeout.connect=5000
timeout.read=10000
```

### Property Keys Explained

| Key | Purpose | Example |
|-----|---------|---------|
| `base.url` | Base URL of the API under test | `https://jsonplaceholder.typicode.com` |
| `api.key` | API key (if required by the service) | `sk_live_xyz123...` (leave blank if unused) |
| `auth.token` | Bearer token for authentication | `eyJhbGciOiJIUzI1NiIs...` (leave blank if unused) |
| `timeout.connect` | HTTP connection timeout in milliseconds | `5000` (5 seconds) |
| `timeout.read` | HTTP read timeout in milliseconds | `10000` (10 seconds) |

### Configuring Your Own Environment

1. Update the `base.url` property in the desired config file to point to your API
2. Add or modify environment-specific values (tokens, keys, timeouts) as needed
3. Run tests with the corresponding `-Denv` flag

Example:

```bash
# Update config-staging.properties with your staging API URL, then:
mvn test -Denv=staging
```

---

## Project Structure

```
java-api-testing-boilerplate/
├── pom.xml                                    # Maven project configuration
├── .gitignore                                 # Git ignore rules
├── README.md                                  # This file
└── src/
    └── test/
        ├── java/
        │   └── com/apitesting/
        │       ├── base/
        │       │   └── BaseTest.java           # Abstract base class for all test classes
        │       ├── config/
        │       │   └── ConfigLoader.java       # Environment configuration loader
        │       ├── models/
        │       │   └── User.java               # POJO model for User resources
        │       ├── utils/
        │       │   ├── RequestBuilder.java     # Fluent API for building REST requests
        │       │   └── ResponseValidator.java  # Fluent API for validating responses
        │       └── tests/
        │           ├── HealthCheckTest.java    # Service liveness check tests
        │           ├── UserApiTest.java        # REST API CRUD operation tests
        │           ├── ConfigLoaderTest.java   # Unit tests for ConfigLoader
        │           ├── RequestBuilderTest.java # Unit tests for RequestBuilder
        │           └── ResponseValidatorTest.java # Unit tests for ResponseValidator
        └── resources/
            ├── allure.properties               # Allure report configuration
            ├── config-dev.properties           # Development environment config
            ├── config-staging.properties       # Staging environment config
            └── config-prod.properties          # Production environment config
```

### Directory Descriptions

| Directory | Purpose |
|-----------|---------|
| `src/test/java/com/apitesting/base/` | Abstract test base class with shared setup (REST Assured configuration, base URI, logging) |
| `src/test/java/com/apitesting/config/` | Configuration management — reads environment-specific properties files |
| `src/test/java/com/apitesting/models/` | POJO classes for JSON serialization/deserialization (User, Post, etc.) |
| `src/test/java/com/apitesting/utils/` | Reusable utilities for building requests and validating responses |
| `src/test/java/com/apitesting/tests/` | Actual test classes extending `BaseTest` |
| `src/test/resources/` | Static resource files (properties, Allure config) |

---

## Adding Tests

### Creating a New Test Class

All test classes must extend `BaseTest` to inherit the shared `requestSpec` configuration:

```java
package com.apitesting.tests;

import com.apitesting.base.BaseTest;
import com.apitesting.utils.ResponseValidator;
import io.restassured.RestAssured;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("My Custom API Tests")
class MyApiTest extends BaseTest {

    @Test
    @DisplayName("GET /endpoint returns 200")
    void testGetEndpoint() {
        var response = RestAssured.given(requestSpec)
                .when()
                .get("/endpoint")
                .then()
                .extract()
                .response();

        new ResponseValidator(response)
                .hasStatusCode(200);
    }
}
```

### Using RequestBuilder

The `RequestBuilder` utility provides a fluent API for customizing requests with headers, tokens, and other options:

```java
@Test
@DisplayName("POST with bearer token")
void testPostWithAuth() {
    var spec = new RequestBuilder(requestSpec)
            .withBearerToken("your-token-here")
            .withHeader("X-Custom-Header", "value")
            .build();

    var response = RestAssured.given(spec)
            .body("{\"key\": \"value\"}")
            .when()
            .post("/users")
            .then()
            .extract()
            .response();

    new ResponseValidator(response)
            .hasStatusCode(201)
            .hasField("id", 1);
}
```

### Using ResponseValidator

The `ResponseValidator` utility provides chainable assertion methods for validating responses:

```java
@Test
@DisplayName("Response validation examples")
void testResponseValidation() {
    var response = RestAssured.given(requestSpec)
            .when()
            .get("/users/1")
            .then()
            .extract()
            .response();

    new ResponseValidator(response)
            .hasStatusCode(200)
            .hasField("id", 1)
            .hasField("name", "Leanne Graham")
            .bodyContains("email");
}
```

### Deserializing to Models

REST Assured can deserialize JSON responses directly to POJO models:

```java
@Test
@DisplayName("Deserialize response to User model")
void testDeserializeToModel() {
    var response = RestAssured.given(requestSpec)
            .when()
            .get("/users/1")
            .then()
            .extract()
            .response();

    User user = new ResponseValidator(response)
            .hasStatusCode(200)
            .as(User.class);

    // Now you can assert on the User object
    assert user.getName() != null;
    assert user.getId() == 1;
}
```

### Test Naming Convention

Use descriptive names for test methods and include `@DisplayName` annotations:

```java
@Test
@DisplayName("POST /users creates new user and returns 201")
void createUser_returns201() {
    // Test implementation
}

@Test
@DisplayName("DELETE /users/{id} removes user and returns 200")
void deleteUser_returns200() {
    // Test implementation
}
```

### Best Practices

1. **Extend BaseTest** — ensures all test classes have access to the shared `requestSpec`
2. **Use @DisplayName** — makes test reports more readable
3. **Use RequestBuilder for customization** — for bearer tokens, custom headers, etc.
4. **Use ResponseValidator for assertions** — chainable assertions with better error messages
5. **One assertion per @Test method** (ideally) — or group related assertions together
6. **Load configuration from ConfigLoader** — never hardcode URLs or credentials:
   ```java
   ConfigLoader config = ConfigLoader.getInstance();
   String baseUrl = config.getBaseUrl();
   String token = config.get("auth.token");
   ```

---

## Reporting

### Generate Allure Report (Live Server)

```bash
mvn test
mvn allure:serve
```

This:
1. Runs all tests (collecting results in `target/allure-results/`)
2. Starts a local web server (on a randomly assigned port)
3. Automatically opens the Allure report in your default browser

The report includes:
- Test pass/fail status
- Test execution duration
- Test history over time
- Detailed logs and request/response data for each test
- Test groupings by class and display name

### Generate Static Allure Report (HTML)

```bash
mvn test
mvn allure:report
```

This generates a static HTML report in `target/site/allure-maven-plugin/index.html`.

**Note:** You must manually open this file in a browser (unlike `mvn allure:serve`, which opens it automatically).

```bash
# On macOS
open target/site/allure-maven-plugin/index.html

# On Linux
xdg-open target/site/allure-maven-plugin/index.html

# On Windows
start target/site/allure-maven-plugin/index.html
```

### Report Storage Locations

| Location | Purpose |
|----------|---------|
| `target/allure-results/` | Raw Allure test result JSON files (generated after `mvn test`) |
| `target/surefire-reports/` | Maven Surefire XML reports (generated after `mvn test`) |
| `target/site/allure-maven-plugin/` | Static Allure HTML report (generated after `mvn allure:report`) |

### Viewing Test Logs in Reports

All test logs and request/response data are automatically captured by Allure:

1. Run tests with `mvn test`
2. Open the Allure report with `mvn allure:serve`
3. Click on a test result to see detailed logs, including:
   - HTTP request method, URL, headers, and body
   - HTTP response status, headers, and body
   - Test duration and failure reason (if failed)

---

## Summary of Common Commands

| Task | Command |
|------|---------|
| Run all tests | `mvn test` |
| Run tests in staging | `mvn test -Denv=staging` |
| Run specific test class | `mvn test -Dtest=UserApiTest` |
| Run specific test method | `mvn test -Dtest=UserApiTest#testName` |
| Generate & view report | `mvn test && mvn allure:serve` |
| Generate static report | `mvn test && mvn allure:report` |
| Clean build artifacts | `mvn clean` |
| Compile without running tests | `mvn clean test-compile` |
| Rebuild everything | `mvn clean install` |

---

## Troubleshooting

### Test Fails with "Config file not found"

**Problem:** `RuntimeException: Config file not found: config-staging.properties`

**Solution:** Ensure the properties file exists in `src/test/resources/` for the environment you specified.

### Tests Fail with "base.url must not be blank"

**Problem:** `IllegalArgumentException: base.url must not be blank`

**Solution:** Check the config file for the active environment and ensure `base.url=` has a valid value.

### Allure Report Not Generated

**Problem:** `target/allure-results/` directory is empty or missing

**Solution:** Ensure tests ran successfully first: `mvn test` should complete with exit code 0.

### AspectJ Weaver Error

**Problem:** `java.lang.InstrumentationException: Can't find javaagent jar`

**Solution:** Run `mvn clean test` to download the AspectJ weaver dependency before running tests.

### Connection Timeout to Default API

**Problem:** Tests hang or fail with timeout when running against `jsonplaceholder.typicode.com`

**Solution:** Check your internet connection or update `base.url` in the appropriate config file to a reachable API endpoint.

---

## Additional Resources

- [REST Assured Documentation](https://rest-assured.io/)
- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)
- [Allure Documentation](https://docs.qameta.io/allure/)
- [JSONPlaceholder API](https://jsonplaceholder.typicode.com/) (test API used by default)

---
