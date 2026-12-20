
CREATE TABLE padron.talle (
    id INTEGER NOT NULL,
    descripcion VARCHAR(20) NOT NULL,

    CONSTRAINT pk_talle PRIMARY KEY (id),
    CONSTRAINT uk_talle UNIQUE (descripcion)
);

CREATE TABLE padron.rodado (
    id INTEGER NOT NULL,
    descripcion VARCHAR(20) NOT NULL,

    CONSTRAINT pk_rodado PRIMARY KEY (id),
    CONSTRAINT uk_rodado UNIQUE (descripcion)

);