package com.colegio.documentos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class DocumentoRequest {

	@NotBlank(message = "El número del documento es obligatorio")
	@Size(max = 50, message = "El número no puede exceder 50 caracteres")
	private String numero;

	@NotBlank(message = "El tipo es obligatorio")
	@Size(max = 30, message = "El tipo no puede exceder 30 caracteres")
	private String tipo;

	@NotBlank(message = "El asunto es obligatorio")
	@Size(max = 200, message = "El asunto no puede exceder 200 caracteres")
	private String asunto;

	@NotNull(message = "La fecha es obligatoria")
	private LocalDate fecha;

	@NotBlank(message = "El destinatario es obligatorio")
	@Size(max = 100, message = "El destinatario no puede exceder 100 caracteres")
	private String destinatario;

	@Size(max = 20, message = "El estado no puede exceder 20 caracteres")
	private String estado;

	@Size(max = 5000, message = "El contenido no puede exceder 5000 caracteres")
	private String contenido;

	public DocumentoRequest() {}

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
} 