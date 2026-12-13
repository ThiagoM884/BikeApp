-- Producto
CREATE INDEX idx_producto_id_marca
    ON padron.producto(id_marca);

CREATE INDEX idx_producto_id_categoria
    ON padron.producto(id_categoria);

-- Servicio
CREATE INDEX idx_servicio_id_categoria_serv
    ON padron.servicio(id_categoria_serv);

-- Bicicleta
CREATE INDEX idx_bicicleta_id_cliente
    ON padron.bicicleta(id_cliente);

-- Presupuestos
CREATE INDEX idx_presupuesto_id_bicicleta
    ON taller.presupuesto(id_bicicleta);

CREATE INDEX idx_detalle_presupuesto_id_presupuesto
    ON taller.detalle_presupuesto(id_presupuesto);

CREATE INDEX idx_detalle_presupuesto_id_servicio
    ON taller.detalle_presupuesto(id_servicio);

CREATE INDEX idx_detalle_presupuesto_id_producto
    ON taller.detalle_presupuesto(id_producto);

-- Órdenes de trabajo
CREATE INDEX idx_orden_trabajo_id_bicicleta
    ON taller.orden_trabajo(id_bicicleta);

CREATE INDEX idx_detalle_orden_id_orden
    ON taller.detalle_orden_trabajo(id_orden_trabajo);

CREATE INDEX idx_detalle_orden_id_servicio
    ON taller.detalle_orden_trabajo(id_servicio);

CREATE INDEX idx_detalle_orden_id_producto
    ON taller.detalle_orden_trabajo(id_producto);

-- Observaciones
CREATE INDEX idx_observacion_id_orden
    ON taller.observacion_orden(id_orden_trabajo);

CREATE INDEX idx_detalle_observacion_id_observacion
    ON taller.detalle_observacion(id_observacion);

CREATE INDEX idx_detalle_observacion_id_servicio
    ON taller.detalle_observacion(id_servicio);

CREATE INDEX idx_detalle_observacion_id_producto
    ON taller.detalle_observacion(id_producto);