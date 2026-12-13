ALTER TABLE padron.marca
    ADD COLUMN veces_usado INTEGER NOT NULL DEFAULT 0;


ALTER TABLE padron.marca
    ADD CONSTRAINT chk_veces_usado CHECK (veces_usado >= 0);