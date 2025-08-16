package com.colegio.documentos.service;

import com.colegio.documentos.dto.DocumentoRequest;
import com.colegio.documentos.dto.DocumentoResponse;
import com.colegio.documentos.entity.Documento;
import com.colegio.documentos.repository.DocumentoRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class DocumentoService {

	private final DocumentoRepository documentoRepository;

	public DocumentoService(DocumentoRepository documentoRepository) {
		this.documentoRepository = documentoRepository;
	}

	public Mono<DocumentoResponse> crear(DocumentoRequest request) {
		return documentoRepository.countByNumero(request.getNumero())
			.flatMap(count -> {
				if (count > 0) {
					return Mono.error(new RuntimeException("El número de documento ya existe"));
				}
				Documento documento = mapToEntity(new Documento(), request);
				documento.setCreadoPor("SYSTEM");
				return documentoRepository.save(documento);
			})
			.map(this::mapToResponse);
	}

	public Mono<DocumentoResponse> obtenerPorId(Long id) {
		return documentoRepository.findById(id)
			.filter(Documento::getActivo)
			.switchIfEmpty(Mono.error(new RuntimeException("Documento no encontrado")))
			.map(this::mapToResponse);
	}

	public Flux<DocumentoResponse> listarTodos() {
		return documentoRepository.findAllActivos()
			.map(this::mapToResponse);
	}

	public Mono<DocumentoResponse> actualizar(Long id, DocumentoRequest request) {
		return documentoRepository.findById(id)
			.filter(Documento::getActivo)
			.switchIfEmpty(Mono.error(new RuntimeException("Documento no encontrado")))
			.flatMap(documento -> {
				if (!documento.getNumero().equals(request.getNumero())) {
					return documentoRepository.countByNumero(request.getNumero())
						.flatMap(count -> {
							if (count > 0) {
								return Mono.error(new RuntimeException("El número de documento ya existe"));
							}
							Documento actualizado = mapToEntity(documento, request);
							actualizado.setFechaActualizacion(LocalDateTime.now());
							actualizado.setActualizadoPor("SYSTEM");
							return documentoRepository.save(actualizado);
						});
				}
				Documento actualizado = mapToEntity(documento, request);
				actualizado.setFechaActualizacion(LocalDateTime.now());
				actualizado.setActualizadoPor("SYSTEM");
				return documentoRepository.save(actualizado);
			})
			.map(this::mapToResponse);
	}

	public Mono<Void> eliminarLogico(Long id) {
		return documentoRepository.findById(id)
			.filter(Documento::getActivo)
			.switchIfEmpty(Mono.error(new RuntimeException("Documento no encontrado")))
			.flatMap(documento -> {
				documento.setActivo(false);
				documento.setFechaEliminacion(LocalDateTime.now());
				documento.setEliminadoPor("SYSTEM");
				return documentoRepository.save(documento);
			})
			.then();
	}

	public Flux<DocumentoResponse> listarEliminados() {
		return documentoRepository.findAllEliminados()
			.map(this::mapToResponse);
	}

	public Mono<DocumentoResponse> restaurar(Long id) {
		return documentoRepository.findById(id)
			.filter(documento -> !documento.getActivo())
			.switchIfEmpty(Mono.error(new RuntimeException("Documento no encontrado o ya está activo")))
			.flatMap(documento -> {
				documento.setActivo(true);
				documento.setFechaEliminacion(null);
				documento.setEliminadoPor(null);
				documento.setFechaActualizacion(LocalDateTime.now());
				documento.setActualizadoPor("SYSTEM");
				return documentoRepository.save(documento);
			})
			.map(this::mapToResponse);
	}

	public Flux<DocumentoResponse> listarPorTipo(String tipo) {
		return documentoRepository.findByTipo(tipo)
			.map(this::mapToResponse);
	}

	public Flux<DocumentoResponse> listarPorEstado(String estado) {
		return documentoRepository.findByEstado(estado)
			.map(this::mapToResponse);
	}

	public Flux<DocumentoResponse> listarPorFecha(java.time.LocalDate fecha) {
		return documentoRepository.findByFecha(fecha)
			.map(this::mapToResponse);
	}

	private Documento mapToEntity(Documento documento, DocumentoRequest request) {
		documento.setNumero(request.getNumero());
		documento.setTipo(request.getTipo());
		documento.setAsunto(request.getAsunto());
		documento.setFecha(request.getFecha());
		documento.setDestinatario(request.getDestinatario());
		documento.setEstado(request.getEstado() != null ? request.getEstado() : documento.getEstado());
		documento.setContenido(request.getContenido());
		return documento;
	}

	private DocumentoResponse mapToResponse(Documento documento) {
		DocumentoResponse response = new DocumentoResponse();
		response.setId(documento.getId());
		response.setNumero(documento.getNumero());
		response.setTipo(documento.getTipo());
		response.setAsunto(documento.getAsunto());
		response.setFecha(documento.getFecha());
		response.setDestinatario(documento.getDestinatario());
		response.setEstado(documento.getEstado());
		response.setContenido(documento.getContenido());
		response.setActivo(documento.getActivo());
		response.setFechaCreacion(documento.getFechaCreacion());
		response.setFechaActualizacion(documento.getFechaActualizacion());
		response.setFechaEliminacion(documento.getFechaEliminacion());
		response.setCreadoPor(documento.getCreadoPor());
		response.setActualizadoPor(documento.getActualizadoPor());
		response.setEliminadoPor(documento.getEliminadoPor());
		return response;
	}
} 