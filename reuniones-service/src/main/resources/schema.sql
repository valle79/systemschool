-- Tabla de reuniones
CREATE TABLE IF NOT EXISTS reuniones (
	id BIGINT AUTO_INCREMENT PRIMARY KEY,
	titulo VARCHAR(150) NOT NULL,
	tipo VARCHAR(50) NOT NULL,
	descripcion VARCHAR(500),
	fecha DATE NOT NULL,
	hora_inicio TIME NOT NULL,
	hora_fin TIME NOT NULL,
	lugar VARCHAR(100) NOT NULL,
	estado VARCHAR(20) DEFAULT 'PROGRAMADA',
	organizador VARCHAR(100),
	participantes VARCHAR(1000),
	agenda CLOB,
	acuerdos CLOB,
	observaciones VARCHAR(1000),
	activo BOOLEAN DEFAULT TRUE,
	fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	fecha_eliminacion TIMESTAMP NULL,
	creado_por VARCHAR(50) DEFAULT 'SYSTEM',
	actualizado_por VARCHAR(50) DEFAULT 'SYSTEM',
	eliminado_por VARCHAR(50) NULL
);

-- Índices
CREATE INDEX IF NOT EXISTS idx_reuniones_fecha ON reuniones(fecha);
CREATE INDEX IF NOT EXISTS idx_reuniones_tipo ON reuniones(tipo);
CREATE INDEX IF NOT EXISTS idx_reuniones_estado ON reuniones(estado);
CREATE INDEX IF NOT EXISTS idx_reuniones_activo ON reuniones(activo);

-- Datos iniciales
INSERT INTO reuniones (titulo, tipo, descripcion, fecha, hora_inicio, hora_fin, lugar, estado, organizador, activo, creado_por)
VALUES ('Reunion de docentes', 'DOCENTES', 'Planificacion mensual', CURRENT_DATE, '08:00:00', '10:00:00', 'Sala de reuniones', 'PROGRAMADA', 'Direccion', true, 'SYSTEM'); 