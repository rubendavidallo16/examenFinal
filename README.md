# Pokémon Backend API (Spring Boot + Supabase)

Este es un proyecto backend completo en **Java con Spring Boot 3.x** y **Spring Data JPA**, diseñado para un examen final de Programación Web. Utiliza **Supabase (PostgreSQL)** como base de datos y expone APIs REST para gestionar entrenadores y pokémons.

---

## 1. Requisitos previos

* **Java 17** o superior instalado.
* **Maven** (o usa el wrapper de Maven si compilas localmente).
* Una cuenta y un proyecto creado en **Supabase** (PostgreSQL).

---

## 2. Configuración de Base de Datos (Supabase)

Para conectar el backend con tu base de datos en Supabase, debes configurar las credenciales mediante variables de entorno o crear un archivo `.env` en tu sistema.

### Obtener Credenciales de Supabase
1. Ingresa a tu panel de control de [Supabase](https://supabase.com/).
2. Ve a **Project Settings** > **Database**.
3. Baja hasta la sección **Connection string** y selecciona la pestaña **URI** o **JDBC**.
4. Extrae los siguientes valores:
   * **Host**: El subdominio de la base de datos (ejemplo: `db.xxxxxx.supabase.co`).
   * **User**: Generalmente `postgres`.
   * **Password**: La contraseña que definiste al crear el proyecto en Supabase.

### Variables de Entorno requeridas
Crea las siguientes variables de entorno en tu sistema o configúralas en tu IDE (como IntelliJ o VS Code):

```bash
SUPABASE_HOST=tu_host_de_supabase
SUPABASE_USER=postgres
SUPABASE_PASSWORD=tu_contraseña_de_supabase
PORT=8080
```

> [!TIP]
> Tienes un archivo template [.env.example](file:///.env.example) en la raíz del proyecto para usar como referencia.

---

## 3. Inicialización de Tablas en Supabase

El archivo `application.properties` está configurado con:
```properties
spring.jpa.hibernate.ddl-auto=update
```
**Esto significa que no es necesario crear las tablas manualmente**. En cuanto ejecutes la aplicación con éxito y esta se conecte a Supabase por primera vez, Hibernate analizará las entidades JPA (`Entrenador` y `Pokemon`) y **creará automáticamente las tablas** `entrenador` y `pokemon` junto con sus relaciones en Supabase.

---

## 4. Ejecución del Proyecto

Para iniciar el servidor localmente, sitúate en la raíz del proyecto y ejecuta el siguiente comando:

```bash
mvn spring-boot:run
```

El backend levantará en el puerto `8080` (o el especificado en `PORT`).

---

## 5. Documentación de API (Swagger UI)

Una vez que el servidor esté en marcha, puedes acceder a la interfaz interactiva de Swagger UI para probar los endpoints en:

👉 [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## 6. Endpoints Disponibles

### POST `/entrenador/registro`
* **Descripción**: Registra un nuevo entrenador con contraseña encriptada (BCrypt).
* **Parámetros de Query**: `nombre`, `email`, `password`
* **Response (201 Created)**:
  ```json
  {
    "id": "a76b8893-b6d4-4f01-9b16-e5c94fb2193d",
    "nombre": "Ash Ketchum",
    "email": "ash.ketchum@kanto.com"
  }
  ```

### POST `/entrenador/login`
* **Descripción**: Inicia sesión validando credenciales contra Supabase.
* **Body (JSON)**:
  ```json
  {
    "email": "ash.ketchum@kanto.com",
    "password": "pika123"
  }
  ```
* **Response (200 OK)**:
  ```json
  {
    "id": "a76b8893-b6d4-4f01-9b16-e5c94fb2193d",
    "nombre": "Ash Ketchum",
    "email": "ash.ketchum@kanto.com"
  }
  ```
* **Response (401 Unauthorized)**:
  ```json
  {
    "timestamp": "2026-06-19T10:45:00",
    "status": 401,
    "error": "Unauthorized",
    "mensaje": "Credenciales incorrectas",
    "path": "/entrenador/login"
  }
  ```

### POST `/pokemons`
* **Descripción**: Registra un nuevo Pokémon.
* **Body (JSON)**:
  ```json
  {
    "nombre": "Charmander",
    "tipo": "Fuego",
    "nivel": 5,
    "entrenadorId": null
  }
  ```
* **Response (201 Created)**:
  ```json
  {
    "id": "3c988b0a-3c58-45b9-9cf7-b2f5b61b476f",
    "nombre": "Charmander",
    "tipo": "Fuego",
    "nivel": 5,
    "entrenador": null
  }
  ```

### GET `/pokemons/{tipo}`
* **Descripción**: Retorna los Pokémon filtrados por su tipo (case-insensitive).
* **Response (200 OK)**:
  ```json
  [
    {
      "id": "3c988b0a-3c58-45b9-9cf7-b2f5b61b476f",
      "nombre": "Charmander",
      "tipo": "Fuego",
      "nivel": 5,
      "entrenador": null
    }
  ]
  ```

### PUT `/entrenador/{entrenadorUuid}/pokemons/{pokemonUuid}`
* **Descripción**: Asigna un Pokémon existente a un entrenador.
* **Response (200 OK)**:
  ```json
  {
    "id": "3c988b0a-3c58-45b9-9cf7-b2f5b61b476f",
    "nombre": "Charmander",
    "tipo": "Fuego",
    "nivel": 5,
    "entrenador": {
      "id": "a76b8893-b6d4-4f01-9b16-e5c94fb2193d",
      "nombre": "Ash Ketchum",
      "email": "ash.ketchum@kanto.com"
    }
  }
  ```

### GET `/entrenador/{uuid}/pokemons`
* **Descripción**: Obtiene los Pokémon asignados a un entrenador por su UUID.
* **Response (200 OK)**:
  ```json
  [
    {
      "id": "3c988b0a-3c58-45b9-9cf7-b2f5b61b476f",
      "nombre": "Charmander",
      "tipo": "Fuego",
      "nivel": 5,
      "entrenador": {
        "id": "a76b8893-b6d4-4f01-9b16-e5c94fb2193d",
        "nombre": "Ash Ketchum",
        "email": "ash.ketchum@kanto.com"
      }
    }
  ]
  ```
