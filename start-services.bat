@echo off
echo Iniciando todos los microservicios del Sistema Escolar...
echo.

echo Iniciando Auth Service (Puerto 8081)...
start "Auth Service" cmd /k "cd auth-service && mvn spring-boot:run"

echo Iniciando Colegio Service (Puerto 8082)...
start "Colegio Service" cmd /k "cd colegio-service && mvn spring-boot:run"

echo Iniciando Profesores Service (Puerto 8083)...
start "Profesores Service" cmd /k "cd profesores-service && mvn spring-boot:run"

echo Iniciando Aulas Service (Puerto 8084)...
start "Aulas Service" cmd /k "cd aulas-service && mvn spring-boot:run"

echo Iniciando Alumnos Service (Puerto 8085)...
start "Alumnos Service" cmd /k "cd alumnos-service && mvn spring-boot:run"

echo Iniciando Asistencia Service (Puerto 8086)...
start "Asistencia Service" cmd /k "cd asistencia-service && mvn spring-boot:run"

echo Iniciando Calificaciones Service (Puerto 8087)...
start "Calificaciones Service" cmd /k "cd calificaciones-service && mvn spring-boot:run"

echo Iniciando Reuniones Service (Puerto 8088)...
start "Reuniones Service" cmd /k "cd reuniones-service && mvn spring-boot:run"

echo Iniciando Documentos Service (Puerto 8089)...
start "Documentos Service" cmd /k "cd documentos-service && mvn spring-boot:run"

echo.
echo Esperando 30 segundos para que los servicios se inicien...
timeout /t 30 /nobreak > nul

echo Iniciando API Gateway (Puerto 8080)...
start "API Gateway" cmd /k "cd gateway && mvn spring-boot:run"

echo.
echo ========================================
echo Todos los servicios estan iniciando...
echo ========================================
echo.
echo Servicios disponibles:
echo - Auth Service: http://localhost:8081
echo - Colegio Service: http://localhost:8082
echo - Profesores Service: http://localhost:8083
echo - Aulas Service: http://localhost:8084
echo - Alumnos Service: http://localhost:8085
echo - Asistencia Service: http://localhost:8086
echo - Calificaciones Service: http://localhost:8087
echo - Reuniones Service: http://localhost:8088
echo - Documentos Service: http://localhost:8089
echo - API Gateway: http://localhost:8080
echo.
echo Swagger UI disponible en:
echo - http://localhost:8081/swagger-ui.html (Auth)
echo - http://localhost:8082/swagger-ui.html (Colegio)
echo - http://localhost:8083/swagger-ui.html (Profesores)
echo - http://localhost:8084/swagger-ui.html (Aulas)
echo - http://localhost:8085/swagger-ui.html (Alumnos)
echo - http://localhost:8086/swagger-ui.html (Asistencia)
echo - http://localhost:8087/swagger-ui.html (Calificaciones)
echo - http://localhost:8088/swagger-ui.html (Reuniones)
echo - http://localhost:8089/swagger-ui.html (Documentos)
echo.
echo Presiona cualquier tecla para cerrar esta ventana...
pause > nul 