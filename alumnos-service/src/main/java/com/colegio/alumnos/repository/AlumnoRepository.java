package com.colegio.alumnos.repository;

import com.colegio.alumnos.entity.Alumno;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface AlumnoRepository extends ReactiveCrudRepository<Alumno, Long> {

    @Query("SELECT * FROM alumnos WHERE dni = :dni AND activo = true")
    Mono<Alumno> findByDni(String dni);

    @Query("SELECT * FROM alumnos WHERE activo = true")
    Flux<Alumno> findAllActivos();

    @Query("SELECT * FROM alumnos WHERE activo = false")
    Flux<Alumno> findAllEliminados();

    @Query("SELECT * FROM alumnos WHERE nivel = :nivel AND activo = true")
    Flux<Alumno> findByNivel(String nivel);

    @Query("SELECT * FROM alumnos WHERE aula = :aula AND activo = true")
    Flux<Alumno> findByAula(String aula);

    @Query("SELECT * FROM alumnos WHERE edad = :edad AND activo = true")
    Flux<Alumno> findByEdad(Integer edad);

    @Query("SELECT * FROM alumnos WHERE estado = :estado AND activo = true")
    Flux<Alumno> findByEstado(String estado);

    @Query("SELECT COUNT(*) FROM alumnos WHERE dni = :dni AND activo = true")
    Mono<Long> countByDni(String dni);

    @Query("SELECT COUNT(*) FROM alumnos WHERE aula = :aula AND activo = true")
    Mono<Long> countByAula(String aula);
} 