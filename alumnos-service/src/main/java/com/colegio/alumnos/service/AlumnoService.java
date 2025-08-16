package com.colegio.alumnos.service;

import com.colegio.alumnos.dto.AlumnoRequest;
import com.colegio.alumnos.dto.AlumnoResponse;
import com.colegio.alumnos.entity.Alumno;
import com.colegio.alumnos.repository.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class AlumnoService {

    private final AlumnoRepository alumnoRepository;

    @Autowired
    public AlumnoService(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    public Mono<AlumnoResponse> crear(AlumnoRequest request) {
        return alumnoRepository.countByDni(request.getDni())
                .flatMap(count -> {
                    if (count > 0) {
                        return Mono.error(new RuntimeException("El DNI ya existe"));
                    }
                    
                    Alumno alumno = new Alumno();
                    alumno.setNombre(request.getNombre());
                    alumno.setApellidos(request.getApellidos());
                    alumno.setDni(request.getDni());
                    alumno.setFechaNacimiento(request.getFechaNacimiento());
                    alumno.setNivel(request.getNivel());
                    alumno.setAula(request.getAula());
                    alumno.setDireccion(request.getDireccion());
                    alumno.setTelefono(request.getTelefono());
                    alumno.setEmail(request.getEmail());
                    alumno.setNombrePadre(request.getNombrePadre());
                    alumno.setNombreMadre(request.getNombreMadre());
                    alumno.setTelefonoPadre(request.getTelefonoPadre());
                    alumno.setTelefonoMadre(request.getTelefonoMadre());
                    alumno.setObservaciones(request.getObservaciones());
                    alumno.setEstado("ACTIVO");
                    alumno.setActivo(true);
                    alumno.setFechaCreacion(LocalDateTime.now());
                    alumno.setFechaActualizacion(LocalDateTime.now());
                    alumno.setCreadoPor("SYSTEM");
                    
                    return alumnoRepository.save(alumno);
                })
                .map(this::mapToResponse);
    }

    public Mono<AlumnoResponse> obtenerPorId(Long id) {
        return alumnoRepository.findById(id)
                .filter(Alumno::getActivo)
                .map(this::mapToResponse)
                .switchIfEmpty(Mono.error(new RuntimeException("Alumno no encontrado")));
    }

    public Flux<AlumnoResponse> listarTodos() {
        return alumnoRepository.findAllActivos()
                .map(this::mapToResponse);
    }

    public Mono<AlumnoResponse> actualizar(Long id, AlumnoRequest request) {
        return alumnoRepository.findById(id)
                .filter(Alumno::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Alumno no encontrado")))
                .flatMap(alumno -> {
                    // Verificar si el DNI ya existe en otro alumno
                    return alumnoRepository.countByDni(request.getDni())
                            .flatMap(count -> {
                                if (count > 0 && !alumno.getDni().equals(request.getDni())) {
                                    return Mono.error(new RuntimeException("El DNI ya existe"));
                                }
                                
                                alumno.setNombre(request.getNombre());
                                alumno.setApellidos(request.getApellidos());
                                alumno.setDni(request.getDni());
                                alumno.setFechaNacimiento(request.getFechaNacimiento());
                                alumno.setNivel(request.getNivel());
                                alumno.setAula(request.getAula());
                                alumno.setDireccion(request.getDireccion());
                                alumno.setTelefono(request.getTelefono());
                                alumno.setEmail(request.getEmail());
                                alumno.setNombrePadre(request.getNombrePadre());
                                alumno.setNombreMadre(request.getNombreMadre());
                                alumno.setTelefonoPadre(request.getTelefonoPadre());
                                alumno.setTelefonoMadre(request.getTelefonoMadre());
                                alumno.setObservaciones(request.getObservaciones());
                                alumno.setFechaActualizacion(LocalDateTime.now());
                                alumno.setActualizadoPor("SYSTEM");
                                
                                return alumnoRepository.save(alumno);
                            });
                })
                .map(this::mapToResponse);
    }

    public Mono<Void> eliminarLogico(Long id) {
        return alumnoRepository.findById(id)
                .filter(Alumno::getActivo)
                .switchIfEmpty(Mono.error(new RuntimeException("Alumno no encontrado")))
                .flatMap(alumno -> {
                    alumno.setActivo(false);
                    alumno.setFechaEliminacion(LocalDateTime.now());
                    alumno.setEliminadoPor("SYSTEM");
                    return alumnoRepository.save(alumno);
                })
                .then();
    }

    public Flux<AlumnoResponse> listarEliminados() {
        return alumnoRepository.findAllEliminados()
                .map(this::mapToResponse);
    }

    public Mono<AlumnoResponse> restaurar(Long id) {
        return alumnoRepository.findById(id)
                .filter(alumno -> !alumno.getActivo())
                .switchIfEmpty(Mono.error(new RuntimeException("Alumno no encontrado o ya está activo")))
                .flatMap(alumno -> {
                    alumno.setActivo(true);
                    alumno.setFechaEliminacion(null);
                    alumno.setEliminadoPor(null);
                    alumno.setFechaActualizacion(LocalDateTime.now());
                    alumno.setActualizadoPor("SYSTEM");
                    return alumnoRepository.save(alumno);
                })
                .map(this::mapToResponse);
    }

    public Flux<AlumnoResponse> listarPorNivel(String nivel) {
        return alumnoRepository.findByNivel(nivel)
                .map(this::mapToResponse);
    }

    public Flux<AlumnoResponse> listarPorAula(String aula) {
        return alumnoRepository.findByAula(aula)
                .map(this::mapToResponse);
    }

    public Flux<AlumnoResponse> listarPorEdad(Integer edad) {
        return alumnoRepository.findByEdad(edad)
                .map(this::mapToResponse);
    }

    public Flux<AlumnoResponse> listarPorEstado(String estado) {
        return alumnoRepository.findByEstado(estado)
                .map(this::mapToResponse);
    }

    private AlumnoResponse mapToResponse(Alumno alumno) {
        return new AlumnoResponse(
                alumno.getId(),
                alumno.getNombre(),
                alumno.getApellidos(),
                alumno.getDni(),
                alumno.getFechaNacimiento(),
                alumno.getEdad(),
                alumno.getNivel(),
                alumno.getAula(),
                alumno.getEstado(),
                alumno.getDireccion(),
                alumno.getTelefono(),
                alumno.getEmail(),
                alumno.getNombrePadre(),
                alumno.getNombreMadre(),
                alumno.getTelefonoPadre(),
                alumno.getTelefonoMadre(),
                alumno.getObservaciones(),
                alumno.getActivo(),
                alumno.getFechaCreacion(),
                alumno.getFechaActualizacion()
        );
    }
} 