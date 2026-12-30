package com.thiago.bikeapp.taller.presupuesto.dto;

import com.thiago.bikeapp.padron.bicicleta.dto.BicicletaResponse;
import com.thiago.bikeapp.padron.cliente.dto.ClienteResponse;
import com.thiago.bikeapp.taller.presupuesto.domain.EstadoPresupuesto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

public class PresupuestoResponse {

    private Long id;

    private String numero;
    private LocalDateTime fechaEmision;
    private EstadoPresupuesto estado;

    private String motivoIngreso;
    private String estadoGeneral;
    private String problemaReportado;


    private BigDecimal subtotal;
    private BigDecimal totalIva;
    private BigDecimal total;


    private ClienteResponse cliente;
    private BicicletaResponse bicicleta;

    private Set<DetallePresupuestoResponse> detalles;


    public PresupuestoResponse(){};

    public PresupuestoResponse(Long id, String numero, LocalDateTime fechaEmision, EstadoPresupuesto estado, String motivoIngreso, String estadoGeneral, String problemaReportado, BigDecimal subtotal, BigDecimal totalIva, BigDecimal total, ClienteResponse cliente, BicicletaResponse bicicleta, Set<DetallePresupuestoResponse> detalles) {
        this.id = id;
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.estado = estado;
        this.motivoIngreso = motivoIngreso;
        this.estadoGeneral = estadoGeneral;
        this.problemaReportado = problemaReportado;
        this.subtotal = subtotal;
        this.totalIva = totalIva;
        this.total = total;
        this.cliente = cliente;
        this.bicicleta = bicicleta;
        this.detalles = detalles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public LocalDateTime getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public EstadoPresupuesto getEstado() {
        return estado;
    }

    public void setEstado(EstadoPresupuesto estado) {
        this.estado = estado;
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

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getTotalIva() {
        return totalIva;
    }

    public void setTotalIva(BigDecimal totalIva) {
        this.totalIva = totalIva;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public ClienteResponse getCliente() {
        return cliente;
    }

    public void setCliente(ClienteResponse cliente) {
        this.cliente = cliente;
    }

    public BicicletaResponse getBicicleta() {
        return bicicleta;
    }

    public void setBicicleta(BicicletaResponse bicicleta) {
        this.bicicleta = bicicleta;
    }

    public Set<DetallePresupuestoResponse> getDetalles() {
        return detalles;
    }

    public void setDetalles(Set<DetallePresupuestoResponse> detalles) {
        this.detalles = detalles;
    }
}
