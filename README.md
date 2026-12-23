# ad07-te7-cuadernos-api

API REST de **Cuadernos** y **Notas** con Spring Boot, Spring Data JPA y Oracle XE.
Es la continuación de la tarea evaluativa AD05: se reutilizan las dos entidades relacionadas 1:N
(`Cuaderno` 1 — N `Nota`) y la regla de borrado en cascada, ahora expuestas como API REST.

Proyecto 1 de la tarea evaluativa AD07 (Acceso a datos, DAM).

## Tecnologías y versiones

| Tecnología | Versión |
|---|---|
| Java | 21 |
| Spring Boot | 4.2.0 |
| Spring Data JPA (Hibernate) | la que trae Spring Boot 4.2.0 |
| Base de datos | Oracle XE 21c (`XEPDB1`) |
| Driver | `ojdbc17` |
| Construcción | Maven (incluye `mvnw`) |
| Pruebas manuales | Postman |

## Requisitos previos

- JDK 21.
- Oracle XE en marcha en `localhost:1521`, con el servicio `XEPDB1` y el listener activos.
- Un usuario `TE5` con acceso a `XEPDB1` y permiso para crear tablas.
- Las tablas `cuaderno` y `nota` pueden existir ya (de AD05) o no: Hibernate crea o ajusta las que falten.

## Configuración

La conexión está en `src/main/resources/application.properties`:

```properties
server.port=8087
spring.datasource.url=jdbc:oracle:thin:@//localhost:1521/XEPDB1
spring.datasource.username=TE5
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.open-in-view=false
spring.mvc.problemdetails.enabled=true
```

- **La contraseña no está en el repositorio.** Se lee de la variable de entorno `DB_PASSWORD`.
- **Los datos se conservan entre ejecuciones**: se guardan en Oracle. `ddl-auto=update` solo crea
  o ajusta las tablas que falten, no las borra.
- El puerto es el **8087** para no chocar con el proyecto de AD05 (8086).

## Cómo arrancarlo

### Desde Eclipse

1. *Run > Run Configurations…* y elige la configuración de Spring Boot de este proyecto.
2. En la pestaña **Environment** añade la variable `DB_PASSWORD` con la contraseña del usuario `TE5`.
3. Ejecuta. Al terminar el arranque, la consola muestra `Tomcat started on port 8087`.

### Desde la terminal

Define la variable de entorno y lanza la aplicación con el wrapper de Maven:

```powershell
# PowerShell
$env:DB_PASSWORD = "<contraseña de TE5>"
./mvnw spring-boot:run
```

```bash
# Bash
export DB_PASSWORD='<contraseña de TE5>'
./mvnw spring-boot:run
```

La API queda disponible en `http://localhost:8087`.

## Endpoints

### Cuadernos — `/api/cuadernos`

| Método | Ruta | Qué hace | Estados |
|---|---|---|---|
| GET | `/api/cuadernos` | Lista los cuadernos | 200 |
| GET | `/api/cuadernos/{id}` | Consulta un cuaderno | 200, 404 |
| POST | `/api/cuadernos` | Crea un cuaderno | 201, 400 |
| PUT | `/api/cuadernos/{id}` | Actualiza un cuaderno | 200, 400, 404 |
| DELETE | `/api/cuadernos/{id}` | Borra el cuaderno **y sus notas** (cascada) | 204, 404 |

### Notas — `/api/notas`

| Método | Ruta | Qué hace | Estados |
|---|---|---|---|
| GET | `/api/notas` | Lista las notas | 200 |
| GET | `/api/notas/{id}` | Consulta una nota | 200, 404 |
| POST | `/api/notas` | Crea una nota en un cuaderno existente | 201, 400 |
| PUT | `/api/notas/{id}` | Actualiza una nota | 200, 400, 404 |
| DELETE | `/api/notas/{id}` | Borra la nota (el cuaderno no se toca) | 204, 404 |

La respuesta de creación (201) incluye la cabecera `Location` con la URL del recurso creado.

### Ejemplos de cuerpo

`POST /api/cuadernos`

```json
{
  "titulo": "Acceso a datos",
  "materia": "AD"
}
```

`POST /api/notas`

```json
{
  "titulo": "Repaso UD7",
  "contenido": "Revisar DTOs y errores",
  "fecha": "2026-12-23",
  "cuadernoId": 1
}
```

Respuesta de una nota (el cuaderno aparece con su id y su título, no como objeto completo):

```json
{
  "id": 23,
  "titulo": "Repaso UD7",
  "contenido": "Revisar DTOs y errores",
  "fecha": "2026-12-23",
  "cuadernoId": 1,
  "cuadernoTitulo": "Acceso a datos"
}
```

## Reglas y errores

- **Relación:** una nota debe pertenecer a un cuaderno que exista. El servidor lo comprueba con el
  `cuadernoId` recibido.
- **Cascada:** borrar un cuaderno borra todas sus notas. Borrar una nota no afecta a su cuaderno.
- **Validación:** `titulo` y `contenido` no pueden estar vacíos; `fecha` es obligatoria; los
  tamaños máximos son los de las columnas.

| Situación | Respuesta |
|---|---|
| Identificador que no existe | **404** Not Found |
| Cuerpo inválido (campo vacío, falta la fecha…) | **400** Bad Request |
| `cuadernoId` de una nota que no existe | **400** Bad Request |

Los errores se devuelven en formato estándar `ProblemDetail`:

```json
{
  "detail": "El cuaderno 9999 no existe",
  "status": 400,
  "title": "Bad Request"
}
```

`GET /api/cuadernos` no incluye las notas de cada cuaderno, para evitar la recursividad en el JSON y las
cargas perezosas fuera de la transacción. Las notas se consultan en `/api/notas`, donde cada una
indica su `cuadernoId`.

## Estructura del proyecto

```
src/main/java/eus/birt/dam/ad07/te7
├── api         Controladores REST, DTO (Request y Dto) y ApiErrors (manejo de errores)
├── service     Lógica de negocio y excepciones (NotFoundException, InvalidCuadernoException)
├── repository  Repositorios Spring Data JPA
└── domain      Entidades JPA: Cuaderno y Nota
```

Flujo de una petición: el controlador recibe un `Request` validado (`@Valid`), el servicio trabaja con
entidades dentro de una transacción y el controlador devuelve un `Dto`. Las excepciones del servicio se
traducen a códigos HTTP en `ApiErrors` (`@RestControllerAdvice`).
