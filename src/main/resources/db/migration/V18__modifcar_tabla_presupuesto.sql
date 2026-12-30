
ALTER TABLE taller.presupuesto
    ADD COLUMN subtotal DECIMAL(12,2) NOT NULL;

ALTER TABLE taller.presupuesto
    ADD COLUMN total_iva DECIMAL(12,2) NOT NULL;

ALTER TABLE taller.presupuesto
    ADD COLUMN total DECIMAL(12,2) NOT NULL;

ALTER TABLE taller.presupuesto
    ADD CONSTRAINT chk_subtotal_presupuesto CHECK (subtotal >= 0);

ALTER TABLE taller.presupuesto
    ADD CONSTRAINT chk_total_iva_presupuesto CHECK (total_iva >= 0);

ALTER TABLE taller.presupuesto
    ADD CONSTRAINT chk_total_presupuesto CHECK (total >= 0);

/* DETALLE PRESUPUESTO */

ALTER TABLE taller.detalle_presupuesto
    ADD COLUMN alicuota_iva DECIMAL(5,2) NOT NULL;

ALTER TABLE taller.detalle_presupuesto
    ADD COLUMN subtotal DECIMAL(12,2) NOT NULL;

ALTER TABLE taller.detalle_presupuesto
    ADD COLUMN importe_iva DECIMAL(12,2) NOT NULL;

ALTER TABLE taller.detalle_presupuesto
    ADD COLUMN total DECIMAL(12,2) NOT NULL;


ALTER TABLE taller.detalle_presupuesto
    ADD CONSTRAINT chk_subtotal_detalle CHECK (subtotal >= 0);

ALTER TABLE taller.detalle_presupuesto
    ADD CONSTRAINT chk_importe_iva_detalle CHECK (importe_iva >= 0);

ALTER TABLE taller.detalle_presupuesto
    ADD CONSTRAINT chk_total_detalle CHECK (total >= 0);
