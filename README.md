# Smart Food Ordering System

## Project Description

Smart Food Ordering System is a simple Spring Boot application developed to understand the basics of Spring Core and Dependency Injection.

The application provides details of vegetarian and non-vegetarian food items through REST APIs. It uses different service implementations to manage food details and demonstrates how Spring manages objects and their dependencies.

The main purpose of this project is to get practical experience with Spring annotations such as `@Component`, `@Autowired`, `@Primary`, `@Qualifier`, `@Lazy`, and `@ComponentScan`.

## Features

- Display default food details.
- View vegetarian food items.
- View non-vegetarian food items.
- Get food recommendations.
- REST APIs using Spring WebMVC.
- Dependency Injection using Spring annotations.

## Technologies Used

- Java 17
- Spring Boot 4.2.0
- Spring Core
- Spring WebMVC
- Maven
- IntelliJ IDEA

## Build Tools

- **Maven:** Used to manage project dependencies and build the application.
- **JDK 17:** Used for Java development.
- **IntelliJ IDEA:** Used as the development environment.
- **Spring Initializr:** Used to generate the initial Maven project structure.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/food/default` | Displays default food details |
| GET | `/food/veg` | Displays vegetarian food details |
| GET | `/food/nonveg` | Displays non-vegetarian food details |
| GET | `/food/recommendation` | Displays recommended food details |

## How to Run the Project

1. Clone or download the project.
2. Open the project in IntelliJ IDEA.
3. Allow Maven to download the required dependencies.
4. Open `SmartFoodOrderingApplication.java`.
5. Run the main method.
6. Open a browser and test the API endpoints using `http://localhost:8080`.

## Example API Response

```json
{
  "foodType": "Vegetarian",
  "foodName": "Paneer Butter Masala",
  "price": 220,
  "availability": "Available"
}
```

## Project Purpose

This project was developed as part of a Spring Boot assignment to practice Spring Core concepts, bean management, dependency injection, and REST API development.
