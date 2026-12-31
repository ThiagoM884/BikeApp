package com.thiago.bikeapp.taller.presupuesto.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;


public class DetallePresupuestoRequest {



    // TODO: Provisionalmente, porque no tenemos todavia implementado Producto.
    @NotNull(message = "El servicio es obligatorio.")
    private Long idServicio;

    @NotNull(message = "La cantidad es obligatoria. ")
    @Min(value = 1, message = "La cantidad minima permitida es 1")
    private Integer cantidad;



    public DetallePresupuestoRequest( Long idServicio, Integer cantidad) {
        this.idServicio = idServicio;
        this.cantidad = cantidad;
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
