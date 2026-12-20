package com.thiago.bikeapp.padron.cliente.domain;

import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "cliente", schema = "padron")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "telefono", length = 50, nullable = false)
    private String telefono;

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @Column(name = "dni", length = 50, unique = true)
    private String dni;

    @Column(name = "email", length = 255)
    private String email;

    @Column(name = "direccion", length = 255)
    private String direccion;

    @Column(name = "estado", nullable = false)
    private boolean estado;

    @Column(name = "descripcion", length = 255)
    private String descripcion;

    @OneToMany(mappedBy = "cliente")
    private Set<Bicicleta> bicicletas = new HashSet<>();

    public Cliente(Long id, String telefono, String nombre, String dni, String email, String direccion, boolean estado, String descripcion, Set<Bicicleta> bicicletas) {
        this.id = id;
        this.telefono = telefono;
        this.nombre = nombre;
        this.dni = dni;
        this.email = email;
        this.direccion = direccion;
        this.estado = estado;
        this.descripcion = descripcion;
        this.bicicletas = bicicletas;
    }

    public Cliente() {};

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Set<Bicicleta> getBicicletas() {
        return bicicletas;
    }

    public void agregarBicicleta(Bicicleta bicicleta) {
        this.bicicletas.add(bicicleta);
        bicicleta.setCliente(this);
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", telefono='" + telefono + '\'' +
                ", nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", email='" + email + '\'' +
                ", direccion='" + direccion + '\'' +
                ", estado=" + estado +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
