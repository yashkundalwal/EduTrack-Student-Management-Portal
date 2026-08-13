# EduTrack — Student Management Portal

EduTrack is a **Spring Boot backend application** for managing batch information through RESTful APIs. The project uses **MongoDB** for data persistence and follows a layered architecture separating controllers, services, repositories, and entities.

## Features

* Create batch entries
* Retrieve all batch entries
* Retrieve a batch by ID
* Update batch information
* Delete batch entries
* RESTful API architecture
* MongoDB database integration
* Layered backend architecture
* HTTP status-based response handling
* Application health-check endpoint

## Tech Stack

* **Language:** Java
* **Framework:** Spring Boot
* **Database:** MongoDB
* **Data Access:** Spring Data MongoDB
* **Build Tool:** Maven
* **API:** REST
* **Libraries:** Lombok
* **Development:** IntelliJ IDEA / VS Code

## Architecture

```text
                    Client
                      │
                      ▼
              ┌───────────────┐
              │   Controller  │
              │               │
              │ BatchEntry    │
              │ HealthCheck   │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │    Service    │
              │               │
              │ BatchEntry    │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │  Repository   │
              │               │
              │ BatchEntry    │
              └───────┬───────┘
                      │
                      ▼
              ┌───────────────┐
              │    Entity     │
              │  BatchEntry   │
              └───────┬───────┘
                      │
                      ▼
                  MongoDB
```

## Project Structure

```text
src/main/java/com/marvellous/MarvellousPortal
│
├── Entity
│   └── BatchEntry.java
│
├── Repository
│   └── BatchEntryRepository.java
│
├── controller
│   ├── BatchEntryController.java
│   └── HealthCheck.java
│
├── service
│   └── BatchEntryService.java
│
└── MarvellousPortalApplication.java
```

## Data Model

The application uses a `BatchEntry` entity mapped to the MongoDB `BatchDetails` collection.

| Field  | Type   | Description                     |
| ------ | ------ | ------------------------------- |
| `id`   | String | Unique identifier for the batch |
| `name` | String | Name of the batch               |
| `fees` | int    | Fee associated with the batch   |

Lombok `@Getter` and `@Setter` annotations are used to reduce boilerplate code.

## API Reference

The backend exposes RESTful endpoints under the `/batches` route.

| Method   | Endpoint          | Description                  |
| -------- | ----------------- | ---------------------------- |
| `GET`    | `/batches`        | Retrieve all batch entries   |
| `POST`   | `/batches`        | Create batch entries         |
| `GET`    | `/batches/{myId}` | Retrieve a batch entry by ID |
| `PUT`    | `/batches/{myId}` | Update a batch entry         |
| `DELETE` | `/batches/{myId}` | Delete a batch entry         |

### HTTP Response Handling

The controller uses standard HTTP status codes to communicate request results:

* `200 OK` — Successful retrieval/update
* `201 CREATED` — Batch successfully created
* `204 NO_CONTENT` — Batch successfully deleted
* `400 BAD_REQUEST` — Invalid request
* `404 NOT_FOUND` — Batch entry not found

## Getting Started

### Prerequisites

Make sure the following are installed:

* Java
* Maven
* MongoDB
* Git

### Clone the Repository

```bash
git clone https://github.com/yashkundalwal/EduTrack-Student-Management-Portal.git

cd EduTrack-Student-Management-Portal
```

### Build the Project

On Windows:

```bash
mvnw.cmd clean install
```

On Linux/macOS:

```bash
./mvnw clean install
```

### Run the Application

On Windows:

```bash
mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

Make sure MongoDB is running and the application's MongoDB configuration is correctly configured before starting the application.

## What I Learned

Through this project, I gained practical experience with:

* Spring Boot application development
* REST API design
* Layered backend architecture
* MongoDB integration
* Spring Data repositories
* Service-layer implementation
* CRUD operations
* HTTP response handling
* Maven-based Java development

## Future Improvements

* Add Spring Security authentication and authorization
* Add request validation
* Implement centralized exception handling
* Add Swagger/OpenAPI documentation
* Add pagination and filtering
* Add automated unit and integration tests
* Dockerize the application
* Develop a frontend interface

## Author

**Yash Kundalwal**

B.Tech in Artificial Intelligence & Data Science
Vishwakarma Institute of Information Technology, Pune

[GitHub](https://github.com/yashkundalwal) • [LinkedIn](https://linkedin.com/in/yash-kundalwal)
