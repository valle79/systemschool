package com.colegio.auth.service;

import com.colegio.auth.dto.LoginRequest;
import com.colegio.auth.dto.LoginResponse;
import com.colegio.auth.entity.Usuario;
import com.colegio.auth.repository.UsuarioRepository;
import com.colegio.auth.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class AuthService {

    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AuthService(JwtUtil jwtUtil, UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.jwtUtil = jwtUtil;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Mono<LoginResponse> login(LoginRequest loginRequest) {
        return usuarioRepository.findByUsername(loginRequest.getUsername())
                .filter(usuario -> passwordEncoder.matches(loginRequest.getPassword(), usuario.getPassword()))
                .map(usuario -> {
                    String token = jwtUtil.generateToken(usuario.getUsername());
                    return new LoginResponse(token, usuario.getUsername(), usuario.getRol());
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Credenciales inválidas")));
    }
} 