# REST API with Spring Boot and Angular

![Build](https://github.com/loiane/crud-angular-spring/actions/workflows/build.yml/badge.svg?branch=main)

CRUD Angular + Spring demonstrating Has-Many relationship, with tests.

This API is to showcase, especially for beginners, what a basic CRUD API that's close to being Production-ready looks like.

## 💻 Tecnologies

- Java 21
- Spring Boot 3 (Spring 6)
- Maven
- JPA + Hibernate
- MySQL
- JUnit 5 + Mockito (back-end tests)
- Angular v19
- Angular Material
- Karma + Jasmine (front-end tests)

## ⌨️ Editor / IDE

- Visual Studio Code
- Java Extensions [link](https://marketplace.visualstudio.com/items?itemName=loiane.java-spring-extension-pack)
- Angular Extensions [link](https://marketplace.visualstudio.com/items?itemName=loiane.angular-extension-pack)

## Some functionalities available in the API

- ✅ Java model class with validation
- ✅ JPA repository
- ✅ JPA Pagination
- ✅ MySQL database (you can use any database of your preference)
- ✅ Controller, Service, and Repository layers
- ✅ Has-Many relationships (Course-Lessons)
- ✅ Java 17 Records as DTO (Data Transfer Object)
- ✅ Hibernate / Jakarta Validation
- ✅ Unit tests for all layers (repository, service, controller)
- ✅ Test coverage for tests
- ✅ Spring Docs - Swagger (https://springdoc.org/v2/)

### Not implemented (maybe in a future version)

- Security (Authorization and Authentication)
- Caching
- Data Compression
- Throttling e Rate-limiting
- Profiling the app
- Test Containers
- Docker Build

## Some functionalities available in the front end

- ✅ Angular Standalone components (Angular v16+)
- ✅ Angular Material components
- ✅ List of all courses with pagination
- ✅ Form to update/create courses with lessons (has-many - FormArray)
- ✅ View only screen
- ✅ TypedForms (Angular v14+)
- ✅ Presentational x Smart Components
- 🚧 Unit and Integration tests for components, services, pipes, guards

## Screenshots

Main Page with Pagination

<p align="center">
  <img src="./docs/main.jpeg" alt="Main Page" width="100%">
</p>

Form with One to Many (Course-Lessons)

<p align="center">
  <img src="./docs/form.jpeg" alt="Form Page" width="100%">
</p>

View Page with YouTube Player

<p align="center">
  <img src="./docs/view.jpeg" alt="View Page" width="100%">
</p>

## ❗️Executing the code locally

### Executing the back-end

You need to have Java and Maven installed and configured locally.

#### Database Credentials Configuration

The application uses environment variables for database credentials to avoid storing sensitive information in the repository. You must set the following environment variables before running the application with the `dev` or `prod` profiles:

| Environment Variable | Description | Required |
|---------------------|-------------|----------|
| `SPRING_DATASOURCE_PASSWORD` | Database password | Yes (for dev/prod profiles) |
| `SPRING_DATASOURCE_USERNAME` | Database username | No (defaults to `root` in dev profile) |
| `MYSQL_HOST` | MySQL host address | No (defaults to `localhost`) |

**Setting environment variables:**

On Linux/macOS:
```bash
export SPRING_DATASOURCE_PASSWORD=your_password
export SPRING_DATASOURCE_USERNAME=your_username
```

On Windows (Command Prompt):
```cmd
set SPRING_DATASOURCE_PASSWORD=your_password
set SPRING_DATASOURCE_USERNAME=your_username
```

On Windows (PowerShell):
```powershell
$env:SPRING_DATASOURCE_PASSWORD="your_password"
$env:SPRING_DATASOURCE_USERNAME="your_username"
```

Alternatively, you can pass them directly when running the application:
```bash
SPRING_DATASOURCE_PASSWORD=your_password mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

> **Note**: The `test` profile uses an H2 in-memory database and does not require these environment variables.

Open the `crud-spring` project in your favorite IDE as a Maven project and execute it as Spring Boot application.

### Executing the front-end

You need to have Node.js / NPM installed locally.

1. Install all the required dependencies:

```
npm install
```

2. Execute the project:

```
npm run start
```

This command will run the Angular project with a proxy to the Java server, without requiring CORS.

Open your browser and access **http://localhost:4200** (Angular default port).

#### Upgrading Angular

```
ng update
```

Then

```
ng update @angular/cli @angular/core @angular/cdk @angular/material @angular/youtube-player --force
```
