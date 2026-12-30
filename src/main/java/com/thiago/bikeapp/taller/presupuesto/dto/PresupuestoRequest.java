package com.thiago.bikeapp.taller.presupuesto.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;

public class PresupuestoRequest {


    @NotNull(message = "El cliente es requerido. ")
    private Long idCliente;

    @NotNull(message = "La bicicleta es requerida. ")
    private Long idBicicleta;

    @NotBlank(message = "El motivo de ingreso es requerido. ")
    @Size(max = 100)
    private String motivoIngreso;

    @NotBlank(message = "El estado general es requerido. ")
    @Size(max = 100)
    private String estadoGeneral;

    @NotBlank(message = "El problema reportado es requerido. ")
    private String problemaReportado;

    @Valid
    private Set<DetallePresupuestoRequest> detalles;

    public PresupuestoRequest(Long idCliente, Long idBicicleta, String motivoIngreso, String estadoGeneral, String problemaReportado, Set<DetallePresupuestoRequest> detalles) {
        this.idCliente = idCliente;
        this.idBicicleta = idBicicleta;
        this.motivoIngreso = motivoIngreso;
        this.estadoGeneral = estadoGeneral;
        this.problemaReportado = problemaReportado;
        this.detalles = detalles;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public Long getIdBicicleta() {
        return idBicicleta;
    }

    public void setIdBicicleta(Long idBicicleta) {
        this.idBicicleta = idBicicleta;
    }

    public String getMotivoIngreso() {
        return motivoIngreso;
    }

    public void setMotivoIngreso(String motivoIngreso) {
        this.motivoIngreso = motivoIngreso;
    }

    public String getEstadoGeneral() {
        return estadoGeneral;
    }

    public void setEstadoGeneral(String estadoGeneral) {
        this.estadoGeneral = estadoGeneral;
    }

    public String getProblemaReportado() {
        return problemaReportado;
    }

    public void setProblemaReportado(String problemaReportado) {
        this.problemaReportado = problemaReportado;
    }

    public Set<DetallePresupuestoRequest> getDetalles() {
        return detalles;
    }

    public void setDetalles(Set<DetallePresupuestoRequest> detalles) {
        this.detalles = detalles;
    }
}
