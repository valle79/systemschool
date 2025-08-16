-- Tabla de documentos
CREATE TABLE IF NOT EXISTS documentos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(50) NOT NULL UNIQUE,
    tipo VARCHAR(30) NOT NULL,
    asunto VARCHAR(200) NOT NULL,
    fecha DATE NOT NULL,
    destinatario VARCHAR(100) NOT NULL,
    estado VARCHAR(20) DEFAULT 'BORRADOR',
    contenido CLOB,
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_eliminacion TIMESTAMP NULL,
    creado_por VARCHAR(50) DEFAULT 'SYSTEM',
    actualizado_por VARCHAR(50) DEFAULT 'SYSTEM',
    eliminado_por VARCHAR(50) NULL
);

-- Índices
CREATE INDEX IF NOT EXISTS idx_documentos_numero ON documentos(numero);
CREATE INDEX IF NOT EXISTS idx_documentos_tipo ON documentos(tipo);
CREATE INDEX IF NOT EXISTS idx_documentos_estado ON documentos(estado);
CREATE INDEX IF NOT EXISTS idx_documentos_activo ON documentos(activo);

-- Datos iniciales
MERGE INTO documentos (numero, tipo, asunto, fecha, destinatario, estado, contenido, activo, creado_por)
KEY(numero)
VALUES 
('OF-IEI-452-2024-001', 'Oficio', 'Solicitud de materiales educativos', CURRENT_DATE, 'UGEL 05', 'ENVIADO', 'Contenido del oficio', true, 'SYSTEM'); 