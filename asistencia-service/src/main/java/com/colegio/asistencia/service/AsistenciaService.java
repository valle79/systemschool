package com.colegio.asistencia.service;

import com.colegio.asistencia.dto.AsistenciaRequest;
import com.colegio.asistencia.dto.AsistenciaResponse;
import com.colegio.asistencia.entity.Asistencia;
import com.colegio.asistencia.repository.AsistenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class AsistenciaService {

    private final AsistenciaRepository asistenciaRepository;

    @Autowired
    public AsistenciaService(AsistenciaRepository asistenciaRepository) {
        this.asistenciaRepository = asistenciaRepository;
    }

    public Mono<AsistenciaResponse> crear(AsistenciaRequest request) {
        return asistenciaRepository.countByAlumnoIdAndFecha(request.getAlumnoId(), request.getFecha())
                .flatMap(count -> {
                    if (count > 0) {
                        return Mono.error(new RuntimeException("Ya existe un registro de asistencia para este alumno en esta fecha"));
                    }
                    
                    Asistencia asistencia = new Asistencia();
                    asistencia.setAlumnoId(request.getAlumnoId());
                    asistencia.setNombreAlumno(request.getNombreAlumno());
                    asistencia.setApellidosAlumno(request.getApellidosAlumno());
                    asistencia.setAula(request.getAula());
                    asistencia.setFecha(request.getFecha());
                    asistencia.setHoraEntrada(request.getHoraEntrada());
                    asistencia.setHoraSalida(request.getHoraSalida());
                    asistencia.setEstado(request.getEstado());
                    asistencia.setObservaciones(request.getObservaciones());
                    asistencia.setJustificacion(request.getJustificacion());
                    asistencia.setRegistradoPor(request.getRegistradoPor() != null ? request.getRegistradoPor() : "SYSTEM");
                    asistencia.setActivo(true);
                    asistencia.setFechaCreacion(LocalDateTime.now());
                    asistencia.setFechaActualizacion(LocalDateTime.now());
                    asistencia.setCreadoPor("SYSTEM");
                    
                    return asistenciaRepository.save(asistencia);
                })
                .map(this::mapToResponse);
    }

    public Mono<AsistenciaResponse> obtenerPorId(Long id) {
        return asistenciaRepository.findById(id)
                .filter(Asistencia::getActivo)
                .map(this::mapToResponse)
                .switchIfEmpty(Mono.error(new RuntimeException("Asistencia no encontrada")));
    }

    public Flux<AsistenciaResponse> listarTodos() {
        return asistenciaRepository.findAllActivos()
                .map(this::mapToResponse);
    }

    public Mono<AsistenciaResponse> actualizar(Long id, AsistenciaRequest request) {
        return asistenciaRepository.findById(id)
                .filter(Asistencia::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Asistencia no encontrada")))
                .flatMap(asistencia -> {
                    // Verificar si ya existe otro registro para el mismo alumno en la misma fecha
                    return asistenciaRepository.countByAlumnoIdAndFecha(request.getAlumnoId(), request.getFecha())
                            .flatMap(count -> {
                                if (count > 0 && !asistencia.getAlumnoId().equals(request.getAlumnoId()) || 
                                    !asistencia.getFecha().equals(request.getFecha())) {
                                    return Mono.error(new RuntimeException("Ya existe un registro de asistencia para este alumno en esta fecha"));
                                }
                                
                                asistencia.setAlumnoId(request.getAlumnoId());
                                asistencia.setNombreAlumno(request.getNombreAlumno());
                                asistencia.setApellidosAlumno(request.getApellidosAlumno());
                                asistencia.setAula(request.getAula());
                                asistencia.setFecha(request.getFecha());
                                asistencia.setHoraEntrada(request.getHoraEntrada());
                                asistencia.setHoraSalida(request.getHoraSalida());
                                asistencia.setEstado(request.getEstado());
                                asistencia.setObservaciones(request.getObservaciones());
                                asistencia.setJustificacion(request.getJustificacion());
                                asistencia.setRegistradoPor(request.getRegistradoPor() != null ? request.getRegistradoPor() : "SYSTEM");
                                asistencia.setFechaActualizacion(LocalDateTime.now());
                                asistencia.setActualizadoPor("SYSTEM");
                                
                                return asistenciaRepository.save(asistencia);
                            });
                })
                .map(this::mapToResponse);
    }

    public Mono<Void> eliminarLogico(Long id) {
        return asistenciaRepository.findById(id)
                .filter(Asistencia::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Asistencia no encontrada")))
                .flatMap(asistencia -> {
                    asistencia.setActivo(false);
                    asistencia.setFechaEliminacion(LocalDateTime.now());
                    asistencia.setEliminadoPor("SYSTEM");
                    return asistenciaRepository.save(asistencia);
                })
                .then();
    }

    public Flux<AsistenciaResponse> listarEliminadas() {
        return asistenciaRepository.findAllEliminados()
                .map(this::mapToResponse);
    }

    public Mono<AsistenciaResponse> restaurar(Long id) {
        return asistenciaRepository.findById(id)
                .filter(asistencia -> !asistencia.getActivo())
                .switchIfEmpty(Mono.error(new RuntimeException("Asistencia no encontrada o ya está activa")))
                .flatMap(asistencia -> {
                    asistencia.setActivo(true);
                    asistencia.setFechaEliminacion(null);
                    asistencia.setEliminadoPor(null);
                    asistencia.setFechaActualizacion(LocalDateTime.now());
                    asistencia.setActualizadoPor("SYSTEM");
                    return asistenciaRepository.save(asistencia);
                })
                .map(this::mapToResponse);
    }

    public Flux<AsistenciaResponse> listarPorAlumno(Long alumnoId) {
        return asistenciaRepository.findByAlumnoId(alumnoId)
                .map(this::mapToResponse);
    }

    public Flux<AsistenciaResponse> listarPorAula(String aula) {
        return asistenciaRepository.findByAula(aula)
                .map(this::mapToResponse);
    }

    public Flux<AsistenciaResponse> listarPorFecha(java.time.LocalDate fecha) {
        return asistenciaRepository.findByFecha(fecha)
                .map(this::mapToResponse);
    }

    public Flux<AsistenciaResponse> listarPorEstado(String estado) {
        return asistenciaRepository.findByEstado(estado)
                .map(this::mapToResponse);
    }

    public Flux<AsistenciaResponse> listarPorAulaYFecha(String aula, java.time.LocalDate fecha) {
        return asistenciaRepository.findByAulaAndFecha(aula, fecha)
                .map(this::mapToResponse);
    }

    private AsistenciaResponse mapToResponse(Asistencia asistencia) {
        return new AsistenciaResponse(
                asistencia.getId(),
                asistencia.getAlumnoId(),
                asistencia.getNombreAlumno(),
                asistencia.getApellidosAlumno(),
                asistencia.getAula(),
                asistencia.getFecha(),
                asistencia.getHoraEntrada(),
                asistencia.getHoraSalida(),
                asistencia.getEstado(),
                asistencia.getObservaciones(),
                asistencia.getJustificacion(),
                asistencia.getRegistradoPor(),
                asistencia.getActivo(),
                asistencia.getFechaCreacion(),
                asistencia.getFechaActualizacion()
        );
    }
} 