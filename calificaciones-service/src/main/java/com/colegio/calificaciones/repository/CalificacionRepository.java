package com.colegio.calificaciones.repository;

import com.colegio.calificaciones.entity.Calificacion;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@Repository
public interface CalificacionRepository extends ReactiveCrudRepository<Calificacion, Long> {

    @Query("SELECT * FROM calificaciones WHERE activo = true")
    Flux<Calificacion> findAllActivos();

    @Query("SELECT * FROM calificaciones WHERE activo = false")
    Flux<Calificacion> findAllEliminados();

    @Query("SELECT * FROM calificaciones WHERE alumno_id = :alumnoId AND activo = true")
    Flux<Calificacion> findByAlumnoId(Long alumnoId);

    @Query("SELECT * FROM calificaciones WHERE aula = :aula AND activo = true")
    Flux<Calificacion> findByAula(String aula);

    @Query("SELECT * FROM calificaciones WHERE area = :area AND activo = true")
    Flux<Calificacion> findByArea(String area);

    @Query("SELECT * FROM calificaciones WHERE nota = :nota AND activo = true")
    Flux<Calificacion> findByNota(String nota);

    @Query("SELECT * FROM calificaciones WHERE fecha_evaluacion = :fechaEvaluacion AND activo = true")
    Flux<Calificacion> findByFechaEvaluacion(LocalDate fechaEvaluacion);

    @Query("SELECT * FROM calificaciones WHERE alumno_id = :alumnoId AND area = :area AND activo = true")
    Flux<Calificacion> findByAlumnoIdAndArea(Long alumnoId, String area);

    @Query("SELECT * FROM calificaciones WHERE aula = :aula AND area = :area AND activo = true")
    Flux<Calificacion> findByAulaAndArea(String aula, String area);

    @Query("SELECT * FROM calificaciones WHERE alumno_id = :alumnoId AND fecha_evaluacion = :fechaEvaluacion AND activo = true")
    Flux<Calificacion> findByAlumnoIdAndFechaEvaluacion(Long alumnoId, LocalDate fechaEvaluacion);

    @Query("SELECT COUNT(*) FROM calificaciones WHERE alumno_id = :alumnoId AND area = :area AND fecha_evaluacion = :fechaEvaluacion AND activo = true")
    Mono<Long> countByAlumnoIdAndAreaAndFechaEvaluacion(Long alumnoId, String area, LocalDate fechaEvaluacion);
} 