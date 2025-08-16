-- Tabla de profesores
CREATE TABLE IF NOT EXISTS profesores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    dni VARCHAR(8) NOT NULL UNIQUE,
    especialidad VARCHAR(100) NOT NULL,
    grado VARCHAR(50) NOT NULL,
    aula VARCHAR(50) NOT NULL,
    estado VARCHAR(20) DEFAULT 'ACTIVO',
    email VARCHAR(100) UNIQUE,
    telefono VARCHAR(9),
    direccion VARCHAR(200),
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_eliminacion TIMESTAMP NULL,
    creado_por VARCHAR(50) DEFAULT 'SYSTEM',
    actualizado_por VARCHAR(50) DEFAULT 'SYSTEM',
    eliminado_por VARCHAR(50) NULL
);

-- Índices para mejorar rendimiento
CREATE INDEX IF NOT EXISTS idx_profesores_dni ON profesores(dni);
CREATE INDEX IF NOT EXISTS idx_profesores_email ON profesores(email);
CREATE INDEX IF NOT EXISTS idx_profesores_activo ON profesores(activo);
CREATE INDEX IF NOT EXISTS idx_profesores_aula ON profesores(aula);
CREATE INDEX IF NOT EXISTS idx_profesores_especialidad ON profesores(especialidad);

-- Datos iniciales
MERGE INTO profesores (nombre, apellidos, dni, especialidad, grado, aula, estado, email, telefono, activo, creado_por)
KEY(dni)
VALUES 
('Ana', 'Garcia Lopez', '12345678', 'Educacion Inicial', 'Licenciada', 'Cuna A', 'ACTIVO', 'ana.garcia@colegio452.edu.pe', '999888777', true, 'SYSTEM'),
('Carlos', 'Rodriguez Perez', '87654321', 'Educacion Inicial', 'Licenciado', '3 anos A', 'ACTIVO', 'carlos.rodriguez@colegio452.edu.pe', '999888776', true, 'SYSTEM'),
('Maria', 'Fernandez Silva', '11223344', 'Educacion Inicial', 'Licenciada', '4 anos A', 'ACTIVO', 'maria.fernandez@colegio452.edu.pe', '999888775', true, 'SYSTEM'),
('Lucia', 'Torres Mendoza', '55667788', 'Educacion Inicial', 'Licenciada', '5 anos A', 'ACTIVO', 'lucia.torres@colegio452.edu.pe', '999888774', true, 'SYSTEM'); 