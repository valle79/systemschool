# Credenciales de Prueba - Sistema Escolar

## 🔐 Servicio de Autenticación (Auth Service)

### Usuarios Disponibles

#### 1. Administrador
- **Username**: `admin`
- **Password**: `password`
- **Email**: `admin@colegio452.edu.pe`
- **Rol**: `ADMIN`
- **Estado**: `ACTIVO`

#### 2. Profesor Demo
- **Username**: `profesor`
- **Password**: `password`
- **Email**: `profesor@colegio452.edu.pe`
- **Rol**: `PROFESOR`
- **Estado**: `ACTIVO`

### 🔑 Login JWT

Para obtener un token JWT, usa el endpoint:
```
POST http://localhost:8081/auth/login
```

**Body (JSON):**
```json
{
  "username": "admin",
  "password": "password"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "username": "admin",
  "rol": "ADMIN"
}
```

## 🌐 Acceso a Swagger UI

### Servicios con Swagger UI:
- **Auth Service**: http://localhost:8081/swagger-ui.html
- **Colegio Service**: http://localhost:8082/swagger-ui.html
- **Profesores Service**: http://localhost:8083/swagger-ui.html
- **Aulas Service**: http://localhost:8084/swagger-ui.html
- **Alumnos Service**: http://localhost:8085/swagger-ui.html
- **Asistencia Service**: http://localhost:8086/swagger-ui.html
- **Calificaciones Service**: http://localhost:8087/swagger-ui.html
- **Reuniones Service**: http://localhost:8088/swagger-ui.html
- **Documentos Service**: http://localhost:8089/swagger-ui.html

### Consola H2 Database:
- **Auth Service**: http://localhost:8081/h2-console
- **Profesores Service**: http://localhost:8083/h2-console
- **Aulas Service**: http://localhost:8084/h2-console
- **Alumnos Service**: http://localhost:8085/h2-console
- **Asistencia Service**: http://localhost:8086/h2-console
- **Calificaciones Service**: http://localhost:8087/h2-console
- **Reuniones Service**: http://localhost:8088/h2-console
- **Documentos Service**: http://localhost:8089/h2-console

**Credenciales H2:**
- **JDBC URL**: `jdbc:h2:mem:///servicename`
- **Username**: `sa`
- **Password**: (dejar vacío)

## 📝 Notas Importantes

1. **Contraseña**: Todos los usuarios de prueba usan la contraseña `password`
2. **JWT**: Los tokens JWT expiran en 24 horas
3. **Seguridad**: Solo los endpoints de autenticación y documentación son públicos
4. **Base de Datos**: Cada servicio tiene su propia base de datos H2 en memoria

## 🚀 Uso Rápido

1. **Acceder a Swagger UI**: http://localhost:8081/swagger-ui.html
2. **Hacer Login**: Usar las credenciales de admin
3. **Probar Endpoints**: Usar el token JWT en el header `Authorization: Bearer {token}`
4. **Explorar APIs**: Cada servicio tiene su propia documentación Swagger 