package com.colegio.auth.service;

import com.colegio.auth.dto.UsuarioRequest;
import com.colegio.auth.dto.UsuarioResponse;
import com.colegio.auth.entity.Usuario;
import com.colegio.auth.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Mono<UsuarioResponse> crear(UsuarioRequest request) {
        return usuarioRepository.countByUsername(request.getUsername())
                .flatMap(count -> {
                    if (count > 0) {
                        return Mono.error(new RuntimeException("El username ya existe"));
                    }
                    return usuarioRepository.countByEmail(request.getEmail());
                })
                .flatMap(count -> {
                    if (count > 0) {
                        return Mono.error(new RuntimeException("El email ya existe"));
                    }
                    
                    Usuario usuario = new Usuario();
                    usuario.setUsername(request.getUsername());
                    usuario.setPassword(passwordEncoder.encode(request.getPassword()));
                    usuario.setEmail(request.getEmail());
                    usuario.setNombre(request.getNombre());
                    usuario.setApellidos(request.getApellidos());
                    usuario.setRol(request.getRol());
                    usuario.setEstado("ACTIVO");
                    usuario.setActivo(true);
                    usuario.setFechaCreacion(LocalDateTime.now());
                    usuario.setFechaActualizacion(LocalDateTime.now());
                    usuario.setCreadoPor("SYSTEM");
                    
                    return usuarioRepository.save(usuario);
                })
                .map(this::mapToResponse);
    }

    public Mono<UsuarioResponse> obtenerPorId(Long id) {
        return usuarioRepository.findById(id)
                .filter(Usuario::getActivo)
                .map(this::mapToResponse)
                .switchIfEmpty(Mono.error(new RuntimeException("Usuario no encontrado")));
    }

    public Flux<UsuarioResponse> listarTodos() {
        return usuarioRepository.findAllActivos()
                .map(this::mapToResponse);
    }

    public Mono<UsuarioResponse> actualizar(Long id, UsuarioRequest request) {
        return usuarioRepository.findById(id)
                .filter(Usuario::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Usuario no encontrado")))
                .flatMap(usuario -> {
                    // Verificar si el username ya existe en otro usuario
                    return usuarioRepository.countByUsername(request.getUsername())
                            .flatMap(count -> {
                                if (count > 0 && !usuario.getUsername().equals(request.getUsername())) {
                                    return Mono.error(new RuntimeException("El username ya existe"));
                                }
                                return usuarioRepository.countByEmail(request.getEmail());
                            })
                            .flatMap(count -> {
                                if (count > 0 && !usuario.getEmail().equals(request.getEmail())) {
                                    return Mono.error(new RuntimeException("El email ya existe"));
                                }
                                
                                usuario.setUsername(request.getUsername());
                                if (request.getPassword() != null && !request.getPassword().isEmpty()) {
                                    usuario.setPassword(passwordEncoder.encode(request.getPassword()));
                                }
                                usuario.setEmail(request.getEmail());
                                usuario.setNombre(request.getNombre());
                                usuario.setApellidos(request.getApellidos());
                                usuario.setRol(request.getRol());
                                usuario.setFechaActualizacion(LocalDateTime.now());
                                usuario.setActualizadoPor("SYSTEM");
                                
                                return usuarioRepository.save(usuario);
                            });
                })
                .map(this::mapToResponse);
    }

    public Mono<Void> eliminarLogico(Long id) {
        return usuarioRepository.findById(id)
                .filter(Usuario::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Usuario no encontrado")))
                .flatMap(usuario -> {
                    usuario.setActivo(false);
                    usuario.setFechaEliminacion(LocalDateTime.now());
                    usuario.setEliminadoPor("SYSTEM");
                    return usuarioRepository.save(usuario);
                })
                .then();
    }

    public Flux<UsuarioResponse> listarEliminados() {
        return usuarioRepository.findAllEliminados()
                .map(this::mapToResponse);
    }

    public Mono<UsuarioResponse> restaurar(Long id) {
        return usuarioRepository.findById(id)
                .filter(usuario -> !usuario.getActivo())
                .switchIfEmpty(Mono.error(new RuntimeException("Usuario no encontrado o ya está activo")))
                .flatMap(usuario -> {
                    usuario.setActivo(true);
                    usuario.setFechaEliminacion(null);
                    usuario.setEliminadoPor(null);
                    usuario.setFechaActualizacion(LocalDateTime.now());
                    usuario.setActualizadoPor("SYSTEM");
                    return usuarioRepository.save(usuario);
                })
                .map(this::mapToResponse);
    }

    public Flux<UsuarioResponse> listarPorRol(String rol) {
        return usuarioRepository.findByRol(rol)
                .map(this::mapToResponse);
    }

    private UsuarioResponse mapToResponse(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getUsername(),
                usuario.getEmail(),
                usuario.getNombre(),
                usuario.getApellidos(),
                usuario.getRol(),
                usuario.getEstado(),
                usuario.getActivo(),
                usuario.getFechaCreacion(),
                usuario.getFechaActualizacion()
        );
    }
} 