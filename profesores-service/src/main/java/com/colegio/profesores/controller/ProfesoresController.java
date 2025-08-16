package com.colegio.profesores.controller;

import com.colegio.profesores.dto.ProfesorRequest;
import com.colegio.profesores.dto.ProfesorResponse;
import com.colegio.profesores.service.ProfesorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/profesores")
@Tag(name = "Profesores", description = "Gestión de profesores y auxiliares")
public class ProfesoresController {

    private final ProfesorService profesorService;

    public ProfesoresController(ProfesorService profesorService) {
        this.profesorService = profesorService;
    }

    // CRUD de Profesores
    @PostMapping
    @Operation(summary = "Crear profesor", description = "Crea un nuevo profesor")
    public Mono<ResponseEntity<ProfesorResponse>> crearProfesor(@Valid @RequestBody ProfesorRequest request) {
        return profesorService.crear(request)
                .map(profesor -> ResponseEntity.status(HttpStatus.CREATED).body(profesor));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener profesor por ID", description = "Obtiene un profesor por su ID")
    public Mono<ResponseEntity<ProfesorResponse>> obtenerProfesor(@PathVariable Long id) {
        return profesorService.obtenerPorId(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping
    @Operation(summary = "Listar profesores", description = "Lista todos los profesores activos")
    public Flux<ProfesorResponse> listarProfesores() {
        return profesorService.listarTodos();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar profesor", description = "Actualiza un profesor existente")
    public Mono<ResponseEntity<ProfesorResponse>> actualizarProfesor(@PathVariable Long id, 
                                                                    @Valid @RequestBody ProfesorRequest request) {
        return profesorService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar profesor", description = "Elimina lógicamente un profesor")
    public Mono<ResponseEntity<Void>> eliminarProfesor(@PathVariable Long id) {
        return profesorService.eliminarLogico(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

    @GetMapping("/eliminados")
    @Operation(summary = "Listar profesores eliminados", description = "Lista todos los profesores eliminados")
    public Flux<ProfesorResponse> listarProfesoresEliminados() {
        return profesorService.listarEliminados();
    }

    @PostMapping("/{id}/restaurar")
    @Operation(summary = "Restaurar profesor", description = "Restaura un profesor eliminado")
    public Mono<ResponseEntity<ProfesorResponse>> restaurarProfesor(@PathVariable Long id) {
        return profesorService.restaurar(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/aula/{aula}")
    @Operation(summary = "Listar profesores por aula", description = "Lista profesores por aula específica")
    public Flux<ProfesorResponse> listarProfesoresPorAula(@PathVariable String aula) {
        return profesorService.listarPorAula(aula);
    }

    @GetMapping("/especialidad/{especialidad}")
    @Operation(summary = "Listar profesores por especialidad", description = "Lista profesores por especialidad específica")
    public Flux<ProfesorResponse> listarProfesoresPorEspecialidad(@PathVariable String especialidad) {
        return profesorService.listarPorEspecialidad(especialidad);
    }

    @GetMapping("/healthz")
    @Operation(summary = "Health check", description = "Verifica el estado del servicio de profesores")
    public Mono<ResponseEntity<String>> healthCheck() {
        return Mono.just(ResponseEntity.ok("Profesores Service is running!"));
    }

    @GetMapping("/info")
    @Operation(summary = "Información del servicio", description = "Retorna información básica del servicio")
    public Mono<ResponseEntity<String>> getInfo() {
        return Mono.just(ResponseEntity.ok("Servicio de Gestión de Profesores - IEI 452 Mi Divino Niño"));
    }
} 