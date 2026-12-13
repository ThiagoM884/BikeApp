package com.thiago.bikeapp.padron.marca_modelo.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "marca", schema = "padron")
public class Marca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_marca", length = 100, nullable = false, unique = true)
    private String nombreMarca;

    @Column(name = "veces_usado", nullable = false)
    private Integer vecesUsado = 0;

    @OneToMany(mappedBy = "marca")
    private Set<Modelo> modelos = new HashSet<>();


    public Marca(){}
    public Marca(Long id, String nombreMarca, Integer vecesUsado) {
        this.id = id;
        this.nombreMarca = nombreMarca;
        this.vecesUsado = vecesUsado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreMarca() {
        return nombreMarca;
    }

    public void setNombreMarca(String nombreMarca) {
        this.nombreMarca = nombreMarca;
    }

    public Integer getVecesUsado() {
        return vecesUsado;
    }

    public void setVecesUsado(Integer vecesUsado) {
        this.vecesUsado = vecesUsado;
    }

    public Set<Modelo> getModelos() {
        return modelos;
    }

    public void setModelos(Set<Modelo> modelos) {
        this.modelos = modelos;
    }

    @Override
    public String toString() {
        return "Marca{" +
                "id=" + id +
                ", nombreMarca='" + nombreMarca + '\'' +
                ", vecesUsado=" + vecesUsado +
                '}';
    }
}
