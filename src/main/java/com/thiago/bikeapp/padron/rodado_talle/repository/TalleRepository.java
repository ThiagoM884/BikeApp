package com.thiago.bikeapp.padron.rodado_talle.repository;

import com.thiago.bikeapp.padron.rodado_talle.domain.Talle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TalleRepository extends JpaRepository<Talle, Integer> {
    Integer id(Integer id);
}
