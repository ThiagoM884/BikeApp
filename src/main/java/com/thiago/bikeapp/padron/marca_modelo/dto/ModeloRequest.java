package com.thiago.bikeapp.padron.marca_modelo.dto;

import com.thiago.bikeapp.padron.marca_modelo.domain.Tipo;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ModeloRequest {

    @NotNull(message = "El id_marca es requerido. ")
    private Long idMarca;

    @Size(min = 2, max = 255, message = "El nombre modelo debe estar entre 2 y 255 carácteres")
    private String nombreModelo;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "El tipo de modelo es requerido. ")
    private Tipo tipo;

    public ModeloRequest(){};

    public ModeloRequest(Long idMarca, String nombreModelo, Tipo tipo) {
        this.idMarca = idMarca;
        this.nombreModelo = nombreModelo;
        this.tipo = tipo;
    }

    public Long getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(Long idMarca) {
        this.idMarca = idMarca;
    }

    public String getNombreModelo() {
        return nombreModelo;
    }

    public void setNombreModelo(String nombreModelo) {
        this.nombreModelo = nombreModelo;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
}
