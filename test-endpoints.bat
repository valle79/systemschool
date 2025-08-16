@echo off
echo ========================================
echo Verificando endpoints de microservicios
echo ========================================
echo.

echo Probando Auth Service (8081)...
curl -s http://localhost:8081/actuator/health > nul
if %errorlevel% equ 0 (
    echo [OK] Auth Service esta funcionando
) else (
    echo [ERROR] Auth Service no responde
)

echo Probando Colegio Service (8082)...
curl -s http://localhost:8082/actuator/health > nul
if %errorlevel% equ 0 (
    echo [OK] Colegio Service esta funcionando
) else (
    echo [ERROR] Colegio Service no responde
)

echo Probando Profesores Service (8083)...
curl -s http://localhost:8083/profesores > nul
if %errorlevel% equ 0 (
    echo [OK] Profesores Service esta funcionando
) else (
    echo [ERROR] Profesores Service no responde
)

echo Probando Aulas Service (8084)...
curl -s http://localhost:8084/aulas > nul
if %errorlevel% equ 0 (
    echo [OK] Aulas Service esta funcionando
) else (
    echo [ERROR] Aulas Service no responde
)

echo Probando Alumnos Service (8085)...
curl -s http://localhost:8085/alumnos > nul
if %errorlevel% equ 0 (
    echo [OK] Alumnos Service esta funcionando
) else (
    echo [ERROR] Alumnos Service no responde
)

echo Probando Asistencia Service (8086)...
curl -s http://localhost:8086/asistencias > nul
if %errorlevel% equ 0 (
    echo [OK] Asistencia Service esta funcionando
) else (
    echo [ERROR] Asistencia Service no responde
)

echo Probando Calificaciones Service (8087)...
curl -s http://localhost:8087/calificaciones > nul
if %errorlevel% equ 0 (
    echo [OK] Calificaciones Service esta funcionando
) else (
    echo [ERROR] Calificaciones Service no responde
)

echo Probando Reuniones Service (8088)...
curl -s http://localhost:8088/reuniones > nul
if %errorlevel% equ 0 (
    echo [OK] Reuniones Service esta funcionando
) else (
    echo [ERROR] Reuniones Service no responde
)

echo Probando Documentos Service (8089)...
curl -s http://localhost:8089/documentos > nul
if %errorlevel% equ 0 (
    echo [OK] Documentos Service esta funcionando
) else (
    echo [ERROR] Documentos Service no responde
)

echo Probando API Gateway (8080)...
curl -s http://localhost:8080/actuator/health > nul
if %errorlevel% equ 0 (
    echo [OK] API Gateway esta funcionando
) else (
    echo [ERROR] API Gateway no responde
)

echo.
echo ========================================
echo Verificacion completada
echo ========================================
echo.
echo Para ver la documentacion de cada servicio:
echo - Auth: http://localhost:8081/swagger-ui.html
echo - Colegio: http://localhost:8082/swagger-ui.html
echo - Profesores: http://localhost:8083/swagger-ui.html
echo - Aulas: http://localhost:8084/swagger-ui.html
echo - Alumnos: http://localhost:8085/swagger-ui.html
echo - Asistencia: http://localhost:8086/swagger-ui.html
echo - Calificaciones: http://localhost:8087/swagger-ui.html
echo - Reuniones: http://localhost:8088/swagger-ui.html
echo - Documentos: http://localhost:8089/swagger-ui.html
echo.
pause 