package com.colegio.asistencia.repository;

import com.colegio.asistencia.entity.Asistencia;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@Repository
public interface AsistenciaRepository extends ReactiveCrudRepository<Asistencia, Long> {

    @Query("SELECT * FROM asistencias WHERE activo = true")
    Flux<Asistencia> findAllActivos();

    @Query("SELECT * FROM asistencias WHERE activo = false")
    Flux<Asistencia> findAllEliminados();

    @Query("SELECT * FROM asistencias WHERE alumno_id = :alumnoId AND activo = true")
    Flux<Asistencia> findByAlumnoId(Long alumnoId);

    @Query("SELECT * FROM asistencias WHERE aula = :aula AND activo = true")
    Flux<Asistencia> findByAula(String aula);

    @Query("SELECT * FROM asistencias WHERE fecha = :fecha AND activo = true")
    Flux<Asistencia> findByFecha(LocalDate fecha);

    @Query("SELECT * FROM asistencias WHERE estado = :estado AND activo = true")
    Flux<Asistencia> findByEstado(String estado);

    @Query("SELECT * FROM asistencias WHERE alumno_id = :alumnoId AND fecha = :fecha AND activo = true")
    Mono<Asistencia> findByAlumnoIdAndFecha(Long alumnoId, LocalDate fecha);

    @Query("SELECT * FROM asistencias WHERE aula = :aula AND fecha = :fecha AND activo = true")
    Flux<Asistencia> findByAulaAndFecha(String aula, LocalDate fecha);

    @Query("SELECT COUNT(*) FROM asistencias WHERE alumno_id = :alumnoId AND fecha = :fecha AND activo = true")
    Mono<Long> countByAlumnoIdAndFecha(Long alumnoId, LocalDate fecha);
} 