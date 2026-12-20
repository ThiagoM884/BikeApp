
ALTER TABLE padron.bicicleta
    DROP COLUMN marca_transmision;

ALTER TABLE padron.bicicleta
    DROP COLUMN modelo_transmision;

ALTER TABLE padron.bicicleta
    DROP COLUMN suspension;


ALTER TABLE padron.bicicleta
    DROP COLUMN relacion;


ALTER TABLE padron.bicicleta
    DROP COLUMN tipo_freno;


ALTER TABLE padron.bicicleta
    ADD COLUMN material_cuadro VARCHAR(20);