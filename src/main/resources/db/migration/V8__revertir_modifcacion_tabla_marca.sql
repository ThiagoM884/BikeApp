
ALTER TABLE padron.marca
    DROP CONSTRAINT chk_veces_usado;

ALTER TABLE padron.marca
    ALTER COLUMN veces_usado INTEGER DEFAULT 0;

ALTER TABLE padron.marca
    ADD CONSTRAINT chk_veces_usado CHECK (veces_usado >= 0);