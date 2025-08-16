-- Tabla de asistencias
CREATE TABLE IF NOT EXISTS asistencias (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    alumno_id BIGINT NOT NULL,
    nombre_alumno VARCHAR(100) NOT NULL,
    apellidos_alumno VARCHAR(100) NOT NULL,
    aula VARCHAR(50) NOT NULL,
    fecha DATE NOT NULL,
    hora_entrada TIME,
    hora_salida TIME,
    estado VARCHAR(20) NOT NULL, -- ASISTIO, FALTO, TARDANZA, LICENCIA
    observaciones VARCHAR(500),
    justificacion VARCHAR(500),
    registrado_por VARCHAR(50),
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_eliminacion TIMESTAMP NULL,
    creado_por VARCHAR(50) DEFAULT 'SYSTEM',
    actualizado_por VARCHAR(50) DEFAULT 'SYSTEM',
    eliminado_por VARCHAR(50) NULL
);

-- Índices para mejorar rendimiento
CREATE INDEX IF NOT EXISTS idx_asistencias_alumno_id ON asistencias(alumno_id);
CREATE INDEX IF NOT EXISTS idx_asistencias_fecha ON asistencias(fecha);
CREATE INDEX IF NOT EXISTS idx_asistencias_aula ON asistencias(aula);
CREATE INDEX IF NOT EXISTS idx_asistencias_estado ON asistencias(estado);
CREATE INDEX IF NOT EXISTS idx_asistencias_activo ON asistencias(activo);

-- Datos iniciales
INSERT INTO asistencias (alumno_id, nombre_alumno, apellidos_alumno, aula, fecha, hora_entrada, estado, activo, creado_por)
VALUES 
(1, 'Juan', 'Perez Garcia', '5 anos A', CURRENT_DATE, '08:00:00', 'ASISTIO', true, 'SYSTEM'),
(2, 'Maria', 'Lopez Silva', '4 anos A', CURRENT_DATE, '08:15:00', 'TARDANZA', true, 'SYSTEM'),
(3, 'Carlos', 'Rodriguez Torres', '3 anos A', CURRENT_DATE, '08:00:00', 'ASISTIO', true, 'SYSTEM'),
(4, 'Ana', 'Garcia Flores', 'Cuna A', CURRENT_DATE, '08:30:00', 'ASISTIO', true, 'SYSTEM'); 