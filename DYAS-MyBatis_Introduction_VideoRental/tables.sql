-- Eliminar y recrear todas las tablas con la estructura correcta
DROP TABLE IF EXISTS VI_ITEMRENTADO;
DROP TABLE IF EXISTS VI_ITEMS;
DROP TABLE IF EXISTS VI_TIPOITEM;
DROP TABLE IF EXISTS VI_CLIENTES;

CREATE TABLE IF NOT EXISTS VI_CLIENTES (
  documento BIGINT NOT NULL,
  nombre VARCHAR(50) NOT NULL,
  telefono VARCHAR(20) NOT NULL,
  direccion VARCHAR(150) NOT NULL,
  email VARCHAR(150) NOT NULL,
  vetado INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS VI_TIPOITEM (
  id INT NOT NULL,
  descripcion VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS VI_ITEMS (
  id INT NOT NULL,
  nombre VARCHAR(50) NOT NULL,
  descripcion VARCHAR(500) NOT NULL,
  fechalanzamiento DATE NOT NULL,
  tarifaxdia BIGINT NOT NULL,
  formatorenta VARCHAR(20) NOT NULL,
  genero VARCHAR(20) NOT NULL,
  TIPOITEM_id INT NOT NULL
);

  CREATE TABLE IF NOT EXISTS VI_ITEMRENTADO (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    CLIENTES_documento BIGINT NOT NULL,  <!-- CAMBIAR A BIGINT -->
    ITEMS_id INTEGER NOT NULL,
    fechainiciorenta DATE NOT NULL,
    fechafinrenta DATE NOT NULL
  );

-- Insertar datos
INSERT INTO VI_CLIENTES (documento, nombre, telefono, direccion, email, vetado) VALUES
(123456789, 'Juan Perez', '1234567890', 'Calle 123', 'juan@example.com', 0),
(987654321, 'Maria Gomez', '9876543210', 'Avenida 456', 'maria@example.com', 1),
(555555555, 'Pedro Rodriguez', '5555555555', 'Carrera 789', 'pedro@example.com', 0);

INSERT INTO VI_TIPOITEM (id, descripcion) VALUES
(1, 'Electrónico'),
(2, 'Mueble'),
(3, 'Herramienta');

INSERT INTO VI_ITEMS (id, nombre, descripcion, fechalanzamiento, tarifaxdia, formatorenta, genero, TIPOITEM_id) VALUES
(1, 'Televisor', 'Televisor de 50 pulgadas', '2023-01-01', 5000, 'Diario', 'Electrodoméstico', 1),
(2, 'Sofá', 'Sofá de tres puestos', '2022-12-01', 8000, 'Diario', 'Mueble', 2),
(3, 'Martillo', 'Martillo de carpintero', '2023-02-15', 2000, 'Diario', 'Herramienta', 3);

INSERT INTO VI_ITEMRENTADO (id, CLIENTES_documento, ITEMS_id, fechainiciorenta, fechafinrenta) VALUES
(1, 123456789, 1, '2024-03-15', '2024-03-20'),
(2, 987654321, 2, '2024-03-10', '2024-03-18'),
(3, 555555555, 3, '2024-03-12', '2024-03-17');