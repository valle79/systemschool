package com.colegio.aulas.service;

import com.colegio.aulas.dto.AulaRequest;
import com.colegio.aulas.dto.AulaResponse;
import com.colegio.aulas.entity.Aula;
import com.colegio.aulas.repository.AulaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class AulaService {

    private final AulaRepository aulaRepository;

    @Autowired
    public AulaService(AulaRepository aulaRepository) {
        this.aulaRepository = aulaRepository;
    }

    public Mono<AulaResponse> crear(AulaRequest request) {
        return aulaRepository.countByNombre(request.getNombre())
                .flatMap(count -> {
                    if (count > 0) {
                        return Mono.error(new RuntimeException("El nombre del aula ya existe"));
                    }
                    
                    Aula aula = new Aula();
                    aula.setNombre(request.getNombre());
                    aula.setNivel(request.getNivel());
                    aula.setCapacidad(request.getCapacidad());
                    aula.setUbicacion(request.getUbicacion());
                    aula.setEquipamiento(request.getEquipamiento());
                    aula.setObservaciones(request.getObservaciones());
                    aula.setEstado("DISPONIBLE");
                    aula.setActivo(true);
                    aula.setFechaCreacion(LocalDateTime.now());
                    aula.setFechaActualizacion(LocalDateTime.now());
                    aula.setCreadoPor("SYSTEM");
                    
                    return aulaRepository.save(aula);
                })
                .map(this::mapToResponse);
    }

    public Mono<AulaResponse> obtenerPorId(Long id) {
        return aulaRepository.findById(id)
                .filter(Aula::getActivo)
                .map(this::mapToResponse)
                .switchIfEmpty(Mono.error(new RuntimeException("Aula no encontrada")));
    }

    public Flux<AulaResponse> listarTodos() {
        return aulaRepository.findAllActivos()
                .map(this::mapToResponse);
    }

    public Mono<AulaResponse> actualizar(Long id, AulaRequest request) {
        return aulaRepository.findById(id)
                .filter(Aula::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Aula no encontrada")))
                .flatMap(aula -> {
                    // Verificar si el nombre ya existe en otra aula
                    return aulaRepository.countByNombre(request.getNombre())
                            .flatMap(count -> {
                                if (count > 0 && !aula.getNombre().equals(request.getNombre())) {
                                    return Mono.error(new RuntimeException("El nombre del aula ya existe"));
                                }
                                
                                aula.setNombre(request.getNombre());
                                aula.setNivel(request.getNivel());
                                aula.setCapacidad(request.getCapacidad());
                                aula.setUbicacion(request.getUbicacion());
                                aula.setEquipamiento(request.getEquipamiento());
                                aula.setObservaciones(request.getObservaciones());
                                aula.setFechaActualizacion(LocalDateTime.now());
                                aula.setActualizadoPor("SYSTEM");
                                
                                return aulaRepository.save(aula);
                            });
                })
                .map(this::mapToResponse);
    }

    public Mono<Void> eliminarLogico(Long id) {
        return aulaRepository.findById(id)
                .filter(Aula::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Aula no encontrada")))
                .flatMap(aula -> {
                    aula.setActivo(false);
                    aula.setFechaEliminacion(LocalDateTime.now());
                    aula.setEliminadoPor("SYSTEM");
                    return aulaRepository.save(aula);
                })
                .then();
    }

    public Flux<AulaResponse> listarEliminadas() {
        return aulaRepository.findAllEliminados()
                .map(this::mapToResponse);
    }

    public Mono<AulaResponse> restaurar(Long id) {
        return aulaRepository.findById(id)
                .filter(aula -> !aula.getActivo())
                .switchIfEmpty(Mono.error(new RuntimeException("Aula no encontrada o ya está activa")))
                .flatMap(aula -> {
                    aula.setActivo(true);
                    aula.setFechaEliminacion(null);
                    aula.setEliminadoPor(null);
                    aula.setFechaActualizacion(LocalDateTime.now());
                    aula.setActualizadoPor("SYSTEM");
                    return aulaRepository.save(aula);
                })
                .map(this::mapToResponse);
    }

    public Flux<AulaResponse> listarPorNivel(String nivel) {
        return aulaRepository.findByNivel(nivel)
                .map(this::mapToResponse);
    }

    public Flux<AulaResponse> listarPorEstado(String estado) {
        return aulaRepository.findByEstado(estado)
                .map(this::mapToResponse);
    }

    public Flux<AulaResponse> listarPorCapacidadMinima(Integer capacidad) {
        return aulaRepository.findByCapacidadMinima(capacidad)
                .map(this::mapToResponse);
    }

    private AulaResponse mapToResponse(Aula aula) {
        return new AulaResponse(
                aula.getId(),
                aula.getNombre(),
                aula.getNivel(),
                aula.getCapacidad(),
                aula.getUbicacion(),
                aula.getEstado(),
                aula.getEquipamiento(),
                aula.getObservaciones(),
                aula.getActivo(),
                aula.getFechaCreacion(),
                aula.getFechaActualizacion()
        );
    }
} 