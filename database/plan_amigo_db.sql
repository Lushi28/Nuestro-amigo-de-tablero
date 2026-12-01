-- Script de base de datos para Plan Amigo
CREATE SCHEMA IF NOT EXISTS plan_amigo_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE plan_amigo_db;

-- Estructura de la tabla tareas (equivalente a la entidad JPA model/Tarea.java)
CREATE TABLE IF NOT EXISTS tareas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    descripcion VARCHAR(255) NOT NULL,
    asignado_a VARCHAR(120) NOT NULL,
    fecha_de_entrega DATE NOT NULL,
    estado VARCHAR(50) NOT NULL
);

-- Datos iniciales de ejemplo
INSERT INTO tareas (nombre, descripcion, asignado_a, fecha_de_entrega, estado) VALUES
('Organizar el espacio de estudio', 'Dejar el escritorio listo para trabajar con concentración.', 'Luisa Sepulveda', '2026-10-24', 'POR HACER'),
('Preparar presentación del proyecto', 'Reunir las ideas principales y crear las diapositivas.', 'Camila Torres', '2026-10-25', 'EN PROCESO'),
('Revisar los requisitos del sprint', 'Leer la guía y comprobar cada punto de la rúbrica.', 'Andrés Gómez', '2026-10-26', 'REVISIÓN'),
('Actualizar el formulario de tareas', 'Verificar etiquetas, campos y opciones de estado.', 'Valentina Rojas', '2026-10-27', 'HECHO'),
('Compartir avances con el equipo', 'Enviar un resumen claro de los cambios realizados.', 'Daniel Herrera', '2026-10-28', 'POR HACER');

-- Consulta para comprobar los registros guardados
SELECT * FROM tareas;
