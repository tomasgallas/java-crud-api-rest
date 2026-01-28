# API REST de Búsquedas de DAI con Java y Spring Boot

API RESTful para la gestión (CRUD) de entidades de "Búsqueda", desarrollada con Java y Spring Boot.

## Tecnologías Clave

*   **Backend:** Java 21, Spring Boot (Web MVC, Data JPA con Hibernate).
*   **Base de Datos:** PostgreSQL.
*   **Contenerización:** Docker (con Docker Compose).
*   **Build Tool:** Apache Maven.
*   **Variables de Entorno:** dotenv-java.

## Requisitos

*   JDK 21+
*   Apache Maven
*   Docker y Docker Compose

## Configuración y Ejecución

1.  **Clonar:** `git clone <URL-DE-TU-REPOSITORIO>`
2.  **Variables de Entorno:** Crea `.env` (basado en `.env.template`) con las credenciales de PostgreSQL.
3.  **Iniciar DB:** `docker-compose up -d` (PostgreSQL en `localhost:5433`).
4.  **Ejecutar App:** `./mvnw spring-boot:run` (API en `http://localhost:8080`).

