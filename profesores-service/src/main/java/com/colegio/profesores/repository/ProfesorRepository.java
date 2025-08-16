package com.colegio.profesores.repository;

import com.colegio.profesores.entity.Profesor;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface ProfesorRepository extends ReactiveCrudRepository<Profesor, Long> {

    @Query("SELECT * FROM profesores WHERE dni = :dni AND activo = true")
    Mono<Profesor> findByDni(String dni);

    @Query("SELECT * FROM profesores WHERE email = :email AND activo = true")
    Mono<Profesor> findByEmail(String email);

    @Query("SELECT * FROM profesores WHERE activo = true")
    Flux<Profesor> findAllActivos();

    @Query("SELECT * FROM profesores WHERE activo = false")
    Flux<Profesor> findAllEliminados();

    @Query("SELECT * FROM profesores WHERE aula = :aula AND activo = true")
    Flux<Profesor> findByAula(String aula);

    @Query("SELECT * FROM profesores WHERE especialidad = :especialidad AND activo = true")
    Flux<Profesor> findByEspecialidad(String especialidad);

    @Query("SELECT COUNT(*) FROM profesores WHERE dni = :dni AND activo = true")
    Mono<Long> countByDni(String dni);

    @Query("SELECT COUNT(*) FROM profesores WHERE email = :email AND activo = true")
    Mono<Long> countByEmail(String email);
} 