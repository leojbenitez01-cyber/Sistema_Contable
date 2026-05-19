CREATE DATABASE IF NOT EXISTS contabilidad_fiscal;
USE contabilidad_fiscal;

-- Usuarios del sistema
CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- Contribuyentes (Persona Física)
CREATE TABLE IF NOT EXISTS contribuyente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    rfc VARCHAR(13) NOT NULL UNIQUE,
    curp VARCHAR(18) NOT NULL UNIQUE,
    regimen ENUM('RESICO', 'Actividad Empresarial', 'Honorarios') NOT NULL,
    actividad VARCHAR(255),
    email VARCHAR(100),
    telefono VARCHAR(20)
);

-- Control Mensual Fiscal
CREATE TABLE IF NOT EXISTS control_mensual (
    id INT AUTO_INCREMENT PRIMARY KEY,
    contribuyente_id INT NOT NULL,
    anio INT NOT NULL,
    mes INT NOT NULL, -- 1 a 12
    isr ENUM('OK', 'Pendiente', 'No aplica') DEFAULT 'Pendiente',
    iva ENUM('OK', 'Pendiente', 'No aplica') DEFAULT 'Pendiente',
    diot ENUM('OK', 'Pendiente', 'No aplica') DEFAULT 'Pendiente',
    anual ENUM('OK', 'Pendiente', 'No aplica') DEFAULT 'Pendiente',
    pagos_provisionales ENUM('OK', 'Pendiente', 'No aplica') DEFAULT 'Pendiente',
    FOREIGN KEY (contribuyente_id) REFERENCES contribuyente(id) ON DELETE CASCADE,
    UNIQUE KEY (contribuyente_id, anio, mes)
);

-- Movimientos (Ingresos y Egresos)
CREATE TABLE IF NOT EXISTS movimientos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    contribuyente_id INT NOT NULL,
    fecha DATE NOT NULL,
    tipo ENUM('Ingreso', 'Egreso') NOT NULL,
    concepto VARCHAR(255) NOT NULL,
    monto DECIMAL(15, 2) NOT NULL,
    metodo_pago VARCHAR(100),
    categoria VARCHAR(100),
    FOREIGN KEY (contribuyente_id) REFERENCES contribuyente(id) ON DELETE CASCADE
);

-- Insertar usuarios por defecto
INSERT IGNORE INTO usuarios (username, password) VALUES ('admin', 'admin123');
INSERT IGNORE INTO usuarios (username, password) VALUES ('contador', 'contador123');
