package com.colegio.documentos.controller;

import com.colegio.documentos.dto.DocumentoRequest;
import com.colegio.documentos.dto.DocumentoResponse;
import com.colegio.documentos.service.DocumentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/documentos")
@Tag(name = "Documentos", description = "Gestión de oficios, memorándums y resoluciones")
public class DocumentosController {

	private final DocumentoService documentoService;

	public DocumentosController(DocumentoService documentoService) {
		this.documentoService = documentoService;
	}

	@GetMapping("/healthz")
	@Operation(summary = "Health check", description = "Verifica el estado del servicio de documentos")
	public Mono<ResponseEntity<String>> healthCheck() {
		return Mono.just(ResponseEntity.ok("Documentos Service is running!"));
	}

	@GetMapping("/info")
	@Operation(summary = "Información del servicio", description = "Retorna información básica del servicio")
	public Mono<ResponseEntity<String>> getInfo() {
		return Mono.just(ResponseEntity.ok("Servicio de Gestión Documental - IEI 452 Mi Divino Niño"));
	}

	// CRUD
	@PostMapping
	@Operation(summary = "Crear documento", description = "Crea un nuevo documento")
	public Mono<ResponseEntity<DocumentoResponse>> crear(@Valid @RequestBody DocumentoRequest request) {
		return documentoService.crear(request)
			.map(resp -> ResponseEntity.status(HttpStatus.CREATED).body(resp));
	}

	@GetMapping("/{id}")
	@Operation(summary = "Obtener por ID", description = "Obtiene un documento por su ID")
	public Mono<ResponseEntity<DocumentoResponse>> obtener(@PathVariable Long id) {
		return documentoService.obtenerPorId(id).map(ResponseEntity::ok);
	}

	@GetMapping
	@Operation(summary = "Listar todos", description = "Lista documentos activos")
	public Flux<DocumentoResponse> listar() {
		return documentoService.listarTodos();
	}

	@PutMapping("/{id}")
	@Operation(summary = "Actualizar", description = "Actualiza un documento por ID")
	public Mono<ResponseEntity<DocumentoResponse>> actualizar(@PathVariable Long id, @Valid @RequestBody DocumentoRequest request) {
		return documentoService.actualizar(id, request).map(ResponseEntity::ok);
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Eliminar lógico", description = "Marca un documento como eliminado")
	public Mono<ResponseEntity<Void>> eliminar(@PathVariable Long id) {
		return documentoService.eliminarLogico(id).thenReturn(ResponseEntity.noContent().build());
	}

	@GetMapping("/eliminados")
	@Operation(summary = "Listar eliminados", description = "Lista documentos en estado eliminado")
	public Flux<DocumentoResponse> eliminados() {
		return documentoService.listarEliminados();
	}

	@PostMapping("/{id}/restaurar")
	@Operation(summary = "Restaurar", description = "Restaura un documento eliminado")
	public Mono<ResponseEntity<DocumentoResponse>> restaurar(@PathVariable Long id) {
		return documentoService.restaurar(id).map(ResponseEntity::ok);
	}

	// Filtros
	@GetMapping("/tipo/{tipo}")
	@Operation(summary = "Listar por tipo", description = "Lista documentos por tipo")
	public Flux<DocumentoResponse> listarPorTipo(@PathVariable String tipo) {
		return documentoService.listarPorTipo(tipo);
	}

	@GetMapping("/estado/{estado}")
	@Operation(summary = "Listar por estado", description = "Lista documentos por estado")
	public Flux<DocumentoResponse> listarPorEstado(@PathVariable String estado) {
		return documentoService.listarPorEstado(estado);
	}

	@GetMapping("/fecha/{fecha}")
	@Operation(summary = "Listar por fecha", description = "Lista documentos por fecha (YYYY-MM-DD)")
	public Flux<DocumentoResponse> listarPorFecha(@PathVariable java.time.LocalDate fecha) {
		return documentoService.listarPorFecha(fecha);
	}
} 