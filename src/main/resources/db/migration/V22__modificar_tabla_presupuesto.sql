
ALTER TABLE taller.presupuesto
    DROP COLUMN fecha;

ALTER TABLE taller.presupuesto
    ADD COLUMN fecha_emision TIMESTAMP NOT NULL;