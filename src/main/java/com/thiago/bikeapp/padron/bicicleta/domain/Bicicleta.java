package com.thiago.bikeapp.padron.bicicleta.domain;


import com.thiago.bikeapp.padron.cliente.domain.Cliente;
import com.thiago.bikeapp.padron.marca_modelo.domain.Modelo;
import com.thiago.bikeapp.padron.rodado_talle.domain.Rodado;
import com.thiago.bikeapp.padron.rodado_talle.domain.Talle;
import jakarta.persistence.*;

@Entity
@Table(name = "bicicleta", schema = "padron")
public class Bicicleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_serie", length = 255)
    private String numeroSerie;

    @Column(name = "anio")
    private Integer anio;

    @Column(name = "material_cuadro", length = 20)
    private String materialCuadro;

    @ManyToOne
    @JoinColumn(name = "id_cliente",
            nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_modelo",
            nullable = false)
    private Modelo modelo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_rodado")
    private Rodado rodado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_talla")
    private Talle talla;

    public Bicicleta() {};

    public Bicicleta(Long id, String numeroSerie, Integer anio, String materialCuadro, Cliente cliente, Modelo modelo, Rodado rodado, Talle talla) {
        this.id = id;
        this.numeroSerie = numeroSerie;
        this.anio = anio;
        this.materialCuadro = materialCuadro;
        this.cliente = cliente;
        this.modelo = modelo;
        this.rodado = rodado;
        this.talla = talla;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getMaterialCuadro() {
        return materialCuadro;
    }

    public void setMaterialCuadro(String materialCuadro) {
        this.materialCuadro = materialCuadro;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Modelo getModelo() {
        return modelo;
    }

    public void setModelo(Modelo modelo) {
        this.modelo = modelo;
    }

    public Rodado getRodado() {
        return rodado;
    }

    public void setRodado(Rodado rodado) {
        this.rodado = rodado;
    }

    public Talle getTalla() {
        return talla;
    }

    public void setTalla(Talle talla) {
        this.talla = talla;
    }

    @Override
    public String toString() {
        return "Bicicleta{" +
                "id=" + id +
                ", numeroSerie='" + numeroSerie + '\'' +
                ", anio=" + anio +
                ", materialCuadro='" + materialCuadro + '\'' +
                '}';
    }
}
