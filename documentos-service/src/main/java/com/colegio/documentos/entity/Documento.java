package com.colegio.documentos.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Table("documentos")
public class Documento {

	@Id
	private Long id;
	private String numero;
	private String tipo; // Oficio, Memorándum, Resolución, Comunicado
	private String asunto;
	private LocalDate fecha;
	private String destinatario;
	private String estado; // Borrador, Enviado, Aprobado, Archivado
	private String contenido;

	// Eliminación lógica y auditoría
	private Boolean activo = true;
	private LocalDateTime fechaCreacion;
	private LocalDateTime fechaActualizacion;
	private LocalDateTime fechaEliminacion;
	private String creadoPor;
	private String actualizadoPor;
	private String eliminadoPor;

	public Documento() {
		this.fechaCreacion = LocalDateTime.now();
		this.fechaActualizacion = LocalDateTime.now();
		this.estado = "BORRADOR";
	}

	// Getters y Setters
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public String getNumero() { return numero; }
	public void setNumero(String numero) { this.numero = numero; }

	public String getTipo() { return tipo; }
	public void setTipo(String tipo) { this.tipo = tipo; }

	public String getAsunto() { return asunto; }
	public void setAsunto(String asunto) { this.asunto = asunto; }

	public LocalDate getFecha() { return fecha; }
	public void setFecha(LocalDate fecha) { this.fecha = fecha; }

	public String getDestinatario() { return destinatario; }
	public void setDestinatario(String destinatario) { this.destinatario = destinatario; }

	public String getEstado() { return estado; }
	public void setEstado(String estado) { this.estado = estado; }

	public String getContenido() { return contenido; }
	public void setContenido(String contenido) { this.contenido = contenido; }

	public Boolean getActivo() { return activo; }
	public void setActivo(Boolean activo) { this.activo = activo; }

	public LocalDateTime getFechaCreacion() { return fechaCreacion; }
	public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

	public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
	public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }

	public LocalDateTime getFechaEliminacion() { return fechaEliminacion; }
	public void setFechaEliminacion(LocalDateTime fechaEliminacion) { this.fechaEliminacion = fechaEliminacion; }

	public String getCreadoPor() { return creadoPor; }
	public void setCreadoPor(String creadoPor) { this.creadoPor = creadoPor; }

	public String getActualizadoPor() { return actualizadoPor; }
	public void setActualizadoPor(String actualizadoPor) { this.actualizadoPor = actualizadoPor; }

	public String getEliminadoPor() { return eliminadoPor; }
	public void setEliminadoPor(String eliminadoPor) { this.eliminadoPor = eliminadoPor; }
} 