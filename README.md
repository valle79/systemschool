# Sistema de Gestión Escolar - Microservicios

Sistema completo de gestión escolar basado en microservicios con Spring Boot 3, WebFlux, R2DBC y H2 Database.

## ✅ Estado del Proyecto

**¡COMPLETADO!** Todos los microservicios tienen CRUD completo con eliminación lógica implementado.

### Servicios Implementados
- ✅ **Auth Service** (8081) - Autenticación y autorización
- ✅ **Colegio Service** (8082) - Información del colegio
- ✅ **Profesores Service** (8083) - Gestión de profesores
- ✅ **Aulas Service** (8084) - Gestión de aulas
- ✅ **Alumnos Service** (8085) - Gestión de alumnos
- ✅ **Asistencia Service** (8086) - Control de asistencias
- ✅ **Calificaciones Service** (8087) - Gestión de calificaciones
- ✅ **Reuniones Service** (8088) - Gestión de reuniones
- ✅ **Documentos Service** (8089) - Gestión de documentos
- ✅ **API Gateway** (8080) - Puerta de enlace centralizada

## 🚀 Ejecución Rápida

### Opción 1: Script Automático (Recomendado)
```bash
# Ejecutar todos los servicios automáticamente
start-services.bat
```

### Opción 2: Manual
```bash
# Ejecutar cada servicio en terminales separadas
cd auth-service && mvn spring-boot:run
cd colegio-service && mvn spring-boot:run
cd profesores-service && mvn spring-boot:run
cd aulas-service && mvn spring-boot:run
cd alumnos-service && mvn spring-boot:run
cd asistencia-service && mvn spring-boot:run
cd calificaciones-service && mvn spring-boot:run
cd reuniones-service && mvn spring-boot:run
cd documentos-service && mvn spring-boot:run
cd gateway && mvn spring-boot:run
```

## 📋 Verificación

### Script de Verificación
```bash
# Verificar que todos los servicios estén funcionando
test-endpoints.bat
```

### Verificación Manual
- **API Gateway**: http://localhost:8080
- **Auth Service**: http://localhost:8081
- **Colegio Service**: http://localhost:8082
- **Profesores Service**: http://localhost:8083
- **Aulas Service**: http://localhost:8084
- **Alumnos Service**: http://localhost:8085
- **Asistencia Service**: http://localhost:8086
- **Calificaciones Service**: http://localhost:8087
- **Reuniones Service**: http://localhost:8088
- **Documentos Service**: http://localhost:8089

## 📚 Documentación

### Swagger UI por Servicio
- **Auth**: http://localhost:8081/swagger-ui.html
- **Colegio**: http://localhost:8082/swagger-ui.html
- **Profesores**: http://localhost:8083/swagger-ui.html
- **Aulas**: http://localhost:8084/swagger-ui.html
- **Alumnos**: http://localhost:8085/swagger-ui.html
- **Asistencia**: http://localhost:8086/swagger-ui.html
- **Calificaciones**: http://localhost:8087/swagger-ui.html
- **Reuniones**: http://localhost:8088/swagger-ui.html
- **Documentos**: http://localhost:8089/swagger-ui.html

### Health Checks
- **Actuator Health**: http://localhost:[puerto]/actuator/health
- **Info**: http://localhost:[puerto]/actuator/info

## 🏗️ Arquitectura

### Tecnologías Utilizadas
- **Spring Boot 3.4.3** - Framework principal
- **Spring WebFlux** - Programación reactiva
- **Spring Cloud Gateway** - API Gateway
- **R2DBC** - Acceso reactivo a base de datos
- **H2 Database** - Base de datos en memoria
- **OpenAPI 3** - Documentación de APIs
- **Spring Actuator** - Monitoreo y health checks

### Patrón de Eliminación Lógica
Todos los servicios implementan eliminación lógica (soft delete):
- `activo` (Boolean) - Estado del registro
- `fechaEliminacion` (LocalDateTime) - Fecha de eliminación
- `eliminadoPor` (String) - Usuario que eliminó
- `fechaCreacion`, `fechaActualizacion` - Auditoría
- `creadoPor`, `actualizadoPor` - Auditoría

### Endpoints Comunes por Servicio
- `POST /` - Crear entidad
- `GET /{id}` - Obtener por ID
- `GET /` - Listar activos
- `PUT /{id}` - Actualizar
- `DELETE /{id}` - Eliminación lógica
- `GET /eliminados` - Listar eliminados
- `POST /{id}/restaurar` - Restaurar eliminado

## 🔧 Configuración

### Requisitos
- **Java 17** o superior
- **Maven 3.6** o superior
- **Windows** (scripts .bat incluidos)

### Configuración de Base de Datos
- **H2 en memoria** por servicio
- **R2DBC** para acceso reactivo
- **schema.sql** para inicialización
- **Consola H2**: http://localhost:[puerto]/h2-console

## 📁 Estructura del Proyecto

```
systemschool/
├── auth-service/          # Autenticación y autorización
├── colegio-service/       # Información del colegio
├── profesores-service/    # Gestión de profesores
├── aulas-service/         # Gestión de aulas
├── alumnos-service/       # Gestión de alumnos
├── asistencia-service/    # Control de asistencias
├── calificaciones-service/ # Gestión de calificaciones
├── reuniones-service/     # Gestión de reuniones
├── documentos-service/    # Gestión de documentos
├── gateway/              # API Gateway
├── start-services.bat    # Script de inicio automático
├── test-endpoints.bat    # Script de verificación
├── GUIA_COMPLETA.md      # Guía detallada del proyecto
└── README.md             # Este archivo
```

## 🎯 Características Implementadas

### ✅ CRUD Completo
- Crear, leer, actualizar, eliminar entidades
- Validaciones con Jakarta Validation
- Manejo de errores estandarizado
- Respuestas tipadas con DTOs

### ✅ Eliminación Lógica
- Soft delete en todos los servicios
- Restauración de registros eliminados
- Auditoría completa de cambios
- Filtros para activos/eliminados

### ✅ Filtros Específicos
- **Profesores**: Por aula, especialidad, estado
- **Aulas**: Por nivel, estado, capacidad
- **Alumnos**: Por nivel, aula, estado
- **Asistencia**: Por alumno, aula, fecha, estado
- **Calificaciones**: Por alumno, curso, área
- **Reuniones**: Por tipo, fecha, estado
- **Documentos**: Por tipo, estado, fecha

### ✅ Monitoreo y Documentación
- Health checks con Spring Actuator
- Documentación OpenAPI/Swagger UI
- Logs estructurados
- Métricas básicas

## 🔄 Próximos Pasos

1. **Autenticación JWT** en el Gateway
2. **Tests unitarios** y de integración
3. **Base de datos PostgreSQL** para producción
4. **Docker** y contenedores
5. **CI/CD** pipeline
6. **Observabilidad** avanzada (Prometheus, Grafana)

## 📖 Documentación Adicional

- **Guía Completa**: [GUIA_COMPLETA.md](GUIA_COMPLETA.md)
- **Estado de Implementación**: [implementar_crud_completo.md](implementar_crud_completo.md)

## 🤝 Contribución

El proyecto está completo y funcional. Para mejoras o nuevas características, crear issues en el repositorio.

---

**Sistema de Gestión Escolar - Microservicios**  
*Desarrollado con Spring Boot 3, WebFlux y R2DBC* 