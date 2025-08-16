package com.colegio.auth.repository;

import com.colegio.auth.entity.Usuario;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface UsuarioRepository extends ReactiveCrudRepository<Usuario, Long> {

    @Query("SELECT * FROM usuarios WHERE username = :username AND activo = true")
    Mono<Usuario> findByUsername(String username);

    @Query("SELECT * FROM usuarios WHERE email = :email AND activo = true")
    Mono<Usuario> findByEmail(String email);

    @Query("SELECT * FROM usuarios WHERE activo = true")
    Flux<Usuario> findAllActivos();

    @Query("SELECT * FROM usuarios WHERE activo = false")
    Flux<Usuario> findAllEliminados();

    @Query("SELECT * FROM usuarios WHERE rol = :rol AND activo = true")
    Flux<Usuario> findByRol(String rol);

    @Query("SELECT COUNT(*) FROM usuarios WHERE username = :username AND activo = true")
    Mono<Long> countByUsername(String username);

    @Query("SELECT COUNT(*) FROM usuarios WHERE email = :email AND activo = true")
    Mono<Long> countByEmail(String email);
} 