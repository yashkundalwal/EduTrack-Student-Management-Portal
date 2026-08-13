# EduTrack — Student Management Portal

EduTrack is a backend application for managing **students and batches** through RESTful APIs. It is built using **Java, Spring Boot, and MongoDB**, with a modular architecture designed for maintainability and scalability.

## Features

* Student management
* Batch management
* RESTful API architecture
* MongoDB database integration
* Spring Data repository support
* Modular backend architecture
* CRUD-based data operations

## Tech Stack

* **Language:** Java
* **Framework:** Spring Boot
* **Database:** MongoDB
* **Data Access:** Spring Data MongoDB
* **Build Tool:** Maven
* **API:** REST
* **Development:** IntelliJ IDEA / VS Code

## Project Structure

```text
EduTrack-Student-Management-Portal
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── ...
│   │   └── resources
│   │
│   └── test
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/yashkundalwal/EduTrack-Student-Management-Portal.git
cd EduTrack-Student-Management-Portal
```

### 2. Configure MongoDB

Make sure MongoDB is running locally and configure the database connection in the application's configuration file.

### 3. Build the project

```bash
./mvnw clean install
```

On Windows:

```bash
mvnw.cmd clean install
```

### 4. Run the application

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

## API

The application exposes RESTful endpoints for managing student and batch information.

> API endpoints can be documented here as the project evolves.

## Learning Outcomes

Through this project, I worked with:

* Spring Boot application architecture
* REST API development
* MongoDB integration
* Spring Data repositories
* Backend application design
* CRUD operations
* Maven-based Java projects

## Future Improvements

* Authentication and authorization using Spring Security
* API documentation with Swagger/OpenAPI
* Input validation and centralized exception handling
* Pagination and filtering
* Docker support
* Frontend integration

## Author

**Yash Kundalwal**

B.Tech — Artificial Intelligence & Data Science
Vishwakarma Institute of Information Technology, Pune

[GitHub](https://github.com/yashkundalwal) • [LinkedIn](https://linkedin.com/in/yash-kundalwal)
