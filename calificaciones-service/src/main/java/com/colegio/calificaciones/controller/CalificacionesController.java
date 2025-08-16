package com.colegio.calificaciones.controller;

import com.colegio.calificaciones.dto.CalificacionRequest;
import com.colegio.calificaciones.dto.CalificacionResponse;
import com.colegio.calificaciones.service.CalificacionService;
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
@RequestMapping("/calificaciones")
@Tag(name = "Calificaciones", description = "Gestión de calificaciones (notas A/B/C con descripciones)")
public class CalificacionesController {

    private final CalificacionService calificacionService;

    public CalificacionesController(CalificacionService calificacionService) {
        this.calificacionService = calificacionService;
    }

    // CRUD de Calificaciones
    @PostMapping
    @Operation(summary = "Crear calificación", description = "Crea una nueva calificación")
    public Mono<ResponseEntity<CalificacionResponse>> crearCalificacion(@Valid @RequestBody CalificacionRequest request) {
        return calificacionService.crear(request)
                .map(calificacion -> ResponseEntity.status(HttpStatus.CREATED).body(calificacion));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener calificación por ID", description = "Obtiene una calificación por su ID")
    public Mono<ResponseEntity<CalificacionResponse>> obtenerCalificacion(@PathVariable Long id) {
        return calificacionService.obtenerPorId(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping
    @Operation(summary = "Listar calificaciones", description = "Lista todas las calificaciones activas")
    public Flux<CalificacionResponse> listarCalificaciones() {
        return calificacionService.listarTodos();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar calificación", description = "Actualiza una calificación existente")
    public Mono<ResponseEntity<CalificacionResponse>> actualizarCalificacion(@PathVariable Long id, 
                                                                            @Valid @RequestBody CalificacionRequest request) {
        return calificacionService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar calificación", description = "Elimina lógicamente una calificación")
    public Mono<ResponseEntity<Void>> eliminarCalificacion(@PathVariable Long id) {
        return calificacionService.eliminarLogico(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

    @GetMapping("/eliminadas")
    @Operation(summary = "Listar calificaciones eliminadas", description = "Lista todas las calificaciones eliminadas")
    public Flux<CalificacionResponse> listarCalificacionesEliminadas() {
        return calificacionService.listarEliminadas();
    }

    @PostMapping("/{id}/restaurar")
    @Operation(summary = "Restaurar calificación", description = "Restaura una calificación eliminada")
    public Mono<ResponseEntity<CalificacionResponse>> restaurarCalificacion(@PathVariable Long id) {
        return calificacionService.restaurar(id)
                .map(ResponseEntity::ok);
    }

    // Consultas específicas
    @GetMapping("/alumno/{alumnoId}")
    @Operation(summary = "Listar calificaciones por alumno", description = "Lista calificaciones de un alumno específico")
    public Flux<CalificacionResponse> listarCalificacionesPorAlumno(@PathVariable Long alumnoId) {
        return calificacionService.listarPorAlumno(alumnoId);
    }

    @GetMapping("/aula/{aula}")
    @Operation(summary = "Listar calificaciones por aula", description = "Lista calificaciones de un aula específica")
    public Flux<CalificacionResponse> listarCalificacionesPorAula(@PathVariable String aula) {
        return calificacionService.listarPorAula(aula);
    }

    @GetMapping("/area/{area}")
    @Operation(summary = "Listar calificaciones por área", description = "Lista calificaciones de un área específica")
    public Flux<CalificacionResponse> listarCalificacionesPorArea(@PathVariable String area) {
        return calificacionService.listarPorArea(area);
    }

    @GetMapping("/nota/{nota}")
    @Operation(summary = "Listar calificaciones por nota", description = "Lista calificaciones por nota específica (A, B, C)")
    public Flux<CalificacionResponse> listarCalificacionesPorNota(@PathVariable String nota) {
        return calificacionService.listarPorNota(nota);
    }

    @GetMapping("/fecha/{fechaEvaluacion}")
    @Operation(summary = "Listar calificaciones por fecha de evaluación", description = "Lista calificaciones de una fecha específica")
    public Flux<CalificacionResponse> listarCalificacionesPorFechaEvaluacion(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaEvaluacion) {
        return calificacionService.listarPorFechaEvaluacion(fechaEvaluacion);
    }

    @GetMapping("/alumno/{alumnoId}/area/{area}")
    @Operation(summary = "Listar calificaciones por alumno y área", description = "Lista calificaciones de un alumno en un área específica")
    public Flux<CalificacionResponse> listarCalificacionesPorAlumnoYArea(
            @PathVariable Long alumnoId, @PathVariable String area) {
        return calificacionService.listarPorAlumnoYArea(alumnoId, area);
    }

    @GetMapping("/aula/{aula}/area/{area}")
    @Operation(summary = "Listar calificaciones por aula y área", description = "Lista calificaciones de un aula en un área específica")
    public Flux<CalificacionResponse> listarCalificacionesPorAulaYArea(
            @PathVariable String aula, @PathVariable String area) {
        return calificacionService.listarPorAulaYArea(aula, area);
    }

    @GetMapping("/alumno/{alumnoId}/fecha/{fechaEvaluacion}")
    @Operation(summary = "Listar calificaciones por alumno y fecha", description = "Lista calificaciones de un alumno en una fecha específica")
    public Flux<CalificacionResponse> listarCalificacionesPorAlumnoYFechaEvaluacion(
            @PathVariable Long alumnoId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaEvaluacion) {
        return calificacionService.listarPorAlumnoYFechaEvaluacion(alumnoId, fechaEvaluacion);
    }

    @GetMapping("/healthz")
    @Operation(summary = "Health check", description = "Verifica el estado del servicio de calificaciones")
    public Mono<ResponseEntity<String>> healthCheck() {
        return Mono.just(ResponseEntity.ok("Calificaciones Service is running!"));
    }

    @GetMapping("/info")
    @Operation(summary = "Información del servicio", description = "Retorna información básica del servicio")
    public Mono<ResponseEntity<String>> getInfo() {
        return Mono.just(ResponseEntity.ok("Servicio de Gestión de Calificaciones - IEI 452 Mi Divino Niño"));
    }
} 