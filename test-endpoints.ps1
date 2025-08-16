Write-Host "========================================" -ForegroundColor Green
Write-Host "Verificando endpoints de microservicios" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""

# Función para probar un endpoint
function Test-Endpoint {
    param(
        [string]$ServiceName,
        [string]$Url,
        [string]$Endpoint
    )
    
    try {
        $response = Invoke-WebRequest -Uri $Url -Method GET -TimeoutSec 5 -ErrorAction Stop
        if ($response.StatusCode -eq 200) {
            Write-Host "[OK] $ServiceName esta funcionando" -ForegroundColor Green
            return $true
        } else {
            Write-Host "[ERROR] $ServiceName responde con status $($response.StatusCode)" -ForegroundColor Red
            return $false
        }
    }
    catch {
        Write-Host "[ERROR] $ServiceName no responde: $($_.Exception.Message)" -ForegroundColor Red
        return $false
    }
}

# Probar todos los servicios
$services = @(
    @{Name="Auth Service"; Url="http://localhost:8081/actuator/health"},
    @{Name="Colegio Service"; Url="http://localhost:8082/actuator/health"},
    @{Name="Profesores Service"; Url="http://localhost:8083/profesores"},
    @{Name="Aulas Service"; Url="http://localhost:8084/aulas"},
    @{Name="Alumnos Service"; Url="http://localhost:8085/alumnos"},
    @{Name="Asistencia Service"; Url="http://localhost:8086/asistencias"},
    @{Name="Calificaciones Service"; Url="http://localhost:8087/calificaciones"},
    @{Name="Reuniones Service"; Url="http://localhost:8088/reuniones"},
    @{Name="Documentos Service"; Url="http://localhost:8089/documentos"},
    @{Name="API Gateway"; Url="http://localhost:8080/actuator/health"}
)

$successCount = 0
$totalCount = $services.Count

foreach ($service in $services) {
    if (Test-Endpoint -ServiceName $service.Name -Url $service.Url) {
        $successCount++
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "Verificacion completada" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host "Servicios funcionando: $successCount/$totalCount" -ForegroundColor Yellow

if ($successCount -eq $totalCount) {
    Write-Host "¡Todos los servicios estan funcionando correctamente!" -ForegroundColor Green
} else {
    Write-Host "Algunos servicios tienen problemas. Revisa los errores arriba." -ForegroundColor Red
}

Write-Host ""
Write-Host "Para ver la documentacion de cada servicio:" -ForegroundColor Cyan
Write-Host "- Auth: http://localhost:8081/swagger-ui.html" -ForegroundColor White
Write-Host "- Colegio: http://localhost:8082/swagger-ui.html" -ForegroundColor White
Write-Host "- Profesores: http://localhost:8083/swagger-ui.html" -ForegroundColor White
Write-Host "- Aulas: http://localhost:8084/swagger-ui.html" -ForegroundColor White
Write-Host "- Alumnos: http://localhost:8085/swagger-ui.html" -ForegroundColor White
Write-Host "- Asistencia: http://localhost:8086/swagger-ui.html" -ForegroundColor White
Write-Host "- Calificaciones: http://localhost:8087/swagger-ui.html" -ForegroundColor White
Write-Host "- Reuniones: http://localhost:8088/swagger-ui.html" -ForegroundColor White
Write-Host "- Documentos: http://localhost:8089/swagger-ui.html" -ForegroundColor White

Write-Host ""
Read-Host "Presiona Enter para continuar" 