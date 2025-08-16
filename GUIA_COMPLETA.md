# Guía Completa del Proyecto - Sistema de Gestión Escolar (Microservicios)

## 1) Resumen
Sistema de gestión escolar basado en microservicios con Spring Boot 3 (WebFlux), API Gateway, OpenAPI y R2DBC sobre H2 (memoria) para desarrollo. Cada microservicio implementa CRUD completo con eliminación lógica, health checks y Swagger UI.

## 2) Arquitectura
- **API Gateway (8080)**: Enrutamiento centralizado, prefijo `/api/*`, filtros (preparado para auth JWT).
- **Microservicios** (apps Spring Boot independientes, puertos dedicados, BD H2 en memoria):
  - `auth-service` (8081)
  - `colegio-service` (8082)
  - `profesores-service` (8083)
  - `aulas-service` (8084)
  - `alumnos-service` (8085)
  - `asistencia-service` (8086)
  - `calificaciones-service` (8087)
  - `reuniones-service` (8088)
  - `documentos-service` (8089)

## 3) Rutas en Gateway
Base: `gateway/src/main/resources/application.yml`
- `/api/auth/**` → `http://localhost:8081`
- `/api/colegio/**` → `http://localhost:8082`
- `/api/profesores/**` → `http://localhost:8083`
- `/api/aulas/**` → `http://localhost:8084`
- `/api/alumnos/**` → `http://localhost:8085`
- `/api/asistencia/**` → `http://localhost:8086`
- `/api/calificaciones/**` → `http://localhost:8087`
- `/api/reuniones/**` → `http://localhost:8088`
- `/api/documentos/**` → `http://localhost:8089`

Los filtros `StripPrefix=1` quitan `/api` antes de reenviar la petición al servicio.

## 4) Patrón de Datos y Eliminación Lógica
Todas las entidades clave incluyen campos de auditoría y soft delete:
- `activo` (Boolean)
- `fechaCreacion`, `fechaActualizacion`, `fechaEliminacion` (LocalDateTime)
- `creadoPor`, `actualizadoPor`, `eliminadoPor` (String)

Flujo de eliminación lógica:
- DELETE: marca `activo=false`, setea `fechaEliminacion` y `eliminadoPor`.
- Listados por defecto: solo `activo=true`.
- `GET /eliminados`: lista `activo=false`.
- `POST /{id}/restaurar`: vuelve a `activo=true` y limpia campos de eliminación.

## 5) Estructura Común por Microservicio
- `entity/` (entidades anotadas con `@Table` y `@Id`)
- `dto/` (`Request` con validaciones, `Response` para salida)
- `repository/` (interfaces R2DBC con queries reactivas)
- `service/` (reglas de negocio, mapeos Entity↔DTO, CRUD y soft delete)
- `controller/` (endpoints WebFlux, validaciones, Swagger)
- `src/main/resources/application.yml` (puerto, R2DBC H2, H2 console, OpenAPI, Actuator)
- `src/main/resources/schema.sql` (DDL + índices + datos iniciales)

## 6) Endpoints Comunes (por servicio)
- `POST /` → Crear
- `GET /{id}` → Obtener por ID
- `GET /` → Listar activos
- `PUT /{id}` → Actualizar
- `DELETE /{id}` → Eliminación lógica
- `GET /eliminados` → Listar eliminados
- `POST /{id}/restaurar` → Restaurar eliminado
- `GET /healthz` → Health check
- `GET /info` → Información del servicio

Además, cada dominio expone filtros específicos (p. ej. `aulas` por nivel/estado/capacidad; `calificaciones` por alumno/curso; `reuniones` por tipo/fecha/estado; `documentos` por tipo/estado/fecha, etc.).

## 7) Servicios y Puertos
- `auth-service (8081)` → Autenticación y autorización (base para JWT)
- `colegio-service (8082)` → Datos del colegio (controlador informativo)
- `profesores-service (8083)` → Gestión de profesores (CRUD + filtros por aula/especialidad)
- `aulas-service (8084)` → Gestión de aulas (CRUD + filtros por nivel/estado/capacidad)
- `alumnos-service (8085)` → Gestión de alumnos (CRUD + filtros como nivel/aula)
- `asistencia-service (8086)` → Asistencias (CRUD + filtros alumno/aula)
- `calificaciones-service (8087)` → Calificaciones (CRUD + filtros alumno/curso)
- `reuniones-service (8088)` → Reuniones/comités (CRUD + filtros tipo/fecha/estado)
- `documentos-service (8089)` → Documentos (CRUD + filtros tipo/estado/fecha) [implementado recientemente]

