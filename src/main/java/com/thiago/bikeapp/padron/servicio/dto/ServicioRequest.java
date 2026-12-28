package com.thiago.bikeapp.padron.servicio.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class ServicioRequest {

    @NotNull(message = "La categoria es obligatoria")
    private Long idCategoria;

    @NotNull(message = "La alicuota es requerida")
    private Long idAlicuota;


    @NotBlank(message = "El nombre del servicio no puede estar vacío.")
    @Size(min = 2, max = 255, message = "El nombre del servicio debe contener entre 2 y 255 carácteres.")
    private String nombre;


    @NotBlank(message = "El codigo no puede estar vacío.")
    @Size(min = 2, max = 255, message = "El codigo debe contener entre 2 y 255 carácteres.")
    private String codigo;

    @NotNull(message = "El precio del servicio es obligatorio.")
    @Min(value = 0, message = "El precio mínimo admitido es 0.")
    private BigDecimal precio;


    @NotNull(message = "El estado del servicio es obligatorio. ")
    private Boolean activo;

    public ServicioRequest(Long idCategoria, Long idAlicuota, String nombre, String codigo, BigDecimal precio, Boolean activo) {
        this.idCategoria = idCategoria;
        this.idAlicuota = idAlicuota;
        this.nombre = nombre;
        this.codigo = codigo;
        this.precio = precio;
        this.activo = activo;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Long getIdAlicuota() {
        return idAlicuota;
    }

    public void setIdAlicuota(Long idAlicuota) {
        this.idAlicuota = idAlicuota;
    }
}

