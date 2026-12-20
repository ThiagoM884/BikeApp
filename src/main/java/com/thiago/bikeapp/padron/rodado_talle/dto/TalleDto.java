package com.thiago.bikeapp.padron.rodado_talle.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TalleDto {


    private Integer id;


    @NotBlank(message = "La descripcion del rodado es obligatoria.")
    @Size(min = 0, max = 20, message = "La descripcion no debe de exceder los 20 carácteres.")
    private String descripcion;

    public TalleDto(){}
    public TalleDto(Integer id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
