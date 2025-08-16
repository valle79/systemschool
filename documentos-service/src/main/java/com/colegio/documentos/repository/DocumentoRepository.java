package com.colegio.documentos.repository;

import com.colegio.documentos.entity.Documento;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface DocumentoRepository extends ReactiveCrudRepository<Documento, Long> {

	@Query("SELECT * FROM documentos WHERE numero = :numero AND activo = true")
	Mono<Documento> findByNumero(String numero);

	@Query("SELECT * FROM documentos WHERE activo = true")
	Flux<Documento> findAllActivos();

	@Query("SELECT * FROM documentos WHERE activo = false")
	Flux<Documento> findAllEliminados();

	@Query("SELECT * FROM documentos WHERE tipo = :tipo AND activo = true")
	Flux<Documento> findByTipo(String tipo);

	@Query("SELECT * FROM documentos WHERE estado = :estado AND activo = true")
	Flux<Documento> findByEstado(String estado);

	@Query("SELECT * FROM documentos WHERE fecha = :fecha AND activo = true")
	Flux<Documento> findByFecha(java.time.LocalDate fecha);

	@Query("SELECT COUNT(*) FROM documentos WHERE numero = :numero AND activo = true")
	Mono<Long> countByNumero(String numero);
} 