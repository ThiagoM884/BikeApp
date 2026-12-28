package com.thiago.bikeapp.padron.servicio.domain;


import com.thiago.bikeapp.padron.alicuota.domain.Alicuota;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "servicio", schema = "padron")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "codigo", nullable = false, unique = true)
    private String codigo;

    @Column(name = "precio", scale = 12, precision = 2, nullable = false)
    private BigDecimal precio;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria_serv", nullable = false)
    private CategoriaServicio categoriaServicio;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_alicuota_iva", nullable = false)
    private Alicuota alicuota;

    public Servicio(){}

    public Servicio(Alicuota alicuota, CategoriaServicio categoriaServicio, Boolean activo, BigDecimal precio, String codigo, String nombre, Long id) {
        this.alicuota = alicuota;
        this.categoriaServicio = categoriaServicio;
        this.activo = activo;
        this.precio = precio;
        this.codigo = codigo;
        this.nombre = nombre;
        this.id = id;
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

    public CategoriaServicio getCategoriaServicio() {
        return categoriaServicio;
    }

    public void setCategoriaServicio(CategoriaServicio categoriaServicio) {
        this.categoriaServicio = categoriaServicio;
    }

    public Alicuota getAlicuota() {
        return alicuota;
    }

    public void setAlicuota(Alicuota alicuota) {
        this.alicuota = alicuota;
    }
}
