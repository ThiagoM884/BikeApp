CREATE TYPE taller.estado_presupuesto AS ENUM (
  'BORRADOR',
  'PENDIENTE_APROBACION',
  'APROBADO',
  'RECHAZADO',
  'CANCELADO'
);

CREATE TYPE taller.estado_ejecucion AS ENUM (
  'PENDIENTE',
  'EN_PROCESO',
  'REALIZADO'
);

CREATE TYPE taller.estado_orden_trabajo AS ENUM (
  'PENDIENTE',
  'EN_PROCESO',
  'EN_ESPERA',
  'FINALIZADA',
  'ENTREGADA',
  'CANCELADA'
);

CREATE TYPE taller.prioridad_orden AS ENUM (
  'URGENTE',
  'ALTA',
  'NORMAL',
  'BAJA'
);

CREATE TYPE taller.estado_observacion AS ENUM (
  'ACTIVA',
  'CANCELADA'
);

CREATE TYPE taller.estado_autorizacion AS ENUM (
  'PENDIENTE',
  'APROBADA',
  'RECHAZADA',
  'CANCELADO'
);