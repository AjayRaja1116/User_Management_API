
# User Management API

A RESTful User Management API built using **Java, Spring Boot, Spring Data JPA, and MySQL**. This project supports user CRUD operations, search, filtering, pagination, sorting, and validation.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Swagger UI
- REST API

## Features

- Create a new user
- Retrieve all users
- Retrieve user by ID
- Update user details
- Delete user
- Search users by name
- Search users by email
- Filter users by age range
- Pagination and sorting
- Email uniqueness validation
- Input validation and exception handling

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users` | Create user |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| PUT | `/api/users/{id}` | Update user |
| DELETE | `/api/users/{id}` | Delete user |
| GET | `/api/users/page` | Pagination and sorting |
| GET | `/api/users/search?name=Ajay` | Search by name |
| GET | `/api/users/search/email?email=ajay@gmail.com` | Search by email |
| GET | `/api/users/filter/age?minAge=18&maxAge=25` | Filter by age |

## Run the Project

1. Clone the repository.
2. Configure MySQL database credentials in `application.properties`.
3. Open the project folder in VS Code.
4. Run:

```powershell
.\mvnw.cmd clean compile
.\mvnw.cmd spring-boot:run
```

## Swagger Documentation

Open the following URL after starting the application:

http://localhost:8080/swagger-ui/index.html

## Author

Ajay R
