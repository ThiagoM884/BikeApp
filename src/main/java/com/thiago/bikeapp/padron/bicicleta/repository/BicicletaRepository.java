package com.thiago.bikeapp.padron.bicicleta.repository;

import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface BicicletaRepository extends JpaRepository<Bicicleta,Long> {
    List<Bicicleta> findByCliente_Id(Long clienteId);

    List<Bicicleta> findByNumeroSerieContainsIgnoreCase(String numeroSerie);
    
    Optional<Bicicleta> findByCliente_IdAndId(Long clienteId, Long idBicicleta);
}
