
ALTER TABLE taller.presupuesto
    DROP COLUMN estado;

ALTER TABLE taller.presupuesto
    ADD COLUMN estado VARCHAR(30) NOT NULL;