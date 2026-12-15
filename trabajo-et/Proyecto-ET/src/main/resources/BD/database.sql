CREATE DATABASE IF NOT EXISTS bruma_austral_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE bruma_austral_db;

CREATE TABLE clientes (
                          rut VARCHAR(15) PRIMARY KEY,              
                          nombre_completo VARCHAR(100) NOT NULL,
                          telefono INT NOT NULL,
                          email VARCHAR(100) NOT NULL
);

CREATE TABLE pedidos (
                         codigo VARCHAR(20) PRIMARY KEY,
                         cliente_rut VARCHAR(15) NOT NULL,
                         estado VARCHAR(30) NOT NULL,
                         tipo_cafe VARCHAR(20) NOT NULL,
                         variedad VARCHAR(100) NOT NULL,
                         origen VARCHAR(50) NOT NULL,
                         intensidad INT NOT NULL,
                         peso_gramos INT NULL,
                         tueste VARCHAR(30) NULL,
                         cantidad_bolsas INT NULL,
                         molienda VARCHAR(30) NULL,
                         cantidad_cajas INT NULL,
                         compatibilidad VARCHAR(30) NULL,
                         FOREIGN KEY (cliente_rut) REFERENCES clientes(rut)
);

INSERT INTO clientes (rut, nombre_completo, telefono, email)
VALUES
    ('12345678-9', 'Ana Pérez',    912345678, 'ana@correo.cl'),
    ('98765432-1', 'Carlos Soto',  987654321, 'carlos@correo.cl');

INSERT INTO pedidos
(codigo, cliente_rut, estado, tipo_cafe, variedad, origen, intensidad,
 peso_gramos, tueste, cantidad_bolsas, molienda, cantidad_cajas, compatibilidad)
VALUES
    ('CAF-1001', '12345678-9', 'Recibido', 'Grano',   'Geisha',  'Colombia', 7, 500,  'Medio', NULL, NULL,   NULL, NULL),
    ('CAF-1002', '98765432-1', 'Recibido', 'Molido',  'Bourbon', 'Brasil',   6, NULL, NULL,    2,    'Fina', NULL, NULL),
    ('CAF-1003', '12345678-9', 'Recibido', 'Capsula', 'Caturra', 'Etiopía',  8, NULL, NULL,    NULL, NULL,   3,    'Nespresso');