## 8) Base de Datos
- Cada servicio usa **H2 en memoria** con R2DBC (útil para desarrollo local).
- `application.yml` define `spring.r2dbc.url` (`r2dbc:h2:mem:///[dbname]`).
- `schema.sql` crea tablas/índices y carga datos iniciales.
- Consola H2 habilitada: `/h2-console` por servicio.

## 9) Ejecución
Requisitos: Java 17+, Maven 3.6+.

PowerShell (abrir una terminal por servicio):
```
cd auth-service; mvn spring-boot:run
cd colegio-service; mvn spring-boot:run
cd profesores-service; mvn spring-boot:run
cd aulas-service; mvn spring-boot:run
cd alumnos-service; mvn spring-boot:run
cd asistencia-service; mvn spring-boot:run
cd calificaciones-service; mvn spring-boot:run
cd reuniones-service; mvn spring-boot:run
cd documentos-service; mvn spring-boot:run
```
Luego Gateway:
```
cd gateway; mvn spring-boot:run
```

Script Windows disponible: `start-services.bat` (levanta servicios en paralelo).

## 10) Verificación Rápida
- Health por Gateway (8080):
  - `http://localhost:8080/api/auth/healthz`
  - `http://localhost:8080/api/colegio/healthz`
  - `http://localhost:8080/api/profesores/healthz`
  - `http://localhost:8080/api/aulas/healthz`
  - `http://localhost:8080/api/alumnos/healthz`
  - `http://localhost:8080/api/asistencia/healthz`
  - `http://localhost:8080/api/calificaciones/healthz`
  - `http://localhost:8080/api/reuniones/healthz`
  - `http://localhost:8080/api/documentos/healthz`

- Swagger UI directo por servicio:
  - `http://localhost:8081/swagger-ui.html`
  - `http://localhost:8082/swagger-ui.html`
  - `http://localhost:8083/swagger-ui.html`
  - `http://localhost:8084/swagger-ui.html`
  - `http://localhost:8085/swagger-ui.html`
  - `http://localhost:8086/swagger-ui.html`
  - `http://localhost:8087/swagger-ui.html`
  - `http://localhost:8088/swagger-ui.html`
  - `http://localhost:8089/swagger-ui.html`

## 11) Ejemplos de Uso (Documentos Service)
Crear documento:
```
curl -X POST http://localhost:8089/documentos \
  -H "Content-Type: application/json" \
  -d '{
    "numero":"OF-IEI-452-2024-002",
    "tipo":"Oficio",
    "asunto":"Solicitud de apoyo",
    "fecha":"2024-05-10",
    "destinatario":"UGEL 05",
    "estado":"BORRADOR",
    "contenido":"Detalle del documento"
  }'
```
Eliminar lógico:
```
curl -X DELETE http://localhost:8089/documentos/1
```
Listar eliminados:
```
curl http://localhost:8089/documentos/eliminados
```
Restaurar:
```
curl -X POST http://localhost:8089/documentos/1/restaurar
```

Uso por Gateway (mismos endpoints con prefijo `/api`):
```
curl http://localhost:8080/api/documentos/healthz
```

## 12) Manejo de Errores (estándar)
- Recurso no encontrado o inactivo: error 4xx con mensaje, p. ej. "No encontrado".
- Violaciones de validación: 400 con detalles de campos.
- Conflictos (duplicados): 409 (implementado con validaciones de negocio en servicio).
- Errores genéricos: 500.

## 13) Estándares de Código
- Nombres descriptivos, DTOs separados para Request/Response.
- Servicios con validaciones y mapeos claros.
- Repositorios R2DBC con `@Query` explícitas para activos/eliminados y filtros.
- Controladores con WebFlux (`Mono`, `Flux`) y respuestas tipadas.

## 14) Compilación
Compilación individual (ejemplo documentos):
```
cd documentos-service; mvn clean install -DskipTests
```

## 15) Próximos Pasos
- Integrar autenticación JWT en `auth-service` y proteger rutas via Gateway.
- Cambiar H2 a PostgreSQL en producción (`r2dbc:postgresql://...`).
- Añadir tests (unitarios con JUnit/Mockito y de integración con WebTestClient).
- Observabilidad: métricas y trazas (Micrometer/Prometheus/Zipkin).
- CI/CD: pipelines y empaquetado Docker.

## 16) Mantenimiento
- Cada servicio es autónomo: versionar y desplegar individualmente.
- Mantener `schema.sql` alineado con entidades.
- Documentar cambios de endpoints en Swagger.

---
Esta guía resume la arquitectura, configuración y uso de todos los microservicios del sistema. Para dudas o mejoras, revisar `README.md` e `INSTRUCCIONES.md` o abrir issues en el repositorio. 