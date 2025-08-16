-- Tabla de aulas
CREATE TABLE IF NOT EXISTS aulas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    nivel VARCHAR(50) NOT NULL,
    capacidad INT NOT NULL,
    ubicacion VARCHAR(200) NOT NULL,
    estado VARCHAR(20) DEFAULT 'DISPONIBLE',
    equipamiento VARCHAR(500),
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
CREATE INDEX IF NOT EXISTS idx_aulas_nombre ON aulas(nombre);
CREATE INDEX IF NOT EXISTS idx_aulas_nivel ON aulas(nivel);
CREATE INDEX IF NOT EXISTS idx_aulas_estado ON aulas(estado);
CREATE INDEX IF NOT EXISTS idx_aulas_activo ON aulas(activo);
CREATE INDEX IF NOT EXISTS idx_aulas_capacidad ON aulas(capacidad);

-- Datos iniciales
MERGE INTO aulas (nombre, nivel, capacidad, ubicacion, estado, equipamiento, activo, creado_por)
KEY(nombre)
VALUES 
('Cuna A', 'Cuna', 15, 'Primer Piso - Ala Norte', 'DISPONIBLE', 'Mobiliario infantil, juguetes educativos, area de descanso', true, 'SYSTEM'),
('3 anos A', '3 anos', 20, 'Primer Piso - Ala Sur', 'DISPONIBLE', 'Mesas y sillas, pizarra, material didactico', true, 'SYSTEM'),
('4 anos A', '4 anos', 20, 'Segundo Piso - Ala Norte', 'DISPONIBLE', 'Mesas y sillas, pizarra, computadora, material didactico', true, 'SYSTEM'),
('5 anos A', '5 anos', 20, 'Segundo Piso - Ala Sur', 'DISPONIBLE', 'Mesas y sillas, pizarra, computadora, material didactico avanzado', true, 'SYSTEM'),
('Sala de Usos Multiples', 'General', 50, 'Planta Baja', 'DISPONIBLE', 'Sistema de audio, proyector, sillas plegables', true, 'SYSTEM'); 