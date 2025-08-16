package com.colegio.calificaciones.service;

import com.colegio.calificaciones.dto.CalificacionRequest;
import com.colegio.calificaciones.dto.CalificacionResponse;
import com.colegio.calificaciones.entity.Calificacion;
import com.colegio.calificaciones.repository.CalificacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class CalificacionService {

    private final CalificacionRepository calificacionRepository;

    @Autowired
    public CalificacionService(CalificacionRepository calificacionRepository) {
        this.calificacionRepository = calificacionRepository;
    }

    public Mono<CalificacionResponse> crear(CalificacionRequest request) {
        return calificacionRepository.countByAlumnoIdAndAreaAndFechaEvaluacion(
                request.getAlumnoId(), request.getArea(), request.getFechaEvaluacion())
                .flatMap(count -> {
                    if (count > 0) {
                        return Mono.error(new RuntimeException("Ya existe una calificación para este alumno en esta área y fecha"));
                    }
                    
                    Calificacion calificacion = new Calificacion();
                    calificacion.setAlumnoId(request.getAlumnoId());
                    calificacion.setNombreAlumno(request.getNombreAlumno());
                    calificacion.setApellidosAlumno(request.getApellidosAlumno());
                    calificacion.setAula(request.getAula());
                    calificacion.setNivel(request.getNivel());
                    calificacion.setArea(request.getArea());
                    calificacion.setCompetencia(request.getCompetencia());
                    calificacion.setNota(request.getNota());
                    calificacion.setDescripcion(request.getDescripcion());
                    calificacion.setObservaciones(request.getObservaciones());
                    calificacion.setFechaEvaluacion(request.getFechaEvaluacion());
                    calificacion.setEvaluadoPor(request.getEvaluadoPor() != null ? request.getEvaluadoPor() : "SYSTEM");
                    calificacion.setActivo(true);
                    calificacion.setFechaCreacion(LocalDateTime.now());
                    calificacion.setFechaActualizacion(LocalDateTime.now());
                    calificacion.setCreadoPor("SYSTEM");
                    
                    return calificacionRepository.save(calificacion);
                })
                .map(this::mapToResponse);
    }

    public Mono<CalificacionResponse> obtenerPorId(Long id) {
        return calificacionRepository.findById(id)
                .filter(Calificacion::getActivo)
                .map(this::mapToResponse)
                .switchIfEmpty(Mono.error(new RuntimeException("Calificación no encontrada")));
    }

    public Flux<CalificacionResponse> listarTodos() {
        return calificacionRepository.findAllActivos()
                .map(this::mapToResponse);
    }

    public Mono<CalificacionResponse> actualizar(Long id, CalificacionRequest request) {
        return calificacionRepository.findById(id)
                .filter(Calificacion::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Calificación no encontrada")))
                .flatMap(calificacion -> {
                    // Verificar si ya existe otra calificación para el mismo alumno en la misma área y fecha
                    return calificacionRepository.countByAlumnoIdAndAreaAndFechaEvaluacion(
                            request.getAlumnoId(), request.getArea(), request.getFechaEvaluacion())
                            .flatMap(count -> {
                                if (count > 0 && !calificacion.getAlumnoId().equals(request.getAlumnoId()) ||
                                    !calificacion.getArea().equals(request.getArea()) ||
                                    !calificacion.getFechaEvaluacion().equals(request.getFechaEvaluacion())) {
                                    return Mono.error(new RuntimeException("Ya existe una calificación para este alumno en esta área y fecha"));
                                }
                                
                                calificacion.setAlumnoId(request.getAlumnoId());
                                calificacion.setNombreAlumno(request.getNombreAlumno());
                                calificacion.setApellidosAlumno(request.getApellidosAlumno());
                                calificacion.setAula(request.getAula());
                                calificacion.setNivel(request.getNivel());
                                calificacion.setArea(request.getArea());
                                calificacion.setCompetencia(request.getCompetencia());
                                calificacion.setNota(request.getNota());
                                calificacion.setDescripcion(request.getDescripcion());
                                calificacion.setObservaciones(request.getObservaciones());
                                calificacion.setFechaEvaluacion(request.getFechaEvaluacion());
                                calificacion.setEvaluadoPor(request.getEvaluadoPor() != null ? request.getEvaluadoPor() : "SYSTEM");
                                calificacion.setFechaActualizacion(LocalDateTime.now());
                                calificacion.setActualizadoPor("SYSTEM");
                                
                                return calificacionRepository.save(calificacion);
                            });
                })
                .map(this::mapToResponse);
    }

    public Mono<Void> eliminarLogico(Long id) {
        return calificacionRepository.findById(id)
                .filter(Calificacion::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Calificación no encontrada")))
                .flatMap(calificacion -> {
                    calificacion.setActivo(false);
                    calificacion.setFechaEliminacion(LocalDateTime.now());
                    calificacion.setEliminadoPor("SYSTEM");
                    return calificacionRepository.save(calificacion);
                })
                .then();
    }

    public Flux<CalificacionResponse> listarEliminadas() {
        return calificacionRepository.findAllEliminados()
                .map(this::mapToResponse);
    }

    public Mono<CalificacionResponse> restaurar(Long id) {
        return calificacionRepository.findById(id)
                .filter(calificacion -> !calificacion.getActivo())
                .switchIfEmpty(Mono.error(new RuntimeException("Calificación no encontrada o ya está activa")))
                .flatMap(calificacion -> {
                    calificacion.setActivo(true);
                    calificacion.setFechaEliminacion(null);
                    calificacion.setEliminadoPor(null);
                    calificacion.setFechaActualizacion(LocalDateTime.now());
                    calificacion.setActualizadoPor("SYSTEM");
                    return calificacionRepository.save(calificacion);
                })
                .map(this::mapToResponse);
    }

    public Flux<CalificacionResponse> listarPorAlumno(Long alumnoId) {
        return calificacionRepository.findByAlumnoId(alumnoId)
                .map(this::mapToResponse);
    }

    public Flux<CalificacionResponse> listarPorAula(String aula) {
        return calificacionRepository.findByAula(aula)
                .map(this::mapToResponse);
    }

    public Flux<CalificacionResponse> listarPorArea(String area) {
        return calificacionRepository.findByArea(area)
                .map(this::mapToResponse);
    }

    public Flux<CalificacionResponse> listarPorNota(String nota) {
        return calificacionRepository.findByNota(nota)
                .map(this::mapToResponse);
    }

    public Flux<CalificacionResponse> listarPorFechaEvaluacion(java.time.LocalDate fechaEvaluacion) {
        return calificacionRepository.findByFechaEvaluacion(fechaEvaluacion)
                .map(this::mapToResponse);
    }

    public Flux<CalificacionResponse> listarPorAlumnoYArea(Long alumnoId, String area) {
        return calificacionRepository.findByAlumnoIdAndArea(alumnoId, area)
                .map(this::mapToResponse);
    }

    public Flux<CalificacionResponse> listarPorAulaYArea(String aula, String area) {
        return calificacionRepository.findByAulaAndArea(aula, area)
                .map(this::mapToResponse);
    }

    public Flux<CalificacionResponse> listarPorAlumnoYFechaEvaluacion(Long alumnoId, java.time.LocalDate fechaEvaluacion) {
        return calificacionRepository.findByAlumnoIdAndFechaEvaluacion(alumnoId, fechaEvaluacion)
                .map(this::mapToResponse);
    }

    private CalificacionResponse mapToResponse(Calificacion calificacion) {
        return new CalificacionResponse(
                calificacion.getId(),
                calificacion.getAlumnoId(),
                calificacion.getNombreAlumno(),
                calificacion.getApellidosAlumno(),
                calificacion.getAula(),
                calificacion.getNivel(),
                calificacion.getArea(),
                calificacion.getCompetencia(),
                calificacion.getNota(),
                calificacion.getDescripcion(),
                calificacion.getObservaciones(),
                calificacion.getFechaEvaluacion(),
                calificacion.getEvaluadoPor(),
                calificacion.getActivo(),
                calificacion.getFechaCreacion(),
                calificacion.getFechaActualizacion()
        );
    }
} 