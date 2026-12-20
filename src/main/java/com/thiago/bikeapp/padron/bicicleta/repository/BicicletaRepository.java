package com.thiago.bikeapp.padron.bicicleta.repository;

import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface BicicletaRepository extends JpaRepository<Bicicleta,Long> {

}
