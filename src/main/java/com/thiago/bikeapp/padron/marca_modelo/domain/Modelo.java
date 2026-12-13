package com.thiago.bikeapp.padron.marca_modelo.domain;

import jakarta.persistence.*;

@Entity
@Table(name="modelo", schema = "padron", uniqueConstraints = @UniqueConstraint(name = "uk_modelo_marca", columnNames = {"nombre_modelo", "id"}))
public class Modelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "nombre_modelo", length = 255)
    private String nombreModelo;

    @Column(name = "tipo",length = 20, nullable = false)
    private String tipo;

    @Column(name="veces_usado", nullable = false)
    private Integer vecesUsado = 0;

    @ManyToOne
    @JoinColumn(name = "id_marca", nullable = false)
    private Marca marca;


    /* TODO: Agregar relacion con bicicleta */

    public Modelo() {};

    public Modelo(Long id, String nombreModelo, String tipo, Integer vecesUsado, Marca marca) {
        this.id = id;
        this.nombreModelo = nombreModelo;
        this.tipo = tipo;
        this.vecesUsado = vecesUsado;
        this.marca = marca;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreModelo() {
        return nombreModelo;
    }

    public void setNombreModelo(String nombreModelo) {
        this.nombreModelo = nombreModelo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getVecesUsado() {
        return vecesUsado;
    }

    public void setVecesUsado(Integer vecesUsado) {
        this.vecesUsado = vecesUsado;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    @Override
    public String toString() {
        return "Modelo{" +
                "id=" + id +
                ", nombreModelo='" + nombreModelo + '\'' +
                ", tipo='" + tipo + '\'' +
                ", vecesUsado=" + vecesUsado +
                ", marca=" + marca +
                '}';
    }
}
