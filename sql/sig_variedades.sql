-- ============================================================
-- BASE DE DATOS: SIG Variedades
-- Sistema Integral de Gestion para Negocio de Variedades
-- Autor: SIG Variedades Team
-- Fecha: 2026
-- ============================================================

CREATE DATABASE IF NOT EXISTS sig_variedades
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_spanish_ci;

USE sig_variedades;

-- ------------------------------------------------------------
-- TABLA: clientes
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS clientes (
    id_cliente    INT AUTO_INCREMENT PRIMARY KEY,
    nombre        VARCHAR(100) NOT NULL,
    apellido      VARCHAR(100) NOT NULL,
    telefono      VARCHAR(20),
    correo        VARCHAR(100),
    direccion     VARCHAR(200),
    fecha_registro DATE DEFAULT (CURRENT_DATE)
);

-- ------------------------------------------------------------
-- TABLA: proveedores
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS proveedores (
    id_proveedor  INT AUTO_INCREMENT PRIMARY KEY,
    nombre        VARCHAR(150) NOT NULL,
    contacto      VARCHAR(100),
    telefono      VARCHAR(20),
    correo        VARCHAR(100),
    direccion     VARCHAR(200)
);

-- ------------------------------------------------------------
-- TABLA: productos
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS productos (
    id_producto   INT AUTO_INCREMENT PRIMARY KEY,
    nombre        VARCHAR(150) NOT NULL,
    descripcion   TEXT,
    precio_compra DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    precio_venta  DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    id_proveedor  INT,
    CONSTRAINT fk_producto_proveedor
        FOREIGN KEY (id_proveedor) REFERENCES proveedores(id_proveedor)
        ON DELETE SET NULL
);

-- ------------------------------------------------------------
-- TABLA: inventario
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS inventario (
    id_inventario INT AUTO_INCREMENT PRIMARY KEY,
    id_producto   INT NOT NULL,
    cantidad      INT NOT NULL DEFAULT 0,
    stock_minimo  INT NOT NULL DEFAULT 5,
    ultima_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_inventario_producto
        FOREIGN KEY (id_producto) REFERENCES productos(id_producto)
        ON DELETE CASCADE
);

-- ------------------------------------------------------------
-- TABLA: ventas
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS ventas (
    id_venta      INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente    INT,
    fecha_venta   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total         DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    CONSTRAINT fk_venta_cliente
        FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente)
        ON DELETE SET NULL
);

-- ------------------------------------------------------------
-- TABLA: detalle_ventas
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS detalle_ventas (
    id_detalle    INT AUTO_INCREMENT PRIMARY KEY,
    id_venta      INT NOT NULL,
    id_producto   INT NOT NULL,
    cantidad      INT NOT NULL,
    precio_unidad DECIMAL(10,2) NOT NULL,
    subtotal      DECIMAL(10,2) GENERATED ALWAYS AS (cantidad * precio_unidad) STORED,
    CONSTRAINT fk_detalle_venta
        FOREIGN KEY (id_venta) REFERENCES ventas(id_venta)
        ON DELETE CASCADE,
    CONSTRAINT fk_detalle_producto
        FOREIGN KEY (id_producto) REFERENCES productos(id_producto)
        ON DELETE RESTRICT
);

-- ------------------------------------------------------------
-- DATOS DE PRUEBA
-- ------------------------------------------------------------
INSERT INTO clientes (nombre, apellido, telefono, correo, direccion) VALUES
('Maria', 'Gonzalez', '3101234567', 'maria@email.com', 'Calle 10 # 5-20'),
('Carlos', 'Perez', '3209876543', 'carlos@email.com', 'Carrera 8 # 12-34'),
('Ana', 'Lopez', '3157654321', 'ana@email.com', 'Avenida 15 # 3-10');

INSERT INTO proveedores (nombre, contacto, telefono, correo, direccion) VALUES
('Distribuidora La Economia', 'Juan Ramirez', '6014567890', 'dist.economia@email.com', 'Zona Industrial Bogota'),
('Importaciones Global', 'Sandra Torres', '6023456789', 'importaciones.global@email.com', 'Centro Comercial Plaza');

INSERT INTO productos (nombre, descripcion, precio_compra, precio_venta, id_proveedor) VALUES
('Cuaderno Universitario', 'Cuaderno 100 hojas rayado', 2500.00, 4500.00, 1),
('Lapicero Azul', 'Lapicero punta fina color azul', 500.00, 1200.00, 1),
('Tijeras Escolares', 'Tijeras punta redonda 13cm', 1800.00, 3500.00, 2),
('Pegante en Barra', 'Pegante solido 21g', 1200.00, 2500.00, 2),
('Regla 30cm', 'Regla plastica transparente', 800.00, 1800.00, 1);

INSERT INTO inventario (id_producto, cantidad, stock_minimo) VALUES
(1, 50, 10), (2, 120, 20), (3, 30, 5), (4, 80, 15), (5, 45, 10);
