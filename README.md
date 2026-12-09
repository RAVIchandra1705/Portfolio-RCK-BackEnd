# RCK Portfolio — Backend API

A RESTful backend service built with **Java Spring Boot** and **MySQL** powering the [RCK Portfolio Frontend](https://github.com/RAVIchandra1705/Portfolio-RCK-Frontend). Provides public endpoints for showcasing portfolio projects and certifications, a contact inquiry workflow, and **JWT-secured Admin APIs** for dynamic content management.

---

## ✨ Key Features

- **JWT-Based Admin Authentication:** Stateless authentication and role-protected endpoints securing all create, update, and delete operations (`DashBoardSection`).
- **Dynamic Portfolio CRUD APIs:** Full lifecycle management for portfolio projects, certifications, and profile metadata persisted in MySQL via Spring Data JPA / Hibernate.
- **Contact Inquiry Handling:** Public endpoint accepting visitor messages from the frontend contact form.
- **Environment-Driven Configuration:** Externalized database credentials, JWT secrets, and CORS origins using Spring Boot property placeholders (`${...}`) for seamless local-to-cloud deployment.
- **Production CORS Policy:** Configured Cross-Origin Resource Sharing restricting mutating requests to trusted frontend origins.

---

## 🛠️ Tech Stack

- **Language:** Java (17+)
- **Framework:** Spring Boot (Spring Web, Spring Security, Spring Data JPA)
- **Database:** MySQL 8+
- **Authentication:** JSON Web Tokens (JWT)
- **Build Tool:** Maven (`pom.xml`) / Gradle
- **Frontend Pairing:** [Portfolio-RCK-Frontend](https://github.com/RAVIchandra1705/Portfolio-RCK-Frontend) (React + Vite)

---

## 📁 Project Structure

```text
PortfolioRckBackend/
├── src/
│   ├── main/
│   │   ├── java/com/rck/portfolio/   # Controllers, Services, Repositories, Entities, Security/JWT
│   │   └── resources/
│   │       └── application.properties # Environment-mapped Spring Boot configuration
│   └── test/                         # Unit and integration tests
├── .env.example                      # Environment variable template
├── .gitignore                        # Excludes .env, target/, build/, and IDE files
└── pom.xml                           # Maven dependencies and build configuration
