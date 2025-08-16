-- Tabla de calificaciones
CREATE TABLE IF NOT EXISTS calificaciones (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    alumno_id BIGINT NOT NULL,
    nombre_alumno VARCHAR(100) NOT NULL,
    apellidos_alumno VARCHAR(100) NOT NULL,
    aula VARCHAR(50) NOT NULL,
    area VARCHAR(100) NOT NULL,
    nota VARCHAR(10) NOT NULL, -- A, B, C, D
    descripcion VARCHAR(500),
    fecha_evaluacion DATE NOT NULL,
    evaluado_por VARCHAR(50),
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_eliminacion TIMESTAMP NULL,
    creado_por VARCHAR(50) DEFAULT 'SYSTEM',
    actualizado_por VARCHAR(50) DEFAULT 'SYSTEM',
    eliminado_por VARCHAR(50) NULL
);

-- Índices para mejorar rendimiento
CREATE INDEX IF NOT EXISTS idx_calificaciones_alumno_id ON calificaciones(alumno_id);
CREATE INDEX IF NOT EXISTS idx_calificaciones_aula ON calificaciones(aula);
CREATE INDEX IF NOT EXISTS idx_calificaciones_area ON calificaciones(area);
CREATE INDEX IF NOT EXISTS idx_calificaciones_fecha ON calificaciones(fecha_evaluacion);
CREATE INDEX IF NOT EXISTS idx_calificaciones_activo ON calificaciones(activo);

-- Datos iniciales
INSERT INTO calificaciones (alumno_id, nombre_alumno, apellidos_alumno, aula, area, nota, descripcion, fecha_evaluacion, evaluado_por, activo, creado_por)
VALUES 
(1, 'Juan', 'Perez Garcia', '5 anos A', 'Comunicacion', 'A', 'Excelente desarrollo de habilidades comunicativas', CURRENT_DATE, 'Prof. Ana Garcia', true, 'SYSTEM'),
(2, 'Maria', 'Lopez Silva', '4 anos A', 'Matematicas', 'B', 'Buen progreso en numeros y formas', CURRENT_DATE, 'Prof. Carlos Rodriguez', true, 'SYSTEM'),
(3, 'Carlos', 'Rodriguez Torres', '3 anos A', 'Personal Social', 'A', 'Destacado en trabajo en equipo', CURRENT_DATE, 'Prof. Maria Fernandez', true, 'SYSTEM'),
(4, 'Ana', 'Garcia Flores', 'Cuna A', 'Desarrollo Motor', 'A', 'Excelente coordinacion motora', CURRENT_DATE, 'Prof. Lucia Torres', true, 'SYSTEM'); 