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

    @Column(name = "tipo_freno", length = 50)
    private String tipoFreno;

    @Column(name = "relacion", length = 20)
    private String relacionCambio;

    @Column(name = "marca_transmision", length = 50)
    private String marcaTransmision;

    @Column(name = "modelo_transmision", length = 50)
    private String modeloTransmision;

    @Column(name = "suspension", length = 20)
    private String suspension;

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

    public Bicicleta(Long id, String numeroSerie, Integer anio, String tipoFreno, String relacionCambio, String marcaTransmision, String modeloTransmision, String suspension, Cliente cliente, Modelo modelo, Rodado rodado, Talle talla) {
        this.id = id;
        this.numeroSerie = numeroSerie;
        this.anio = anio;
        this.tipoFreno = tipoFreno;
        this.relacionCambio = relacionCambio;
        this.marcaTransmision = marcaTransmision;
        this.modeloTransmision = modeloTransmision;
        this.suspension = suspension;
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

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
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

    public String getTipoFreno() {
        return tipoFreno;
    }

    public void setTipoFreno(String tipoFreno) {
        this.tipoFreno = tipoFreno;
    }

    public String getRelacionCambio() {
        return relacionCambio;
    }

    public void setRelacionCambio(String relacionCambio) {
        this.relacionCambio = relacionCambio;
    }

    public String getMarcaTransmision() {
        return marcaTransmision;
    }

    public void setMarcaTransmision(String marcaTransmision) {
        this.marcaTransmision = marcaTransmision;
    }

    public String getModeloTransmision() {
        return modeloTransmision;
    }

    public void setModeloTransmision(String modeloTransmision) {
        this.modeloTransmision = modeloTransmision;
    }

    public String getSuspension() {
        return suspension;
    }

    public void setSuspension(String suspension) {
        this.suspension = suspension;
    }

    @Override
    public String toString() {
        return "Bicicleta{" +
                "suspension='" + suspension + '\'' +
                ", modeloTransmision='" + modeloTransmision + '\'' +
                ", marcaTransmision='" + marcaTransmision + '\'' +
                ", relacionCambio='" + relacionCambio + '\'' +
                ", tipoFreno='" + tipoFreno + '\'' +
                ", anio=" + anio +
                ", numeroSerie='" + numeroSerie + '\'' +
                ", id=" + id +
                '}';
    }
}
