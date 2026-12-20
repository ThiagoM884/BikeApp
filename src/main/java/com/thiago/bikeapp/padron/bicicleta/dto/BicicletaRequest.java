package com.thiago.bikeapp.padron.bicicleta.dto;


import com.thiago.bikeapp.padron.bicicleta.domain.MaterialCuadro;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class BicicletaRequest {


    @Size(min = 0, max = 255, message = "El número de serie debe de contener como máximo 255 carácteres.")
    private String numeroSerie;

    @Min(value = 0, message = "No se admiten ids negativos.")
    private Long idModelo;

    @Min(value = 1990, message = "El anio mínimo de lanzamiento es 1990.")
    private Integer anio;


    @Enumerated(EnumType.STRING)
    private MaterialCuadro materialCuadro;


    @Min(value = 0, message = "No se admiten ids negativos.")
    private Integer idRodado;

    @Min(value = 0, message = "No se admiten ids negativos.")
    private Integer idTalle;

    public BicicletaRequest(String numeroSerie, Long idModelo, Integer anio, MaterialCuadro materialCuadro, Integer idRodado, Integer idTalle) {
        this.numeroSerie = numeroSerie;
        this.idModelo = idModelo;
        this.anio = anio;
        this.materialCuadro = materialCuadro;
        this.idRodado = idRodado;
        this.idTalle = idTalle;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public Long getIdModelo() {
        return idModelo;
    }

    public void setIdModelo(Long idModelo) {
        this.idModelo = idModelo;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public MaterialCuadro getMaterialCuadro() {
        return materialCuadro;
    }

    public void setMaterialCuadro(MaterialCuadro materialCuadro) {
        this.materialCuadro = materialCuadro;
    }

    public Integer getIdRodado() {
        return idRodado;
    }

    public void setIdRodado(Integer idRodado) {
        this.idRodado = idRodado;
    }

    public Integer getIdTalle() {
        return idTalle;
    }

    public void setIdTalle(Integer idTalle) {
        this.idTalle = idTalle;
    }
}
