# ms-users

API REST en Spring Boot para gestionar usuarios, separando capas de dominio, repositorio y exposicion HTTP.

## Stack
- Java 21, Spring Boot 4 (Web MVC, Data JPA, Validation)
- PostgreSQL como base de datos
- Gradle Wrapper para compilacion y tareas

## Requisitos previos
- JDK 21
- PostgreSQL disponible (puede ser local o contenedor)
- Bash/zsh para ejecutar el wrapper `./gradlew`

## Configuracion
Las credenciales de base de datos se leen desde variables de entorno (ver `src/main/resources/application.yml`):
- `SPRING_DATASOURCE_URL` (por defecto `jdbc:postgresql://localhost:5432/learning`)
- `SPRING_DATASOURCE_USERNAME` (por defecto `postgres`)
- `SPRING_DATASOURCE_PASSWORD`

La aplicacion usa el esquema por defecto y crea/actualiza la tabla `users` via `ddl-auto: update`.

## Ejecutar la aplicacion
```bash
./gradlew bootRun
```
Tambien puedes construir el jar:
```bash
./gradlew clean build
java -jar build/libs/ms-users-1.0.0.jar
```

## Endpoints
- `GET /users`: retorna la lista completa de usuarios persistidos.

Ejemplo rapido:
```bash
curl http://localhost:8080/users
```
Respuesta de muestra:
```json
[
  {
    "id": "8c1c4c36-5d0d-4c4c-9d5a-62c6f3ef9b5f",
    "username": "jdoe",
    "email": "jdoe@email.com",
    "status": "ACTIVE",
    "first_name": "John",
    "last_name": "Doe",
    "nickname": "johnny",
    "gender": "M",
    "birth_date": "1990-01-01",
    "avatar_url": "https://example.com/avatar.png"
  }
]
```

## Estructura de codigo
- `controller`: expone los endpoints y modelos de respuesta.
- `domain`: reglas de negocio y mapeos hacia la capa HTTP.
- `resource`: adaptadores de persistencia (JPA) y mapeos a entidades.
- `configuration`: beans manuales para los casos de uso.