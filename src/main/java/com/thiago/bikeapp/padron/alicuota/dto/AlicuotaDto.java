package com.thiago.bikeapp.padron.alicuota.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class AlicuotaDto {


    private Long id;

    @NotBlank(message = "El nombre no puede estar vacio.")
    private String nombre;

    @NotNull(message = "No puede estar vacio el porcentaje.")
    @Min(value = 0)
    private BigDecimal porcentaje;

    @NotNull(message = "El estado es requerido. ")
    private Boolean activo;

    public AlicuotaDto(){}

    public AlicuotaDto(Long id, String nombre, BigDecimal porcentaje, Boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.porcentaje = porcentaje;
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

    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}
