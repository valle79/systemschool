package com.colegio.reuniones.repository;

import com.colegio.reuniones.entity.Reunion;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@Repository
public interface ReunionRepository extends ReactiveCrudRepository<Reunion, Long> {

    @Query("SELECT * FROM reuniones WHERE activo = true")
    Flux<Reunion> findAllActivos();

    @Query("SELECT * FROM reuniones WHERE activo = false")
    Flux<Reunion> findAllEliminados();

    @Query("SELECT * FROM reuniones WHERE tipo = :tipo AND activo = true")
    Flux<Reunion> findByTipo(String tipo);

    @Query("SELECT * FROM reuniones WHERE fecha = :fecha AND activo = true")
    Flux<Reunion> findByFecha(LocalDate fecha);

    @Query("SELECT * FROM reuniones WHERE estado = :estado AND activo = true")
    Flux<Reunion> findByEstado(String estado);

    @Query("SELECT * FROM reuniones WHERE organizador = :organizador AND activo = true")
    Flux<Reunion> findByOrganizador(String organizador);

    @Query("SELECT * FROM reuniones WHERE fecha >= :fechaInicio AND fecha <= :fechaFin AND activo = true")
    Flux<Reunion> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);

    @Query("SELECT * FROM reuniones WHERE tipo = :tipo AND fecha = :fecha AND activo = true")
    Flux<Reunion> findByTipoAndFecha(String tipo, LocalDate fecha);

    @Query("SELECT * FROM reuniones WHERE estado = :estado AND fecha >= :fecha AND activo = true")
    Flux<Reunion> findByEstadoAndFechaFrom(String estado, LocalDate fecha);
} 