# To-Do Application

A To-Do Management Application built with **Java, Spring Boot, Thymeleaf, Spring Data JPA, and MySQL**.

## Overview

This project is a web-based To-Do application that allows users to manage their daily tasks.

It includes a web interface built with Thymeleaf and a REST API for managing todo items.

## Technologies Used

**Backend**
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Maven

**Frontend**
- Thymeleaf
- HTML
- CSS

**Database**
- MySQL

## Features

- View all todo tasks
- Create new tasks
- Edit existing tasks
- Delete tasks
- Mark tasks as completed or incomplete
- Filter tasks by completion status
- REST API support

## Project Structure

```text
todo/
├── src/
│   ├── main/
│   │   ├── java/org/example/todo/
│   │   │   ├── controllers/
│   │   │   │   ├── ApiController.java
│   │   │   │   └── TodoController.java
│   │   │   ├── models/
│   │   │   │   └── Todo.java
│   │   │   ├── pojos/
│   │   │   │   └── TodoPojo.java
│   │   │   ├── repositories/
│   │   │   │   └── TodoRepo.java
│   │   │   ├── services/
│   │   │   │   └── TodoService.java
│   │   │   └── TodoApplication.java
│   │   └── resources/
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
├── .gitignore
├── pom.xml
└── README.md
```

## Requirements

- Java JDK 27 (as configured in the Maven project)
- MySQL Server
- Maven

## Installation & Setup

### 1. Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
```

```bash
cd todo
```

### 2. Create MySQL Database

Open MySQL and execute:

```sql
CREATE DATABASE todo_db;
```

### 3. Configure Environment Variable

Set your MySQL password as an environment variable:

```text
DB_PASSWORD=your_mysql_password
```

The application reads this variable through `application.properties`.

```properties
spring.application.name=todo
spring.datasource.url=jdbc:mysql://localhost:3306/todo_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
```

**Important:** Do not upload your `.env` file or database password to GitHub.

### 4. Run the Application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

On macOS / Linux:

```bash
./mvnw spring-boot:run
```

### 5. Open the Application

```text
http://localhost:8080/todos
```

## REST API Endpoints

Base URL:

```text
http://localhost:8080/todo
```

| Method | Endpoint | Description |
|---|---|---|
| GET | `/todo` | Get all tasks |
| POST | `/todo?title=Task` | Create a task |
| PATCH | `/todo/{id}?title=NewTitle` | Update a task |
| DELETE | `/todo/{id}` | Delete a task |
| GET | `/todo/toggle/{id}` | Toggle task completion |
| GET | `/todo/filter/{completed}` | Filter tasks |

### Example API Requests

Get all tasks:

```http
GET /todo
```

Create a task:

```http
POST /todo?title=Learn Spring Boot
```

Update a task:

```http
PATCH /todo/1?title=Learn Java
```

Delete a task:

```http
DELETE /todo/1
```

## Database Model

### Todo

| Field | Type | Description |
|---|---|---|
| id | Long | Primary key |
| title | String | Task title |
| completed | boolean | Task completion status |

## Future Improvements

- Add user authentication
- Add task deadlines
- Add task priorities
- Improve API validation and error handling
- Add unit and integration tests
- Deploy the application online

## Author

Developed as a Java Spring Boot learning project.

---

**Note:** This project uses a local MySQL database. Configure your own database before running the application.
