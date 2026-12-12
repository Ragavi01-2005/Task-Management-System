# TaskFlow – Task Management System

A multi-user task management web application developed using **Java, Spring Boot, MySQL, and Thymeleaf**. It helps users organize, manage, and track their daily tasks through a personalized dashboard.

## 🚀 Features

- **User Authentication:** Login system for multiple users.
- **Personalized Dashboard:** Each user can view their own tasks and task statistics.
- **Create Tasks:** Add new tasks with titles and descriptions.
- **Update Tasks:** Edit existing task details.
- **Delete Tasks:** Remove tasks when they are no longer needed.
- **Task Completion:** Mark tasks as completed or pending.
- **Task Search:** Search for tasks easily.
- **Task Statistics:** View total, completed, and pending tasks.
- **Session Management:** Maintain user login sessions and restrict access to individual tasks.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development |
| Spring Data JPA | Database operations |
| MySQL | Database management |
| Thymeleaf | Dynamic web pages |
| HTML | Page structure |
| CSS | Page styling |
| JavaScript | Frontend interactions |
| Maven | Dependency management |

## 🏗️ Project Architecture

The application follows a layered architecture:

1. **Controller Layer:** Handles user requests and application navigation.
2. **Service Layer:** Contains application business logic.
3. **Repository Layer:** Performs database operations using Spring Data JPA.
4. **Entity Layer:** Defines User and Task database entities.
5. **View Layer:** Displays the user interface using Thymeleaf templates.

## 📂 Project Structure

```text
Task-Management-System/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/Task/Management/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── TaskManagementApplication.java
│   │   │
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── login.html
│   │       │   ├── index.html
│   │       │   └── edit.html
│   │       └── application.properties
│   │
│   └── test/
│
├── .mvn/
├── .gitignore
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## ⚙️ Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/Ragavi01-2005/Task-Management-System.git
```

### 2. Open the Project

Open the cloned project in IntelliJ IDEA, Eclipse, or another Java IDE.

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE task_management_db;
```

### 4. Configure Database Credentials

Update `src/main/resources/application.properties`:

```properties
spring.application.name=Task-Management

spring.datasource.url=jdbc:mysql://localhost:3306/task_management_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.thymeleaf.cache=false
```

Set your MySQL password as an environment variable named `DB_PASSWORD`.

### 5. Run the Application

For Windows:

```bash
mvnw.cmd spring-boot:run
```

For Linux/macOS:

```bash
./mvnw spring-boot:run
```

### 6. Access the Application

Open your browser and visit:

```text
http://localhost:8080/login
```

## 🗄️ Database Design

The application uses two main entities:

**User**
- User ID
- Password
- Name
- Email

**Task**
- Task ID
- Title
- Description
- Completion Status
- User ID (Foreign Key)

Each task is associated with a specific user, ensuring that users can manage and access their own tasks.

## 🔮 Future Enhancements

- Password encryption and improved authentication security.
- Task deadlines and priority levels.
- Email notifications and reminders.
- Cloud deployment.
- REST API integration.

