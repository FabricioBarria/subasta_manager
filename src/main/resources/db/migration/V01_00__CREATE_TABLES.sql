CREATE TABLE IF NOT EXISTS subasta_item
(
  item_id     INT GENERATED ALWAYS AS IDENTITY NOT NULL PRIMARY KEY,
  item_nombre VARCHAR(255)                     NOT NULL
);

CREATE TABLE IF NOT EXISTS subasta_usuario
(
  usuario_id     INT GENERATED ALWAYS AS IDENTITY NOT NULL PRIMARY KEY,
  usuario_nombre VARCHAR(255)                     NOT NULL
);

CREATE TABLE IF NOT EXISTS subasta_apuesta
(
  apuesta_id         INT GENERATED ALWAYS AS IDENTITY NOT NULL PRIMARY KEY,
  apuesta_usuario_id INT                              NOT NULL REFERENCES subasta_usuario (usuario_id),
  apuesta_item_id    INT                              NOT NULL REFERENCES subasta_item (item_id),
  apuesta_monto      INT                              NOT NULL
);

-- Parte 3: Optimizar getWinner
-- OPTIMIZACIÓN 3: CREAR ÍNDICES EN BASE DE DATOS

-- Índice para mejorar búsqueda de ganador por item
CREATE INDEX IF NOT EXISTS idx_apuesta_item_amount ON subasta_apuesta(apuesta_item_id, apuesta_monto DESC);

-- Índice para búsqueda de apuestas por usuario (para Parte 1)
CREATE INDEX IF NOT EXISTS idx_apuesta_usuario ON subasta_apuesta(apuesta_usuario_id);

-- Índice para búsqueda de usuario por nombre
CREATE INDEX IF NOT EXISTS idx_usuario_nombre ON subasta_usuario(usuario_nombre);

