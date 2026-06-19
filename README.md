# Pokémon Backend API (Spring Boot + Supabase)

Este es un proyecto backend completo en **Java con Spring Boot 3.x** y **Spring Data JPA**, diseñado para un examen final de Programación Web. Utiliza **Supabase (PostgreSQL)** como base de datos y expone APIs REST para gestionar entrenadores, pueblos, tipos de Pokémon y capturas.

---

## 1. Requisitos previos

* **Java 17** o superior instalado.
* **Maven** (o tu IDE configurado con soporte para proyectos Maven).
* Una cuenta y un proyecto en **Supabase** (PostgreSQL).

---

## 2. Estructura de la Base de Datos (Supabase)

El backend está diseñado para funcionar con el siguiente esquema de base de datos en el esquema `public`:

*   **`pueblo`**:
    *   `id`: `Long` (Clave Primaria, autoincrementable `bigserial`)
    *   `nombre`: `String` (`varchar`)
    *   `uuid`: `String` (`varchar` único, autogenerado para consultas)
*   **`tipo_pokemon`**:
    *   `id`: `Long` (Clave Primaria, autoincrementable `bigserial`)
    *   `descripcion`: `String` (`varchar`)
    *   `uuid`: `String` (`varchar` único, autogenerado para consultas)
*   **`entrenador`**:
    *   `id`: `Long` (Clave Primaria, autoincrementable `bigserial`)
    *   `nombre`: `String` (`varchar` obligatorio)
    *   `apellido`: `String` (`varchar` opcional)
    *   `email`: `String` (`varchar` único e internacional)
    *   `password`: `String` (contraseña encriptada mediante BCrypt)
    *   `fecha_nacimiento`: `LocalDate` (`date` opcional)
    *   `fecha_vinculacion`: `LocalDate` (`date` opcional)
    *   `pueblo_id`: `Long` (Clave Foránea -> `pueblo.id`)
    *   `uuid`: `String` (`varchar` único, autogenerado para consultas)
*   **`pokemon`**:
    *   `id`: `Long` (Clave Primaria, autoincrementable `bigserial`)
    *   `nombre`: `String` (`varchar` obligatorio)
    *   `descripcion`: `String` (`text` opcional)
    *   `tipo_pokemon`: `Long` (Clave Foránea -> `tipo_pokemon.id`)
    *   `fecha_descubrimiento`: `LocalDate` (`date` opcional)
    *   `generacion`: `Integer` (`int8` opcional)
    *   `uuid`: `String` (`varchar` único, autogenerado para consultas)
*   **`captura` (Tabla de relación)**:
    *   `pokemon_id`: `Long` (Clave Primaria, Clave Foránea -> `pokemon.id`)
    *   `entrenador_id`: `Long` (Clave Foránea -> `entrenador.id`)

---

## 3. Configuración Local del Proyecto

Para conectar el backend con Supabase, la aplicación busca las credenciales en un archivo `.env` en la raíz del proyecto (este archivo está ignorado por Git para que tu contraseña permanezca segura localmente).

Crea un archivo llamado `.env` en la raíz (donde está el `pom.xml`) con los siguientes datos:

```env
SUPABASE_HOST=aws-1-us-east-2.pooler.supabase.com
SUPABASE_USER=postgres.dvonoagteumbifasapjs
SUPABASE_PASSWORD=tu_contraseña_de_supabase
PORT=8080
```

---

## 4. Ejecución del Proyecto

### En Visual Studio Code:
1. Abre el proyecto en VS Code.
2. Instala la extensión **"Extension Pack for Java"**.
3. Abre el archivo [PokemonApiApplication.java](src/main/java/com/examen/pokemonapi/PokemonApiApplication.java).
4. Haz clic en el botón flotante **Run** (sobre el método `main`).
   *(La configuración `.vscode/launch.json` incluida cargará el archivo `.env` automáticamente).*

### En la Consola (Maven):
Asegúrate de exportar las variables de entorno en tu terminal y ejecuta:
```bash
mvn spring-boot:run
```

---

## 5. Endpoints Disponibles y Pruebas

El archivo [requests.http](requests.http) contiene pruebas HTTP ya preparadas para simular el flujo completo del examen:

1.  **Pueblos**:
    *   `POST /pueblos?nombre=...`: Registra un pueblo.
    *   `GET /pueblos`: Retorna todos los pueblos.
2.  **Tipos de Pokémon**:
    *   `POST /tipos-pokemon?descripcion=...`: Registra un tipo de pokémon (ej: Fuego).
    *   `GET /tipos-pokemon`: Retorna todos los tipos.
3.  **Entrenadores**:
    *   `POST /entrenador/registro`: Registra un entrenador (acepta `nombre`, `apellido`, `email`, `password`, `fechaNacimiento`, `fechaVinculacion`, `puebloUuid`).
    *   `POST /entrenador/login`: Inicia sesión validando contra Supabase.
4.  **Pokémon**:
    *   `POST /pokemons`: Crea un pokémon (recibe JSON con `nombre`, `descripcion`, `tipoPokemonUuid`, `fechaDescubrimiento`, `generacion`, `entrenadorUuid`).
    *   `GET /pokemons/{tipo}`: Obtiene los pokémon filtrados por la descripción del tipo (case-insensitive).
5.  **Captura y Relación**:
    *   `PUT /entrenador/{entrenadorUuid}/pokemons/{pokemonUuid}`: Asigna un pokémon existente al entrenador.
    *   `GET /entrenador/{uuid}/pokemons`: Obtiene los pokémons de un entrenador.

### Documentación Visual (Swagger UI)
Una vez encendido el proyecto, abre tu navegador en:
👉 [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
