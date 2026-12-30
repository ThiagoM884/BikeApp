package com.thiago.bikeapp.taller.presupuesto.domain;

import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import com.thiago.bikeapp.padron.cliente.domain.Cliente;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "presupuesto", schema = "taller")
public class Presupuesto {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero", length = 50, nullable = false, unique = true)
    private String numero;

    @Column(name = "fecha_emision", nullable = false)
    private LocalDateTime fechaEmision;

    @Column(name = "motivo_ingreso", length = 100, nullable = false)
    private String motivoIngreso;

    @Column(name = "estado_general", length = 100, nullable = false)
    private String estadoGeneral;

    @Column(name = "problema_reportado", nullable = false)
    private String problemaReportado;

    @Column(name = "estado", nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoPresupuesto estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "id_bicicleta",
            nullable = false)
    private Bicicleta bicicleta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "id_cliente",
            nullable = false)
    private Cliente cliente;

    @OneToMany(
            mappedBy = "presupuesto",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private Set<DetallePresupuesto> detalles = new HashSet<>();


    @Column(name = "subtotal", nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;

    @Column(name = "total_iva", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalIva;

    @Column(name = "total", nullable = false, precision = 12, scale = 2)
    private BigDecimal total;

    public Presupuesto(){

    }

    public Presupuesto(Long id, String numero, LocalDateTime fechaEmision, String motivoIngreso, String estadoGeneral, String problemaReportado, EstadoPresupuesto estado, Bicicleta bicicleta, Cliente cliente, Set<DetallePresupuesto> detalles, BigDecimal subtotal, BigDecimal totalIva, BigDecimal total) {
        this.id = id;
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.motivoIngreso = motivoIngreso;
        this.estadoGeneral = estadoGeneral;
        this.problemaReportado = problemaReportado;
        this.estado = estado;
        this.bicicleta = bicicleta;
        this.cliente = cliente;
        this.detalles = detalles;
        this.subtotal = subtotal;
        this.totalIva = totalIva;
        this.total = total;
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

    public EstadoPresupuesto getEstado() {
        return estado;
    }

    public void setEstado(EstadoPresupuesto estado) {
        this.estado = estado;
    }

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    public void setBicicleta(Bicicleta bicicleta) {
        this.bicicleta = bicicleta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Set<DetallePresupuesto> getDetalles() {
        return detalles;
    }

    public void agregarDetalle(DetallePresupuesto detalle) {
        this.detalles.add(detalle);
        detalle.setPresupuesto(this);
    }
    public void eliminarDetalle(DetallePresupuesto detalle) {
        this.detalles.remove(detalle);
        detalle.setPresupuesto(null);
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

    @Override
    public String toString() {
        return "Presupuesto{" +
                "id=" + id +
                ", numero='" + numero + '\'' +
                ", fechaEmision=" + fechaEmision +
                ", motivoIngreso='" + motivoIngreso + '\'' +
                ", estadoGeneral='" + estadoGeneral + '\'' +
                ", problemaReportado='" + problemaReportado + '\'' +
                ", estado='" + estado + '\'' +
                ", subtotal=" + subtotal +
                ", totalIva=" + totalIva +
                ", total=" + total +
                '}';
    }
}
