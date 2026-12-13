
ALTER TABLE padron.modelo
    ADD COLUMN tipo VARCHAR(20) NOT NULL;

ALTER TABLE padron.modelo
    ADD COLUMN veces_usado INTEGER NOT NULL DEFAULT 0;

ALTER TABLE padron.modelo
    ADD CONSTRAINT chk_veces_usado_modelo CHECK (veces_usado >= 0);