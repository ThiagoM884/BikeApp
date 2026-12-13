package com.thiago.bikeapp.padron.marca_modelo.repository;

import com.thiago.bikeapp.padron.marca_modelo.domain.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarcaRepository extends JpaRepository<Marca,Long> {

    List<Marca> findByNombreMarcaContainsIgnoreCase(String nombreMarca);
    Marca findByNombreMarcaIgnoreCase(String nombre);
}
