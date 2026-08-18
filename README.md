# 🛠️ Spring Boot Data Validation Project

This project demonstrates input validation and global exception handling mechanisms in a Spring Boot REST API using standard Jakarta Validation constraints and Clean Architecture principles.

## 🏗️ Architecture & Data Validation Specs

The application enforces a strict separation between Persistence Entities and Data Transfer Objects (DTOs) to secure domain models and validate incoming payloads at the controller layer:

* **ProductDTO (`com.example.task2validation.dto`):** Acts as the request payload contract. Uses `@NotBlank`, `@Size(min = 3, max = 50)`, `@NotNull`, and `@DecimalMin("0.01")` annotations to reject invalid inputs before reaching business logic.
* **Product Entity (`com.example.task2validation.entity`):** Maps directly to the underlying `products` database table via JPA annotations (`@Entity`, `@Table`, `@Id`, `@GeneratedValue`).
* **Lombok Integration:** Reduces boilerplate code across data structures via `@Getter` and `@Setter`.

## 🛠️ Tech Stack
* **Language:** Java
* **Framework:** Spring Boot, Spring Data JPA
* **Validation:** Jakarta Bean Validation
* **Utilities:** Lombok
