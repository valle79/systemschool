package com.colegio.aulas.repository;

import com.colegio.aulas.entity.Aula;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface AulaRepository extends ReactiveCrudRepository<Aula, Long> {

    @Query("SELECT * FROM aulas WHERE nombre = :nombre AND activo = true")
    Mono<Aula> findByNombre(String nombre);

    @Query("SELECT * FROM aulas WHERE activo = true")
    Flux<Aula> findAllActivos();

    @Query("SELECT * FROM aulas WHERE activo = false")
    Flux<Aula> findAllEliminados();

    @Query("SELECT * FROM aulas WHERE nivel = :nivel AND activo = true")
    Flux<Aula> findByNivel(String nivel);

    @Query("SELECT * FROM aulas WHERE estado = :estado AND activo = true")
    Flux<Aula> findByEstado(String estado);

    @Query("SELECT * FROM aulas WHERE capacidad >= :capacidad AND activo = true")
    Flux<Aula> findByCapacidadMinima(Integer capacidad);

    @Query("SELECT COUNT(*) FROM aulas WHERE nombre = :nombre AND activo = true")
    Mono<Long> countByNombre(String nombre);
} 