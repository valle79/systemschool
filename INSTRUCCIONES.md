# Instrucciones de Instalación y Uso

## Requisitos Previos

### Software Necesario
- **Java 17** o superior
- **Maven 3.6+**
- **IDE** (IntelliJ IDEA, Eclipse, VS Code)

### Verificar Instalación
```bash
# Verificar Java
java -version

# Verificar Maven
mvn -version
```

## Instalación

### 1. Clonar/Descargar el Proyecto
```bash
git clone <url-del-repositorio>
cd sistemacolegiomidivinoniño
```

### 2. Compilar Todos los Servicios
```bash
# Compilar todos los servicios
mvn clean install -DskipTests
```

## Ejecución

### Opción 1: Script Automático (Recomendado)
```bash
# En Windows
start-services.bat

# En Linux/Mac
chmod +x start-services.sh
./start-services.sh
```

### Opción 2: Manual (Terminal por Servicio)

#### Terminal 1 - Auth Service
```bash
cd auth-service
mvn spring-boot:run
```

#### Terminal 2 - Colegio Service
```bash
cd colegio-service
mvn spring-boot:run
```

#### Terminal 3 - Profesores Service
```bash
cd profesores-service
mvn spring-boot:run
```

#### Terminal 4 - Aulas Service
```bash
cd aulas-service
mvn spring-boot:run
```

#### Terminal 5 - Alumnos Service
```bash
cd alumnos-service
mvn spring-boot:run
```

#### Terminal 6 - Asistencia Service
```bash
cd asistencia-service
mvn spring-boot:run
```

#### Terminal 7 - Calificaciones Service
```bash
cd calificaciones-service
mvn spring-boot:run
```

#### Terminal 8 - Reuniones Service
```bash
cd reuniones-service
mvn spring-boot:run
```

#### Terminal 9 - Documentos Service
```bash
cd documentos-service
mvn spring-boot:run
```

#### Terminal 10 - API Gateway
```bash
cd gateway
mvn spring-boot:run
```

## Verificación

### 1. Verificar que Todos los Servicios Estén Funcionando

#### Health Checks por Servicio Directo:
- Auth: http://localhost:8081/auth/healthz
- Colegio: http://localhost:8082/colegio/healthz
- Profesores: http://localhost:8083/profesores/healthz
- Aulas: http://localhost:8084/aulas/healthz
- Alumnos: http://localhost:8085/alumnos/healthz
- Asistencia: http://localhost:8086/asistencia/healthz
- Calificaciones: http://localhost:8087/calificaciones/healthz
- Reuniones: http://localhost:8088/reuniones/healthz
- Documentos: http://localhost:8089/documentos/healthz

#### Health Checks por Gateway:
- Auth: http://localhost:8080/api/auth/healthz
- Colegio: http://localhost:8080/api/colegio/healthz
- Profesores: http://localhost:8080/api/profesores/healthz
- Aulas: http://localhost:8080/api/aulas/healthz
- Alumnos: http://localhost:8080/api/alumnos/healthz
- Asistencia: http://localhost:8080/api/asistencia/healthz
- Calificaciones: http://localhost:8080/api/calificaciones/healthz
- Reuniones: http://localhost:8080/api/reuniones/healthz
- Documentos: http://localhost:8080/api/documentos/healthz

### 2. Swagger UI por Servicio
- Auth: http://localhost:8081/swagger-ui.html
- Colegio: http://localhost:8082/swagger-ui.html
- Profesores: http://localhost:8083/swagger-ui.html
- Aulas: http://localhost:8084/swagger-ui.html
- Alumnos: http://localhost:8085/swagger-ui.html
- Asistencia: http://localhost:8086/swagger-ui.html
- Calificaciones: http://localhost:8087/swagger-ui.html
- Reuniones: http://localhost:8088/swagger-ui.html
- Documentos: http://localhost:8089/swagger-ui.html

### 3. Actuator Endpoints
- Health: http://localhost:[puerto]/actuator/health
- Info: http://localhost:[puerto]/actuator/info

## Pruebas de Funcionamiento

### 1. Autenticación
```bash
# Login de prueba
curl -X POST http://localhost:8081/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password123"}'
```

### 2. Datos del Colegio
```bash
# Obtener datos del colegio
curl http://localhost:8080/api/colegio/datos
```

### 3. Lista de Profesores
```bash
# Obtener lista de profesores
curl http://localhost:8080/api/profesores/lista
```

### 4. Lista de Aulas
```bash
# Obtener lista de aulas
curl http://localhost:8080/api/aulas/lista
```

## Solución de Problemas

### Error: Puerto en Uso
```bash
# En Windows
netstat -ano | findstr :8080
taskkill /PID [PID] /F

# En Linux/Mac
lsof -i :8080
kill -9 [PID]
```

### Error: Java no Encontrado
- Verificar que JAVA_HOME esté configurado
- Verificar que java esté en el PATH

### Error: Maven no Encontrado
- Verificar que MAVEN_HOME esté configurado
- Verificar que mvn esté en el PATH

### Error: Dependencias no Descargadas
```bash
# Limpiar y descargar dependencias
mvn clean install -U
```

## Próximos Pasos

### 1. Implementar Base de Datos
- Agregar R2DBC para PostgreSQL
- Crear entidades y repositorios
- Implementar persistencia real

### 2. Implementar Autenticación Completa
- Validación contra base de datos
- Roles y permisos
- Filtros de seguridad en Gateway

### 3. Agregar Tests
- Tests unitarios
- Tests de integración
- Tests de contrato

### 4. Configurar Producción
- Variables de entorno
- Logging
- Métricas y monitoreo

## Contacto

Para soporte técnico:
- Email: admin@colegio452.edu.pe
- Teléfono: +51 1 123-4567
- Sitio web: https://colegio452.edu.pe 