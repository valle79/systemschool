package com.colegio.colegio.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/colegio")
@Tag(name = "Colegio", description = "Gestión de datos generales del colegio")
public class ColegioController {

    @GetMapping("/healthz")
    @Operation(summary = "Health check", description = "Verifica el estado del servicio del colegio")
    public Mono<ResponseEntity<String>> healthCheck() {
        return Mono.just(ResponseEntity.ok("Colegio Service is running!"));
    }

    @GetMapping
    @Operation(summary = "Información del colegio", description = "Retorna información básica del colegio")
    public Mono<ResponseEntity<String>> getInfo() {
        return Mono.just(ResponseEntity.ok("IEI 452 Mi Divino Niño - Servicio de Gestión del Colegio"));
    }

    @GetMapping("/datos")
    @Operation(summary = "Datos del colegio", description = "Retorna los datos generales del colegio")
    public Mono<ResponseEntity<String>> getDatosColegio() {
        String datos = """
            {
                "nombre": "IEI 452 Mi Divino Niño",
                "codigo": "452",
                "direccion": "Av. Principal 123",
                "distrito": "San Juan de Lurigancho",
                "directora": "Lic. María González",
                "niveles": ["Cuna", "3 años", "4 años", "5 años"],
                "estado": "Activo"
            }
            """;
        return Mono.just(ResponseEntity.ok(datos));
    }
} 