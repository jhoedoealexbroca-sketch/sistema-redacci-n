CREATE DATABASE IF NOT EXISTS ventas_modernas CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ventas_modernas;

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    nombres VARCHAR(150) NOT NULL,
    apellidos VARCHAR(150) NOT NULL,
    rol ENUM('ADMIN', 'VENDEDOR', 'ANALISTA') DEFAULT 'VENDEDOR',
    activo TINYINT(1) DEFAULT 1,
    ultimo_acceso DATETIME NULL,
    creado_en DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS clientes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    documento VARCHAR(20) NOT NULL UNIQUE,
    nombres VARCHAR(150) NOT NULL,
    apellidos VARCHAR(150) NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(150),
    activo TINYINT(1) DEFAULT 1,
    creado_en DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS materiales (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(50) NOT NULL UNIQUE,
    nombre VARCHAR(150) NOT NULL,
    unidad_medida VARCHAR(20) NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    stock DECIMAL(10,2) DEFAULT 0,
    activo TINYINT(1) DEFAULT 1,
    creado_en DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS ventas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_documento VARCHAR(30) NOT NULL UNIQUE,
    cliente_id BIGINT NOT NULL,
    usuario_id BIGINT NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    total DECIMAL(10,2) NOT NULL,
    pago_efectivo DECIMAL(10,2) DEFAULT 0,
    pago_transferencia DECIMAL(10,2) DEFAULT 0,
    banco_transferencia ENUM('INTERBANK', 'BCP', 'NINGUNO') DEFAULT 'NINGUNO',
    medio_pago ENUM('EFECTIVO', 'TRANSFERENCIA', 'MIXTO') NOT NULL,
    fecha_emision DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    creado_en DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (cliente_id) REFERENCES clientes(id),
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);

CREATE TABLE IF NOT EXISTS detalles_venta (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    venta_id BIGINT NOT NULL,
    material_id BIGINT NOT NULL,
    cantidad DECIMAL(10,2) NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (venta_id) REFERENCES ventas(id),
    FOREIGN KEY (material_id) REFERENCES materiales(id)
);

CREATE TABLE IF NOT EXISTS auditoria (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    entidad VARCHAR(100) NOT NULL,
    entidad_id BIGINT NOT NULL,
    accion ENUM('CREAR', 'ACTUALIZAR', 'ELIMINAR', 'LOGIN') NOT NULL,
    usuario_id BIGINT,
    descripcion VARCHAR(255),
    creado_en DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE VIEW vw_resumen_ventas AS
SELECT
    DATE(fecha_emision) AS fecha,
    SUM(total) AS total_dia,
    SUM(pago_efectivo) AS total_efectivo,
    SUM(pago_transferencia) AS total_transferencia
FROM ventas
GROUP BY DATE(fecha_emision);

