package com.thiago.bikeapp.padron.servicio.repository;

import com.thiago.bikeapp.padron.servicio.domain.CategoriaServicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaServicioRepository extends JpaRepository<CategoriaServicio, Long> {

    List<CategoriaServicio> findByNombreContainsIgnoreCase(String nombre);
}
