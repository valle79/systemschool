package com.colegio.aulas.controller;

import com.colegio.aulas.dto.AulaRequest;
import com.colegio.aulas.dto.AulaResponse;
import com.colegio.aulas.service.AulaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/aulas")
@Tag(name = "Aulas", description = "Gestión de aulas y capacidad")
public class AulasController {

    private final AulaService aulaService;

    public AulasController(AulaService aulaService) {
        this.aulaService = aulaService;
    }

    // CRUD de Aulas
    @PostMapping
    @Operation(summary = "Crear aula", description = "Crea una nueva aula")
    public Mono<ResponseEntity<AulaResponse>> crearAula(@Valid @RequestBody AulaRequest request) {
        return aulaService.crear(request)
                .map(aula -> ResponseEntity.status(HttpStatus.CREATED).body(aula));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener aula por ID", description = "Obtiene un aula por su ID")
    public Mono<ResponseEntity<AulaResponse>> obtenerAula(@PathVariable Long id) {
        return aulaService.obtenerPorId(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping
    @Operation(summary = "Listar aulas", description = "Lista todas las aulas activas")
    public Flux<AulaResponse> listarAulas() {
        return aulaService.listarTodos();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar aula", description = "Actualiza un aula existente")
    public Mono<ResponseEntity<AulaResponse>> actualizarAula(@PathVariable Long id, 
                                                            @Valid @RequestBody AulaRequest request) {
        return aulaService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar aula", description = "Elimina lógicamente un aula")
    public Mono<ResponseEntity<Void>> eliminarAula(@PathVariable Long id) {
        return aulaService.eliminarLogico(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

    @GetMapping("/eliminadas")
    @Operation(summary = "Listar aulas eliminadas", description = "Lista todas las aulas eliminadas")
    public Flux<AulaResponse> listarAulasEliminadas() {
        return aulaService.listarEliminadas();
    }

    @PostMapping("/{id}/restaurar")
    @Operation(summary = "Restaurar aula", description = "Restaura un aula eliminada")
    public Mono<ResponseEntity<AulaResponse>> restaurarAula(@PathVariable Long id) {
        return aulaService.restaurar(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/nivel/{nivel}")
    @Operation(summary = "Listar aulas por nivel", description = "Lista aulas por nivel específico")
    public Flux<AulaResponse> listarAulasPorNivel(@PathVariable String nivel) {
        return aulaService.listarPorNivel(nivel);
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Listar aulas por estado", description = "Lista aulas por estado específico")
    public Flux<AulaResponse> listarAulasPorEstado(@PathVariable String estado) {
        return aulaService.listarPorEstado(estado);
    }

    @GetMapping("/capacidad/{capacidad}")
    @Operation(summary = "Listar aulas por capacidad mínima", description = "Lista aulas con capacidad mínima específica")
    public Flux<AulaResponse> listarAulasPorCapacidadMinima(@PathVariable Integer capacidad) {
        return aulaService.listarPorCapacidadMinima(capacidad);
    }

    @GetMapping("/healthz")
    @Operation(summary = "Health check", description = "Verifica el estado del servicio de aulas")
    public Mono<ResponseEntity<String>> healthCheck() {
        return Mono.just(ResponseEntity.ok("Aulas Service is running!"));
    }

    @GetMapping("/info")
    @Operation(summary = "Información del servicio", description = "Retorna información básica del servicio")
    public Mono<ResponseEntity<String>> getInfo() {
        return Mono.just(ResponseEntity.ok("Servicio de Gestión de Aulas - IEI 452 Mi Divino Niño"));
    }
} 