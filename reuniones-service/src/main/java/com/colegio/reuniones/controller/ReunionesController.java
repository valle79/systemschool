package com.colegio.reuniones.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/reuniones")
@Tag(name = "Reuniones", description = "Gestión de comités y reuniones")
public class ReunionesController {

    @GetMapping("/healthz")
    @Operation(summary = "Health check", description = "Verifica el estado del servicio de reuniones")
    public Mono<ResponseEntity<String>> healthCheck() {
        return Mono.just(ResponseEntity.ok("Reuniones Service is running!"));
    }

    @GetMapping
    @Operation(summary = "Información del servicio", description = "Retorna información básica del servicio")
    public Mono<ResponseEntity<String>> getInfo() {
        return Mono.just(ResponseEntity.ok("Servicio de Gestión de Reuniones - IEI 452 Mi Divino Niño"));
    }

    @GetMapping("/comites")
    @Operation(summary = "Lista de comités", description = "Retorna la lista de comités del colegio")
    public Mono<ResponseEntity<String>> getComites() {
        String comites = """
            [
                {
                    "id": 1,
                    "nombre": "CONEI",
                    "descripcion": "Consejo Educativo Institucional",
                    "presidente": "Lic. María González",
                    "miembros": 8,
                    "estado": "Activo"
                },
                {
                    "id": 2,
                    "nombre": "APAFA",
                    "descripcion": "Asociación de Padres de Familia",
                    "presidente": "Sr. Carlos Mendoza",
                    "miembros": 15,
                    "estado": "Activo"
                },
                {
                    "id": 3,
                    "nombre": "CAE",
                    "descripcion": "Comité de Administración de la Educación",
                    "presidente": "Prof. Ana García",
                    "miembros": 5,
                    "estado": "Activo"
                }
            ]
            """;
        return Mono.just(ResponseEntity.ok(comites));
    }

    @GetMapping("/agenda")
    @Operation(summary = "Agenda de reuniones", description = "Retorna la agenda de reuniones programadas")
    public Mono<ResponseEntity<String>> getAgenda() {
        String agenda = """
            [
                {
                    "id": 1,
                    "comite": "CONEI",
                    "fecha": "2024-01-20",
                    "hora": "15:00",
                    "tema": "Plan Anual de Trabajo 2024",
                    "lugar": "Sala de Reuniones",
                    "estado": "Programada"
                },
                {
                    "id": 2,
                    "comite": "APAFA",
                    "fecha": "2024-01-25",
                    "hora": "16:00",
                    "tema": "Elección de nueva directiva",
                    "lugar": "Auditorio",
                    "estado": "Programada"
                }
            ]
            """;
        return Mono.just(ResponseEntity.ok(agenda));
    }
} 