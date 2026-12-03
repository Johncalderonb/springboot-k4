-- ==========================================================
-- Base de datos: springboot_k4  (proyecto-k4 · Tienda K4)
-- Autor: John Faver Calderón Barragán · Campuslands K4
-- Ejecutar completo en MySQL Workbench (rayo ⚡) antes de iniciar Spring Boot.
-- Crea las tablas y carga los datos de prueba (productos, ventas y detalles).
-- ==========================================================

DROP DATABASE IF EXISTS springboot_k4;
CREATE DATABASE springboot_k4;
USE springboot_k4;

CREATE TABLE venta(
    id INT NOT NULL AUTO_INCREMENT,
    total DOUBLE NOT NULL,
    cliente INT NOT NULL,
    vueltos DOUBLE NOT NULL,
    PRIMARY KEY(id)
);

CREATE TABLE producto(
    id INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(50) NOT NULL,
    marca VARCHAR(50) NOT NULL,
    precio_venta DOUBLE NOT NULL,
    precio_compra DOUBLE NOT NULL,
    stock INT NOT NULL,
    PRIMARY KEY(id)
);

CREATE TABLE detalle_venta(
    id INT NOT NULL AUTO_INCREMENT,
    producto_id INT NOT NULL,
    venta_id INT NOT NULL,
    cantidad INT NOT NULL,
    subtotal DOUBLE NOT NULL,
    PRIMARY KEY(id),
    FOREIGN KEY(venta_id) REFERENCES venta(id),
    FOREIGN KEY(producto_id) REFERENCES producto(id)
);

-- ---------- Datos de prueba ----------
INSERT INTO producto(id, nombre, marca, precio_venta, precio_compra, stock) VALUES
(3, 'celular', 'samsung', 1200000, 850000, 14),
(4, 'tablet', 'lenovo', 950000, 600000, 9),
(5, 'portatil', 'hp', 2500000, 1800000, 5),
(8, 'audifonos', 'sony', 180000, 120000, 20),
(9, 'smartwatch', 'apple', 1350000, 900000, 8),
(10, 'monitor', 'lg', 820000, 550000, 11),
(11, 'teclado', 'logitech', 150000, 90000, 25),
(12, 'mouse', 'logitech', 80000, 45000, 30),
(13, 'parlante', 'jbl', 390000, 250000, 15);

INSERT INTO venta(id, total, cliente, vueltos) VALUES
(1, 45000, 98, 5000),
(6, 1430000, 101, 20000),
(7, 1640000, 102, 0),
(8, 310000, 103, 40000),
(9, 1590000, 104, 10000),
(10, 2680000, 105, 20000),
(11, 300000, 1223, 20000),
(12, 2970000, 1203, 30000);

INSERT INTO detalle_venta(id, producto_id, venta_id, cantidad, subtotal) VALUES
(4, 9, 6, 1, 1350000),
(5, 12, 6, 1, 80000),
(6, 10, 7, 2, 1640000),
(7, 11, 8, 1, 150000),
(8, 12, 8, 2, 160000),
(9, 13, 9, 1, 390000),
(10, 3, 9, 1, 1200000),
(11, 5, 10, 1, 2500000),
(12, 8, 10, 1, 180000),
(13, 3, 12, 1, 1200000),
(14, 4, 12, 1, 950000),
(15, 10, 12, 1, 820000);

-- Verificación
SELECT 'productos' AS tabla, COUNT(*) AS registros FROM producto
UNION ALL SELECT 'ventas', COUNT(*) FROM venta
UNION ALL SELECT 'detalles', COUNT(*) FROM detalle_venta;
