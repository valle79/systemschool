package com.colegio.profesores.service;

import com.colegio.profesores.dto.ProfesorRequest;
import com.colegio.profesores.dto.ProfesorResponse;
import com.colegio.profesores.entity.Profesor;
import com.colegio.profesores.repository.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class ProfesorService {

    private final ProfesorRepository profesorRepository;

    @Autowired
    public ProfesorService(ProfesorRepository profesorRepository) {
        this.profesorRepository = profesorRepository;
    }

    public Mono<ProfesorResponse> crear(ProfesorRequest request) {
        return profesorRepository.countByDni(request.getDni())
                .flatMap(count -> {
                    if (count > 0) {
                        return Mono.error(new RuntimeException("El DNI ya existe"));
                    }
                    if (request.getEmail() != null && !request.getEmail().isEmpty()) {
                        return profesorRepository.countByEmail(request.getEmail());
                    }
                    return Mono.just(0L);
                })
                .flatMap(count -> {
                    if (count > 0) {
                        return Mono.error(new RuntimeException("El email ya existe"));
                    }
                    
                    Profesor profesor = new Profesor();
                    profesor.setNombre(request.getNombre());
                    profesor.setApellidos(request.getApellidos());
                    profesor.setDni(request.getDni());
                    profesor.setEspecialidad(request.getEspecialidad());
                    profesor.setGrado(request.getGrado());
                    profesor.setAula(request.getAula());
                    profesor.setEmail(request.getEmail());
                    profesor.setTelefono(request.getTelefono());
                    profesor.setDireccion(request.getDireccion());
                    profesor.setEstado("ACTIVO");
                    profesor.setActivo(true);
                    profesor.setFechaCreacion(LocalDateTime.now());
                    profesor.setFechaActualizacion(LocalDateTime.now());
                    profesor.setCreadoPor("SYSTEM");
                    
                    return profesorRepository.save(profesor);
                })
                .map(this::mapToResponse);
    }

    public Mono<ProfesorResponse> obtenerPorId(Long id) {
        return profesorRepository.findById(id)
                .filter(Profesor::getActivo)
                .map(this::mapToResponse)
                .switchIfEmpty(Mono.error(new RuntimeException("Profesor no encontrado")));
    }

    public Flux<ProfesorResponse> listarTodos() {
        return profesorRepository.findAllActivos()
                .map(this::mapToResponse);
    }

    public Mono<ProfesorResponse> actualizar(Long id, ProfesorRequest request) {
        return profesorRepository.findById(id)
                .filter(Profesor::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Profesor no encontrado")))
                .flatMap(profesor -> {
                    // Verificar si el DNI ya existe en otro profesor
                    return profesorRepository.countByDni(request.getDni())
                            .flatMap(count -> {
                                if (count > 0 && !profesor.getDni().equals(request.getDni())) {
                                    return Mono.error(new RuntimeException("El DNI ya existe"));
                                }
                                if (request.getEmail() != null && !request.getEmail().isEmpty()) {
                                    return profesorRepository.countByEmail(request.getEmail());
                                }
                                return Mono.just(0L);
                            })
                            .flatMap(count -> {
                                if (count > 0 && !request.getEmail().equals(profesor.getEmail())) {
                                    return Mono.error(new RuntimeException("El email ya existe"));
                                }
                                
                                profesor.setNombre(request.getNombre());
                                profesor.setApellidos(request.getApellidos());
                                profesor.setDni(request.getDni());
                                profesor.setEspecialidad(request.getEspecialidad());
                                profesor.setGrado(request.getGrado());
                                profesor.setAula(request.getAula());
                                profesor.setEmail(request.getEmail());
                                profesor.setTelefono(request.getTelefono());
                                profesor.setDireccion(request.getDireccion());
                                profesor.setFechaActualizacion(LocalDateTime.now());
                                profesor.setActualizadoPor("SYSTEM");
                                
                                return profesorRepository.save(profesor);
                            });
                })
                .map(this::mapToResponse);
    }

    public Mono<Void> eliminarLogico(Long id) {
        return profesorRepository.findById(id)
                .filter(Profesor::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Profesor no encontrado")))
                .flatMap(profesor -> {
                    profesor.setActivo(false);
                    profesor.setFechaEliminacion(LocalDateTime.now());
                    profesor.setEliminadoPor("SYSTEM");
                    return profesorRepository.save(profesor);
                })
                .then();
    }

    public Flux<ProfesorResponse> listarEliminados() {
        return profesorRepository.findAllEliminados()
                .map(this::mapToResponse);
    }

    public Mono<ProfesorResponse> restaurar(Long id) {
        return profesorRepository.findById(id)
                .filter(profesor -> !profesor.getActivo())
                .switchIfEmpty(Mono.error(new RuntimeException("Profesor no encontrado o ya está activo")))
                .flatMap(profesor -> {
                    profesor.setActivo(true);
                    profesor.setFechaEliminacion(null);
                    profesor.setEliminadoPor(null);
                    profesor.setFechaActualizacion(LocalDateTime.now());
                    profesor.setActualizadoPor("SYSTEM");
                    return profesorRepository.save(profesor);
                })
                .map(this::mapToResponse);
    }

    public Flux<ProfesorResponse> listarPorAula(String aula) {
        return profesorRepository.findByAula(aula)
                .map(this::mapToResponse);
    }

    public Flux<ProfesorResponse> listarPorEspecialidad(String especialidad) {
        return profesorRepository.findByEspecialidad(especialidad)
                .map(this::mapToResponse);
    }

    private ProfesorResponse mapToResponse(Profesor profesor) {
        return new ProfesorResponse(
                profesor.getId(),
                profesor.getNombre(),
                profesor.getApellidos(),
                profesor.getDni(),
                profesor.getEspecialidad(),
                profesor.getGrado(),
                profesor.getAula(),
                profesor.getEstado(),
                profesor.getEmail(),
                profesor.getTelefono(),
                profesor.getDireccion(),
                profesor.getActivo(),
                profesor.getFechaCreacion(),
                profesor.getFechaActualizacion()
        );
    }
} 