-- Tabla de alumnos
CREATE TABLE IF NOT EXISTS alumnos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    dni VARCHAR(8) NOT NULL UNIQUE,
    fecha_nacimiento DATE NOT NULL,
    edad INT,
    nivel VARCHAR(50) NOT NULL,
    aula VARCHAR(50) NOT NULL,
    estado VARCHAR(20) DEFAULT 'ACTIVO',
    direccion VARCHAR(200),
    telefono VARCHAR(9),
    email VARCHAR(100),
    nombre_padre VARCHAR(100),
    nombre_madre VARCHAR(100),
    telefono_padre VARCHAR(9),
    telefono_madre VARCHAR(9),
    observaciones VARCHAR(1000),
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_eliminacion TIMESTAMP NULL,
    creado_por VARCHAR(50) DEFAULT 'SYSTEM',
    actualizado_por VARCHAR(50) DEFAULT 'SYSTEM',
    eliminado_por VARCHAR(50) NULL
);

-- Índices para mejorar rendimiento
CREATE INDEX IF NOT EXISTS idx_alumnos_dni ON alumnos(dni);
CREATE INDEX IF NOT EXISTS idx_alumnos_nivel ON alumnos(nivel);
CREATE INDEX IF NOT EXISTS idx_alumnos_aula ON alumnos(aula);
CREATE INDEX IF NOT EXISTS idx_alumnos_activo ON alumnos(activo);
CREATE INDEX IF NOT EXISTS idx_alumnos_estado ON alumnos(estado);

-- Datos iniciales
MERGE INTO alumnos (nombre, apellidos, dni, fecha_nacimiento, edad, nivel, aula, estado, direccion, telefono, activo, creado_por)
KEY(dni)
VALUES 
('Juan', 'Perez Garcia', '12345678', '2019-03-15', 5, '5 anos', '5 anos A', 'ACTIVO', 'Av. Principal 123', '999888777', true, 'SYSTEM'),
('Maria', 'Lopez Silva', '87654321', '2020-07-22', 4, '4 anos', '4 anos A', 'ACTIVO', 'Jr. Libertad 456', '999888776', true, 'SYSTEM'),
('Carlos', 'Rodriguez Torres', '11223344', '2021-01-10', 3, '3 anos', '3 anos A', 'ACTIVO', 'Av. San Martin 789', '999888775', true, 'SYSTEM'),
('Ana', 'Garcia Flores', '55667788', '2022-11-05', 2, 'Cuna', 'Cuna A', 'ACTIVO', 'Jr. Union 321', '999888774', true, 'SYSTEM'); 