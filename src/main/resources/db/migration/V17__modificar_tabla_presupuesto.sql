
ALTER TABLE taller.presupuesto
    ADD COLUMN id_cliente BIGINT NOT NULL;

ALTER TABLE taller.presupuesto
    ADD CONSTRAINT fk_presupuesto_cliente FOREIGN KEY (id_cliente) REFERENCES padron.cliente(id);