package com.thiago.bikeapp.padron.cliente.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ClienteRequest {

    @NotNull(message = "El telefono es obligatorio")
    @NotBlank(message = "El telefono no puede estar vacío")
    @Size(min = 0, max = 16, message = "El telefono no puede contener más de 13 carácteres.")
    private String telefono;


    @NotNull(message = "El nombre es obligatorio")
    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 0, max = 100, message = "El nombre no puede contener más de 100 carácteres.")
    private String nombre;

    @Size(min = 0, max = 11, message = "El dni no puede contener más de 11 carácteres.")
    private String dni;


    @Email(message = "El email no es válido")
    private String email;

    @Size(min = 0,max = 255, message = "La dirección no puede contener más de 255 carácteres.")
    private String direccion;

    @NotNull(message = "El estado es obligatorio")
    private Boolean estado;

    @Size(min = 0, max = 255, message = "La descripción no puede contener más de 255 carácteres.")
    private String descripcion;

    public ClienteRequest(){}

    public ClienteRequest(String telefono, String nombre, String dni, String email, String direccion, Boolean estado, String descripcion ) {
        this.telefono = telefono;
        this.nombre = nombre;
        this.dni = dni;
        this.email = email;
        this.direccion = direccion;
        this.estado = estado;
        this.descripcion = descripcion;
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

    public Boolean isEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
