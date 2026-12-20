
ALTER TABLE padron.bicicleta
    DROP COLUMN talla;

ALTER TABLE padron.bicicleta
    DROP COLUMN rodado;


ALTER TABLE padron.bicicleta
    ADD COLUMN id_rodado INT NULL;

ALTER TABLE padron.bicicleta
    ADD COLUMN id_talla INT NULL;

ALTER TABLE padron.bicicleta
    ADD CONSTRAINT fk_bicicleta_talle FOREIGN KEY (id_talla) REFERENCES padron.talle(id);

ALTER TABLE padron.bicicleta
    ADD CONSTRAINT fk_bicicleta_rodado FOREIGN KEY (id_rodado) REFERENCES padron.rodado(id);