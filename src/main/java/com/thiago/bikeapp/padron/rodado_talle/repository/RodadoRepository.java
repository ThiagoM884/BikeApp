package com.thiago.bikeapp.padron.rodado_talle.repository;

import com.thiago.bikeapp.padron.rodado_talle.domain.Rodado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RodadoRepository extends JpaRepository<Rodado, Integer> {


}
