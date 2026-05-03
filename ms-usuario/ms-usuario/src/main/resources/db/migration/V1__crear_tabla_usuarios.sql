CREATE TABLE usuarios (
    id_user BIGINT AUTO_INCREMENT PRIMARY KEY,
    rut_user VARCHAR(12) NOT NULL UNIQUE,
    nombre_user VARCHAR(100) NOT NULL,
    apellido_user VARCHAR(100) NOT NULL,
    fecha_contrato DATE,
    salario DOUBLE
);

-- Insertamos un dato de prueba
INSERT INTO usuarios (rut_user, nombre_user, apellido_user, fecha_contrato, salario)
VALUES ('12.345.678-9', 'Janit', 'Programadora', '2026-05-01', 1500000.0);