package com.thiago.bikeapp.padron.servicio.dto;

import java.math.BigDecimal;

public class ServicioResponse {

    private Long id;
    private String categoria;
    private String nombre;
    private String codigo;
    private BigDecimal precio;
    private Boolean activo;
    private BigDecimal iva;

    public ServicioResponse(Long id, String categoria, String nombre, String codigo, BigDecimal precio, Boolean activo, BigDecimal iva) {
        this.id = id;
        this.categoria = categoria;
        this.nombre = nombre;
        this.codigo = codigo;
        this.precio = precio;
        this.activo = activo;
        this.iva = iva;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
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

    public BigDecimal getIva() {
        return iva;
    }

    public void setIva(BigDecimal iva) {
        this.iva = iva;
    }
}
