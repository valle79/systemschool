package com.colegio.asistencia.controller;

import com.colegio.asistencia.dto.AsistenciaRequest;
import com.colegio.asistencia.dto.AsistenciaResponse;
import com.colegio.asistencia.service.AsistenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@RestController
@RequestMapping("/asistencias")
@Tag(name = "Asistencias", description = "Control de asistencias, tardanzas y licencias")
public class AsistenciaController {

    private final AsistenciaService asistenciaService;

    public AsistenciaController(AsistenciaService asistenciaService) {
        this.asistenciaService = asistenciaService;
    }

    // CRUD de Asistencias
    @PostMapping
    @Operation(summary = "Crear asistencia", description = "Crea un nuevo registro de asistencia")
    public Mono<ResponseEntity<AsistenciaResponse>> crearAsistencia(@Valid @RequestBody AsistenciaRequest request) {
        return asistenciaService.crear(request)
                .map(asistencia -> ResponseEntity.status(HttpStatus.CREATED).body(asistencia));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener asistencia por ID", description = "Obtiene una asistencia por su ID")
    public Mono<ResponseEntity<AsistenciaResponse>> obtenerAsistencia(@PathVariable Long id) {
        return asistenciaService.obtenerPorId(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping
    @Operation(summary = "Listar asistencias", description = "Lista todas las asistencias activas")
    public Flux<AsistenciaResponse> listarAsistencias() {
        return asistenciaService.listarTodos();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar asistencia", description = "Actualiza una asistencia existente")
    public Mono<ResponseEntity<AsistenciaResponse>> actualizarAsistencia(@PathVariable Long id, 
                                                                        @Valid @RequestBody AsistenciaRequest request) {
        return asistenciaService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar asistencia", description = "Elimina lógicamente una asistencia")
    public Mono<ResponseEntity<Void>> eliminarAsistencia(@PathVariable Long id) {
        return asistenciaService.eliminarLogico(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

    @GetMapping("/eliminadas")
    @Operation(summary = "Listar asistencias eliminadas", description = "Lista todas las asistencias eliminadas")
    public Flux<AsistenciaResponse> listarAsistenciasEliminadas() {
        return asistenciaService.listarEliminadas();
    }

    @PostMapping("/{id}/restaurar")
    @Operation(summary = "Restaurar asistencia", description = "Restaura una asistencia eliminada")
    public Mono<ResponseEntity<AsistenciaResponse>> restaurarAsistencia(@PathVariable Long id) {
        return asistenciaService.restaurar(id)
                .map(ResponseEntity::ok);
    }

    // Consultas específicas
    @GetMapping("/alumno/{alumnoId}")
    @Operation(summary = "Listar asistencias por alumno", description = "Lista asistencias de un alumno específico")
    public Flux<AsistenciaResponse> listarAsistenciasPorAlumno(@PathVariable Long alumnoId) {
        return asistenciaService.listarPorAlumno(alumnoId);
    }

    @GetMapping("/aula/{aula}")
    @Operation(summary = "Listar asistencias por aula", description = "Lista asistencias de un aula específica")
    public Flux<AsistenciaResponse> listarAsistenciasPorAula(@PathVariable String aula) {
        return asistenciaService.listarPorAula(aula);
    }

    @GetMapping("/fecha/{fecha}")
    @Operation(summary = "Listar asistencias por fecha", description = "Lista asistencias de una fecha específica")
    public Flux<AsistenciaResponse> listarAsistenciasPorFecha(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return asistenciaService.listarPorFecha(fecha);
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Listar asistencias por estado", description = "Lista asistencias por estado específico")
    public Flux<AsistenciaResponse> listarAsistenciasPorEstado(@PathVariable String estado) {
        return asistenciaService.listarPorEstado(estado);
    }

    @GetMapping("/aula/{aula}/fecha/{fecha}")
    @Operation(summary = "Listar asistencias por aula y fecha", description = "Lista asistencias de un aula en una fecha específica")
    public Flux<AsistenciaResponse> listarAsistenciasPorAulaYFecha(
            @PathVariable String aula,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return asistenciaService.listarPorAulaYFecha(aula, fecha);
    }

    @GetMapping("/healthz")
    @Operation(summary = "Health check", description = "Verifica el estado del servicio de asistencias")
    public Mono<ResponseEntity<String>> healthCheck() {
        return Mono.just(ResponseEntity.ok("Asistencia Service is running!"));
    }

    @GetMapping("/info")
    @Operation(summary = "Información del servicio", description = "Retorna información básica del servicio")
    public Mono<ResponseEntity<String>> getInfo() {
        return Mono.just(ResponseEntity.ok("Servicio de Control de Asistencias - IEI 452 Mi Divino Niño"));
    }
} 