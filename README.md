# Proyecto Integrador Sura G7 API

API REST en Java (Spring Boot) con persistencia en MySQL.

## Requisitos

- Java 21
- Maven
- MySQL

## Configuración

La conexión a base de datos se configura en [application.properties](file:///c:/Users/Jaime%20Zapata/Desktop/Backend-proyectointegrador-surag7/ProyectoIntegradorSuraG7/src/main/resources/application.properties).

Propiedades actuales:

- `spring.datasource.url=jdbc:mysql://localhost:3306/ProyectoIntegradorSuraG7`
- `spring.datasource.username=root`
- `spring.datasource.password=`

## Ejecución

Desde la carpeta [ProyectoIntegradorSuraG7](file:///c:/Users/Jaime%20Zapata/Desktop/Backend-proyectointegrador-surag7/ProyectoIntegradorSuraG7):

```bash
mvn spring-boot:run
```

## Swagger / OpenAPI

Se incluye documentación OpenAPI (Swagger UI) para los modelos y endpoints.

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Endpoints

Los controladores exponen endpoints CRUD por recurso usando `@RequestMapping` (por ejemplo: `/usuarios`, `/cursos`, etc.). La lista completa y ejemplos de request/response se consultan desde Swagger UI.

## Observaciones de mejora (funcional / rendimiento)

- Listados con paginación y filtros: en endpoints tipo `GET /recurso` conviene soportar `page`, `size`, `sort` (Spring Data `Pageable`) para evitar respuestas grandes y mejorar tiempos de respuesta.
- Evitar consultas N+1 en relaciones JPA: para listados que incluyan relaciones, usar estrategias de carga controladas (por ejemplo `@EntityGraph` o queries con `join fetch`) según el caso, para reducir cantidad de queries.
- Desactivar SQL logging en producción: `spring.jpa.show-sql=true` es útil en desarrollo, pero en ejecución real incrementa I/O y ruido en logs.
- Ajustar el pool de conexiones: parametrizar `spring.datasource.hikari.maximum-pool-size`, `minimum-idle` y `connection-timeout` según la concurrencia esperada para evitar esperas o exceso de conexiones.
- Validación de entrada: aplicar validaciones (`jakarta.validation`) en `@RequestBody` y parámetros para cortar requests inválidos antes de llegar a la capa de datos, reduciendo carga innecesaria.

