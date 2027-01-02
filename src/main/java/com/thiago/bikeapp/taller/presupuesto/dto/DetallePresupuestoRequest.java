package com.thiago.bikeapp.taller.presupuesto.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;


public class DetallePresupuestoRequest {


    private Long id;

    // TODO: Provisionalmente, porque no tenemos todavia implementado Producto.
    @NotNull(message = "El servicio es obligatorio.")
    private Long idServicio;

    @NotNull(message = "La cantidad es obligatoria. ")
    @Min(value = 1, message = "La cantidad minima permitida es 1")
    private Integer cantidad;


    public DetallePresupuestoRequest(Long id, Long idServicio, Integer cantidad) {
        this.id = id;
        this.idServicio = idServicio;
        this.cantidad = cantidad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(Long idServicio) {
        this.idServicio = idServicio;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

}
