package com.colegio.auth.controller;

import com.colegio.auth.dto.LoginRequest;
import com.colegio.auth.dto.LoginResponse;
import com.colegio.auth.dto.UsuarioRequest;
import com.colegio.auth.dto.UsuarioResponse;
import com.colegio.auth.service.AuthService;
import com.colegio.auth.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticación", description = "Endpoints para autenticación y gestión de usuarios")
public class AuthController {

    private final AuthService authService;
    private final UsuarioService usuarioService;

    public AuthController(AuthService authService, UsuarioService usuarioService) {
        this.authService = authService;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión", description = "Autentica un usuario y retorna un token JWT")
    public Mono<ResponseEntity<LoginResponse>> login(@Valid @RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest)
                .map(ResponseEntity::ok);
    }

    // CRUD de Usuarios
    @PostMapping("/usuarios")
    @Operation(summary = "Crear usuario", description = "Crea un nuevo usuario")
    public Mono<ResponseEntity<UsuarioResponse>> crearUsuario(@Valid @RequestBody UsuarioRequest request) {
        return usuarioService.crear(request)
                .map(usuario -> ResponseEntity.status(HttpStatus.CREATED).body(usuario));
    }

    @GetMapping("/usuarios/{id}")
    @Operation(summary = "Obtener usuario por ID", description = "Obtiene un usuario por su ID")
    public Mono<ResponseEntity<UsuarioResponse>> obtenerUsuario(@PathVariable Long id) {
        return usuarioService.obtenerPorId(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/usuarios")
    @Operation(summary = "Listar usuarios", description = "Lista todos los usuarios activos")
    public Flux<UsuarioResponse> listarUsuarios() {
        return usuarioService.listarTodos();
    }

    @PutMapping("/usuarios/{id}")
    @Operation(summary = "Actualizar usuario", description = "Actualiza un usuario existente")
    public Mono<ResponseEntity<UsuarioResponse>> actualizarUsuario(@PathVariable Long id, 
                                                                  @Valid @RequestBody UsuarioRequest request) {
        return usuarioService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/usuarios/{id}")
    @Operation(summary = "Eliminar usuario", description = "Elimina lógicamente un usuario")
    public Mono<ResponseEntity<Void>> eliminarUsuario(@PathVariable Long id) {
        return usuarioService.eliminarLogico(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

    @GetMapping("/usuarios/eliminados")
    @Operation(summary = "Listar usuarios eliminados", description = "Lista todos los usuarios eliminados")
    public Flux<UsuarioResponse> listarUsuariosEliminados() {
        return usuarioService.listarEliminados();
    }

    @PostMapping("/usuarios/{id}/restaurar")
    @Operation(summary = "Restaurar usuario", description = "Restaura un usuario eliminado")
    public Mono<ResponseEntity<UsuarioResponse>> restaurarUsuario(@PathVariable Long id) {
        return usuarioService.restaurar(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/usuarios/rol/{rol}")
    @Operation(summary = "Listar usuarios por rol", description = "Lista usuarios por rol específico")
    public Flux<UsuarioResponse> listarUsuariosPorRol(@PathVariable String rol) {
        return usuarioService.listarPorRol(rol);
    }

    @GetMapping("/healthz")
    @Operation(summary = "Health check", description = "Verifica el estado del servicio de autenticación")
    public Mono<ResponseEntity<String>> healthCheck() {
        return Mono.just(ResponseEntity.ok("Auth Service is running!"));
    }

    @GetMapping
    @Operation(summary = "Información del servicio", description = "Retorna información básica del servicio")
    public Mono<ResponseEntity<String>> getInfo() {
        return Mono.just(ResponseEntity.ok("Servicio de Autenticación - IEI 452 Mi Divino Niño"));
    }
} 