package com.thiago.bikeapp.taller.presupuesto.domain;

import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import com.thiago.bikeapp.padron.cliente.domain.Cliente;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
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

    @Column(name = "fecha", nullable = false)
    private LocalDate fechaEmision;

    @Column(name = "motivo_ingreso", length = 100, nullable = false)
    private String motivoIngreso;

    @Column(name = "estado_general", length = 100, nullable = false)
    private String estadoGeneral;

    @Column(name = "problema_reportado", nullable = false)
    private String problemaReportado;

    @Column(name = "estado", nullable = false)
    private String estado;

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

    public Presupuesto(BigDecimal total, BigDecimal totalIva, BigDecimal subtotal, Set<DetallePresupuesto> detalles, Cliente cliente, Bicicleta bicicleta, String estado, String problemaReportado, String estadoGeneral, String motivoIngreso, LocalDate fecha, String numero, Long id) {
        this.total = total;
        this.totalIva = totalIva;
        this.subtotal = subtotal;
        this.detalles = detalles;
        this.cliente = cliente;
        this.bicicleta = bicicleta;
        this.estado = estado;
        this.problemaReportado = problemaReportado;
        this.estadoGeneral = estadoGeneral;
        this.motivoIngreso = motivoIngreso;
        this.fechaEmision = fecha;
        this.numero = numero;
        this.id = id;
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

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fecha) {
        this.fechaEmision = fecha;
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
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
