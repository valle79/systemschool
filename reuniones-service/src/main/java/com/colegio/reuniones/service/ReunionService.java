package com.colegio.reuniones.service;

import com.colegio.reuniones.dto.ReunionRequest;
import com.colegio.reuniones.dto.ReunionResponse;
import com.colegio.reuniones.entity.Reunion;
import com.colegio.reuniones.repository.ReunionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class ReunionService {

    private final ReunionRepository reunionRepository;

    @Autowired
    public ReunionService(ReunionRepository reunionRepository) {
        this.reunionRepository = reunionRepository;
    }

    public Mono<ReunionResponse> crear(ReunionRequest request) {
        Reunion reunion = new Reunion();
        reunion.setTitulo(request.getTitulo());
        reunion.setTipo(request.getTipo());
        reunion.setDescripcion(request.getDescripcion());
        reunion.setFecha(request.getFecha());
        reunion.setHoraInicio(request.getHoraInicio());
        reunion.setHoraFin(request.getHoraFin());
        reunion.setLugar(request.getLugar());
        reunion.setEstado(request.getEstado() != null ? request.getEstado() : "PROGRAMADA");
        reunion.setOrganizador(request.getOrganizador());
        reunion.setParticipantes(request.getParticipantes());
        reunion.setAgenda(request.getAgenda());
        reunion.setAcuerdos(request.getAcuerdos());
        reunion.setObservaciones(request.getObservaciones());
        reunion.setActivo(true);
        reunion.setFechaCreacion(LocalDateTime.now());
        reunion.setFechaActualizacion(LocalDateTime.now());
        reunion.setCreadoPor("SYSTEM");
        
        return reunionRepository.save(reunion)
                .map(this::mapToResponse);
    }

    public Mono<ReunionResponse> obtenerPorId(Long id) {
        return reunionRepository.findById(id)
                .filter(Reunion::getActivo)
                .map(this::mapToResponse)
                .switchIfEmpty(Mono.error(new RuntimeException("Reunión no encontrada")));
    }

    public Flux<ReunionResponse> listarTodos() {
        return reunionRepository.findAllActivos()
                .map(this::mapToResponse);
    }

    public Mono<ReunionResponse> actualizar(Long id, ReunionRequest request) {
        return reunionRepository.findById(id)
                .filter(Reunion::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Reunión no encontrada")))
                .flatMap(reunion -> {
                    reunion.setTitulo(request.getTitulo());
                    reunion.setTipo(request.getTipo());
                    reunion.setDescripcion(request.getDescripcion());
                    reunion.setFecha(request.getFecha());
                    reunion.setHoraInicio(request.getHoraInicio());
                    reunion.setHoraFin(request.getHoraFin());
                    reunion.setLugar(request.getLugar());
                    reunion.setEstado(request.getEstado() != null ? request.getEstado() : reunion.getEstado());
                    reunion.setOrganizador(request.getOrganizador());
                    reunion.setParticipantes(request.getParticipantes());
                    reunion.setAgenda(request.getAgenda());
                    reunion.setAcuerdos(request.getAcuerdos());
                    reunion.setObservaciones(request.getObservaciones());
                    reunion.setFechaActualizacion(LocalDateTime.now());
                    reunion.setActualizadoPor("SYSTEM");
                    
                    return reunionRepository.save(reunion);
                })
                .map(this::mapToResponse);
    }

    public Mono<Void> eliminarLogico(Long id) {
        return reunionRepository.findById(id)
                .filter(Reunion::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Reunión no encontrada")))
                .flatMap(reunion -> {
                    reunion.setActivo(false);
                    reunion.setFechaEliminacion(LocalDateTime.now());
                    reunion.setEliminadoPor("SYSTEM");
                    return reunionRepository.save(reunion);
                })
                .then();
    }

    public Flux<ReunionResponse> listarEliminadas() {
        return reunionRepository.findAllEliminados()
                .map(this::mapToResponse);
    }

    public Mono<ReunionResponse> restaurar(Long id) {
        return reunionRepository.findById(id)
                .filter(reunion -> !reunion.getActivo())
                .switchIfEmpty(Mono.error(new RuntimeException("Reunión no encontrada o ya está activa")))
                .flatMap(reunion -> {
                    reunion.setActivo(true);
                    reunion.setFechaEliminacion(null);
                    reunion.setEliminadoPor(null);
                    reunion.setFechaActualizacion(LocalDateTime.now());
                    reunion.setActualizadoPor("SYSTEM");
                    return reunionRepository.save(reunion);
                })
                .map(this::mapToResponse);
    }

    public Flux<ReunionResponse> listarPorTipo(String tipo) {
        return reunionRepository.findByTipo(tipo)
                .map(this::mapToResponse);
    }

    public Flux<ReunionResponse> listarPorFecha(java.time.LocalDate fecha) {
        return reunionRepository.findByFecha(fecha)
                .map(this::mapToResponse);
    }

    public Flux<ReunionResponse> listarPorEstado(String estado) {
        return reunionRepository.findByEstado(estado)
                .map(this::mapToResponse);
    }

    public Flux<ReunionResponse> listarPorOrganizador(String organizador) {
        return reunionRepository.findByOrganizador(organizador)
                .map(this::mapToResponse);
    }

    public Flux<ReunionResponse> listarPorFechaBetween(java.time.LocalDate fechaInicio, java.time.LocalDate fechaFin) {
        return reunionRepository.findByFechaBetween(fechaInicio, fechaFin)
                .map(this::mapToResponse);
    }

    public Flux<ReunionResponse> listarPorTipoYFecha(String tipo, java.time.LocalDate fecha) {
        return reunionRepository.findByTipoAndFecha(tipo, fecha)
                .map(this::mapToResponse);
    }

    public Flux<ReunionResponse> listarPorEstadoYFechaFrom(String estado, java.time.LocalDate fecha) {
        return reunionRepository.findByEstadoAndFechaFrom(estado, fecha)
                .map(this::mapToResponse);
    }

    private ReunionResponse mapToResponse(Reunion reunion) {
        return new ReunionResponse(
                reunion.getId(),
                reunion.getTitulo(),
                reunion.getTipo(),
                reunion.getDescripcion(),
                reunion.getFecha(),
                reunion.getHoraInicio(),
                reunion.getHoraFin(),
                reunion.getLugar(),
                reunion.getEstado(),
                reunion.getOrganizador(),
                reunion.getParticipantes(),
                reunion.getAgenda(),
                reunion.getAcuerdos(),
                reunion.getObservaciones(),
                reunion.getActivo(),
                reunion.getFechaCreacion(),
                reunion.getFechaActualizacion()
        );
    }
} 