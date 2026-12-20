package com.thiago.bikeapp.padron.rodado_talle.domain;


import jakarta.persistence.*;

@Entity
@Table(
        name = "talle",
        schema = "padron",
        uniqueConstraints = @UniqueConstraint(name = "uk_talle", columnNames = "descripcion")
)
public class Talle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="descripcion", nullable = false, length = 20)
    private String descripcion;


    public Talle(Integer id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public Talle(){};
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
