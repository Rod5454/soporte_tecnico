# Solicitudes de Soporte Técnico - API RESTful (Java Spring Boot)

## 📝 Descripción del Proyecto

Este proyecto es una API RESTful desarrollada con **Spring Boot 3** y **Java 21** para la **Gestión del Ciclo de Vida del Soporte Técnico**. El objetivo es reemplazar el registro manual de problemas, permitiendo registrar, consultar, actualizar y eliminar solicitudes, así como gestionar las entidades relacionadas (`Cliente` y `Tecnico`).

 Esta versión utiliza Spring Data JPA para la persistencia de datos, conectándose a una base de datos MySQL real.

---

## ⚙️ Arquitectura de Capas y Componentes

El proyecto sigue una arquitectura de capas profesional de **Diseño de Dominio**:

1.  **`model` (Entidades):** Define las entidades (`Solicitud`, `Cliente`, `Tecnico`) mapeadas a tablas de MySQL usando **`@Entity`**. Contiene las validaciones de entrada (`@NotBlank`, `@Min`).
2.  **`repository`:** Contiene las interfaces (`JpaRepository`) que gestionan la comunicación directa con MySQL (CRUD automático). Implementa consultas personalizadas como `findByEstado`.
3.  **`service`:** Contiene la **lógica de negocio**, coordina las transacciones de datos y gestiona las reglas.
4.  **`controller`:** Expone los **endpoints RESTful** y utiliza **Inyección de Dependencias (IoC)**.
5.  **`exception`:** Implementa el **Manejo Centralizado de Errores** (`@ControllerAdvice`) para respuestas claras (`400`, `404`).

---

## 🚀 Instalación y Ejecución

### Requisitos Previos

* **Java Development Kit (JDK) 21** o superior.
* **Apache Maven**.
* **Servidor MySQL** (activo).
* **Cliente REST** (Postman/cURL) para pruebas.

### Pasos para Configuración y Arranque

1.  **Crear la Base de Datos:** En MySQL Workbench o la consola, crea el *schema* vacío:
    ```sql
    CREATE DATABASE soporte_tecnico_db;
    ```
2.  **Configuración de Conexión:** Edita `src/main/resources/application.properties` con tu configuración de MySQL:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/soporte_tecnico_db
    spring.datasource.username=root
    spring.datasource.password=TU_PASSWORD 
    spring.jpa.hibernate.ddl-auto=update
    ```
3.  **Ejecutar la Aplicación:** Las tablas se crearán automáticamente al primer arranque.
    ```bash
    mvn spring-boot:run
    ```
    La API estará disponible en `http://localhost:8080`.

---

## 📌 Endpoints de la API

La ruta base para todas las peticiones es `/api/`.

### 1. Solicitudes (`/api/solicitudes`)

| Operación | Método | Ruta | Descripción | Códigos HTTP |
| :--- | :--- | :--- | :--- | :--- |
| **Registrar** | `POST` | `/api/solicitudes` | Crea una nueva solicitud. Requiere el ID de un Cliente existente. | **201 Created**, **400 Bad Request** |
| **Consultar Todas** | `GET` | `/api/solicitudes` | Lista todas las solicitudes. | **200 OK** |
| **Consultar Pendientes** | **`GET`** | **`/api/solicitudes/pendientes`** | Filtra y lista solo las solicitudes con estado "Pendiente". | **200 OK** |
| **Actualizar** | `PUT` | `/api/solicitudes/{id}` | Actualiza el estado, técnico, o prioridad. | **200 OK**, **404 Not Found** |
| **Eliminar** | `DELETE` | `/api/solicitudes/{id}` | Elimina una solicitud del registro. | **204 No Content**, **404 Not Found** |

### 2. Recursos Secundarios

| Recurso | Ruta | Métodos |
| :--- | :--- | :--- |
| **Clientes** | `/api/clientes` | `POST` y `GET` |
| **Técnicos** | `/api/tecnicos` | `POST` y `GET` |

---

## 📚 Documentación de la API (Swagger)

La documentación interactiva se genera automáticamente gracias a `springdoc-openapi`.

**URL de Acceso (Navegador):** `http://localhost:8080/swagger-ui/index.html`