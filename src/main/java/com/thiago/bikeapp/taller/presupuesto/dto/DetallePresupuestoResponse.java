package com.thiago.bikeapp.taller.presupuesto.dto;

import java.math.BigDecimal;

public class DetallePresupuestoResponse {

    private String descripcion;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal alicuotaIva;
    private BigDecimal subtotal;
    private BigDecimal importeIva;
    private BigDecimal total;


    public DetallePresupuestoResponse(){}

    public DetallePresupuestoResponse(String descripcion, Integer cantidad, BigDecimal precioUnitario, BigDecimal alicuotaIva, BigDecimal subtotal, BigDecimal importeIva, BigDecimal total) {
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.alicuotaIva = alicuotaIva;
        this.subtotal = subtotal;
        this.importeIva = importeIva;
        this.total = total;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getAlicuotaIva() {
        return alicuotaIva;
    }

    public void setAlicuotaIva(BigDecimal alicuotaIva) {
        this.alicuotaIva = alicuotaIva;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getImporteIva() {
        return importeIva;
    }

    public void setImporteIva(BigDecimal importeIva) {
        this.importeIva = importeIva;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
