package com.colegio.alumnos.controller;

import com.colegio.alumnos.dto.AlumnoRequest;
import com.colegio.alumnos.dto.AlumnoResponse;
import com.colegio.alumnos.service.AlumnoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/alumnos")
@Tag(name = "Alumnos", description = "Gestión de alumnos (cuna, 3, 4 y 5 años)")
public class AlumnosController {

    private final AlumnoService alumnoService;

    public AlumnosController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    // CRUD de Alumnos
    @PostMapping
    @Operation(summary = "Crear alumno", description = "Crea un nuevo alumno")
    public Mono<ResponseEntity<AlumnoResponse>> crearAlumno(@Valid @RequestBody AlumnoRequest request) {
        return alumnoService.crear(request)
                .map(alumno -> ResponseEntity.status(HttpStatus.CREATED).body(alumno));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener alumno por ID", description = "Obtiene un alumno por su ID")
    public Mono<ResponseEntity<AlumnoResponse>> obtenerAlumno(@PathVariable Long id) {
        return alumnoService.obtenerPorId(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping
    @Operation(summary = "Listar alumnos", description = "Lista todos los alumnos activos")
    public Flux<AlumnoResponse> listarAlumnos() {
        return alumnoService.listarTodos();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar alumno", description = "Actualiza un alumno existente")
    public Mono<ResponseEntity<AlumnoResponse>> actualizarAlumno(@PathVariable Long id, 
                                                                @Valid @RequestBody AlumnoRequest request) {
        return alumnoService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar alumno", description = "Elimina lógicamente un alumno")
    public Mono<ResponseEntity<Void>> eliminarAlumno(@PathVariable Long id) {
        return alumnoService.eliminarLogico(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

    @GetMapping("/eliminados")
    @Operation(summary = "Listar alumnos eliminados", description = "Lista todos los alumnos eliminados")
    public Flux<AlumnoResponse> listarAlumnosEliminados() {
        return alumnoService.listarEliminados();
    }

    @PostMapping("/{id}/restaurar")
    @Operation(summary = "Restaurar alumno", description = "Restaura un alumno eliminado")
    public Mono<ResponseEntity<AlumnoResponse>> restaurarAlumno(@PathVariable Long id) {
        return alumnoService.restaurar(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/nivel/{nivel}")
    @Operation(summary = "Listar alumnos por nivel", description = "Lista alumnos por nivel específico")
    public Flux<AlumnoResponse> listarAlumnosPorNivel(@PathVariable String nivel) {
        return alumnoService.listarPorNivel(nivel);
    }

    @GetMapping("/aula/{aula}")
    @Operation(summary = "Listar alumnos por aula", description = "Lista alumnos por aula específica")
    public Flux<AlumnoResponse> listarAlumnosPorAula(@PathVariable String aula) {
        return alumnoService.listarPorAula(aula);
    }

    @GetMapping("/edad/{edad}")
    @Operation(summary = "Listar alumnos por edad", description = "Lista alumnos por edad específica")
    public Flux<AlumnoResponse> listarAlumnosPorEdad(@PathVariable Integer edad) {
        return alumnoService.listarPorEdad(edad);
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Listar alumnos por estado", description = "Lista alumnos por estado específico")
    public Flux<AlumnoResponse> listarAlumnosPorEstado(@PathVariable String estado) {
        return alumnoService.listarPorEstado(estado);
    }

    @GetMapping("/healthz")
    @Operation(summary = "Health check", description = "Verifica el estado del servicio de alumnos")
    public Mono<ResponseEntity<String>> healthCheck() {
        return Mono.just(ResponseEntity.ok("Alumnos Service is running!"));
    }

    @GetMapping("/info")
    @Operation(summary = "Información del servicio", description = "Retorna información básica del servicio")
    public Mono<ResponseEntity<String>> getInfo() {
        return Mono.just(ResponseEntity.ok("Servicio de Gestión de Alumnos - IEI 452 Mi Divino Niño"));
    }
} 