
ALTER TABLE padron.categoria_servicio
    ADD COLUMN activo BOOLEAN NOT NULL DEFAULT TRUE;

ALTER TABLE padron.categoria_servicio
    ADD COLUMN descripcion VARCHAR(50);

