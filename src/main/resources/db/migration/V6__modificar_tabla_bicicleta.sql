
/*
  id bigint [primary key]
  id_cliente bigint [not null]
  id_modelo bigint *
  tipo varchar(10) *
  anio integer
  numero_serie varchar(255) *

  /* Especificaciones */
  rodado varchar(10)
  talla varchar(10)
  tipo_freno varchar(50) *
  relacion varchar(20)  *
  marca_transmision varchar(50) *
  modelo_transmision varchar(50) *
  suspension varchar(20) *
 */
ALTER TABLE padron.bicicleta
    DROP COLUMN  modelo;

ALTER TABLE padron.bicicleta
    DROP COLUMN marca;

ALTER TABLE padron.bicicleta
    ADD COLUMN id_modelo BIGINT;

ALTER TABLE padron.bicicleta
    ADD CONSTRAINT  fk_bicicleta_modelo FOREIGN KEY (id_modelo) REFERENCES padron.modelo(id);

ALTER TABLE padron.bicicleta
    ADD COLUMN tipo varchar(10),
    ADD COLUMN numero_serie varchar(255),
    ADD COLUMN tipo_freno VARCHAR(50),
    ADD COLUMN relacion VARCHAR(20),
    ADD COLUMN marca_transmision VARCHAR(50),
    ADD COLUMN modelo_transmision VARCHAR(50),
    ADD COLUMN suspension VARCHAR(20);


