package com.thiago.bikeapp.padron.bicicleta.dto;

public class BicicletaResponse {

    private Long id;
    private String nombreCliente;
    private String marca;
    private String modelo;
    private String talle;
    private String numeroSerie;
    private String materialCuadro;
    private String rodado;
    private Integer anio;

    public BicicletaResponse(Long id, String nombreCliente, String marca, String modelo, String talle, String numeroSerie, String materialCuadro, String rodado, Integer anio) {
        this.id = id;
        this.nombreCliente = nombreCliente;
        this.marca = marca;
        this.modelo = modelo;
        this.talle = talle;
        this.numeroSerie = numeroSerie;
        this.materialCuadro = materialCuadro;
        this.rodado = rodado;
        this.anio = anio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getTalle() {
        return talle;
    }

    public void setTalle(String talle) {
        this.talle = talle;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public String getMaterialCuadro() {
        return materialCuadro;
    }

    public void setMaterialCuadro(String materialCuadro) {
        this.materialCuadro = materialCuadro;
    }

    public String getRodado() {
        return rodado;
    }

    public void setRodado(String rodado) {
        this.rodado = rodado;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }
}
