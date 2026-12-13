package com.thiago.bikeapp.padron.marca_modelo.dto;

public class ModeloResponse {

    private Long id;
    private String nombreMarca;
    private String nombreModelo;
    private String tipo;
    private String nombreCompleto;
    private Integer vecesUsado;


    public ModeloResponse(){};

    public ModeloResponse(Long id, String nombreMarca, String nombreModelo, String tipo, String nombreCompleto, Integer vecesUsado) {
        this.id = id;
        this.nombreMarca = nombreMarca;
        this.nombreModelo = nombreModelo;
        this.tipo = tipo;
        this.nombreCompleto = nombreCompleto;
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

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Integer getVecesUsado() {
        return vecesUsado;
    }

    public void setVecesUsado(Integer vecesUsado) {
        this.vecesUsado = vecesUsado;
    }
}
