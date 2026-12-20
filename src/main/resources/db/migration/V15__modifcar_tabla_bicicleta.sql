ALTER TABLE padron.bicicleta
     DROP CONSTRAINT fk_bicicleta_cliente;

ALTER TABLE padron.bicicleta
    ADD CONSTRAINT fk_bicicleta_cliente FOREIGN KEY (id_cliente) REFERENCES padron.cliente(id);