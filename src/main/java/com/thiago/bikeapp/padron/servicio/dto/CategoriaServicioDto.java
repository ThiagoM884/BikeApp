package com.thiago.bikeapp.padron.servicio.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CategoriaServicioDto {

    @Min(value=0, message = "El id no puede ser negativo.")
    private Long id;

    @NotBlank(message = "El nombre de la categoria no puede estar vacío.")
    private String nombre;


    private String descripcion;

    @NotNull(message = "El estado de la categoria es obligatorio. ")
    private Boolean activo;

    public CategoriaServicioDto(Long id, String nombre, String descripcion, Boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}
