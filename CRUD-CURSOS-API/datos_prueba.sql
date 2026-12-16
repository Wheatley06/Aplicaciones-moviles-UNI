CREATE DATABASE IF NOT EXISTS cursos_db CHARACTER SET utf8mb4;
USE cursos_db;

-- Opcional: la API crea la tabla sola (ddl-auto=update). Solo datos de prueba:
INSERT INTO curso (nombre, docente, costo, vacantes) VALUES
('Programación Móvil', 'Ana Torres', 350.00, 30),
('Base de Datos', 'Luis Pérez', 280.50, 25);

SELECT * FROM curso;
