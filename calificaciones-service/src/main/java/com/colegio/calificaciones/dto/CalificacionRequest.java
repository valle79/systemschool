package com.colegio.calificaciones.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class CalificacionRequest {

    @NotNull(message = "El ID del alumno es obligatorio")
    private Long alumnoId;

    @NotBlank(message = "El nombre del alumno es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    private String nombreAlumno;

    @NotBlank(message = "Los apellidos del alumno son obligatorios")
    @Size(max = 100, message = "Los apellidos no pueden exceder 100 caracteres")
    private String apellidosAlumno;

    @NotBlank(message = "El aula es obligatoria")
    @Size(max = 50, message = "El aula no puede exceder 50 caracteres")
    private String aula;

    @NotBlank(message = "El nivel es obligatorio")
    @Size(max = 50, message = "El nivel no puede exceder 50 caracteres")
    private String nivel;

    @NotBlank(message = "El área es obligatoria")
    @Size(max = 100, message = "El área no puede exceder 100 caracteres")
    private String area; // COMUNICACIÓN, MATEMÁTICA, PERSONAL SOCIAL, CIENCIA Y AMBIENTE, etc.

    @NotBlank(message = "La competencia es obligatoria")
    @Size(max = 200, message = "La competencia no puede exceder 200 caracteres")
    private String competencia;

    @NotBlank(message = "La nota es obligatoria")
    @Pattern(regexp = "^[ABC]$", message = "La nota debe ser A, B o C")
    private String nota; // A, B, C

    @NotBlank(message = "La descripción es obligatoria")
    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    private String descripcion;

    @Size(max = 1000, message = "Las observaciones no pueden exceder 1000 caracteres")
    private String observaciones;

    @NotNull(message = "La fecha de evaluación es obligatoria")
    private LocalDate fechaEvaluacion;

    @Size(max = 50, message = "El evaluado por no puede exceder 50 caracteres")
    private String evaluadoPor;

    public CalificacionRequest() {}

    public CalificacionRequest(Long alumnoId, String nombreAlumno, String apellidosAlumno,
                              String aula, String nivel, String area, String competencia,
                              String nota, String descripcion, String observaciones,
                              LocalDate fechaEvaluacion, String evaluadoPor) {
        this.alumnoId = alumnoId;
        this.nombreAlumno = nombreAlumno;
        this.apellidosAlumno = apellidosAlumno;
        this.aula = aula;
        this.nivel = nivel;
        this.area = area;
        this.competencia = competencia;
        this.nota = nota;
        this.descripcion = descripcion;
        this.observaciones = observaciones;
        this.fechaEvaluacion = fechaEvaluacion;
        this.evaluadoPor = evaluadoPor;
    }

    // Getters y Setters
    public Long getAlumnoId() {
        return alumnoId;
    }

    public void setAlumnoId(Long alumnoId) {
        this.alumnoId = alumnoId;
    }

    public String getNombreAlumno() {
        return nombreAlumno;
    }

    public void setNombreAlumno(String nombreAlumno) {
        this.nombreAlumno = nombreAlumno;
    }

    public String getApellidosAlumno() {
        return apellidosAlumno;
    }

    public void setApellidosAlumno(String apellidosAlumno) {
        this.apellidosAlumno = apellidosAlumno;
    }

    public String getAula() {
        return aula;
    }

    public void setAula(String aula) {
        this.aula = aula;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCompetencia() {
        return competencia;
    }

    public void setCompetencia(String competencia) {
        this.competencia = competencia;
    }

    public String getNota() {
        return nota;
    }

    public void setNota(String nota) {
        this.nota = nota;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public LocalDate getFechaEvaluacion() {
        return fechaEvaluacion;
    }

    public void setFechaEvaluacion(LocalDate fechaEvaluacion) {
        this.fechaEvaluacion = fechaEvaluacion;
    }

    public String getEvaluadoPor() {
        return evaluadoPor;
    }

    public void setEvaluadoPor(String evaluadoPor) {
        this.evaluadoPor = evaluadoPor;
    }
} 