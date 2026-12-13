package com.thiago.bikeapp.padron.marca_modelo.dto;

public class MarcaResponse {

    private Long id;
    private String nombreMarca;
    private Integer vecesUsado;


    public MarcaResponse(){}
    public MarcaResponse(Long id, String nombreMarca, Integer vecesUsado) {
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
}
