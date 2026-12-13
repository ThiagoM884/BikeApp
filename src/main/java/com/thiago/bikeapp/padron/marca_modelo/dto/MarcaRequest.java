package com.thiago.bikeapp.padron.marca_modelo.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class MarcaRequest {


    @NotNull(message = "El nombre de marca es obligatorio.")
    @NotBlank(message = "El nombre de marca no puede estar vacío. ")
    @Size(min = 0, max = 100, message = "El nombre de marca no puede excederse de los 100 carácteres.")
    private String nombreMarca;

    public MarcaRequest() {}
    public MarcaRequest(String nombreMarca) {
        this.nombreMarca = nombreMarca;
    }

    public String getNombreMarca() {
        return nombreMarca;
    }

    public void setNombreMarca(String nombreMarca) {
        this.nombreMarca = nombreMarca;
    }

}
