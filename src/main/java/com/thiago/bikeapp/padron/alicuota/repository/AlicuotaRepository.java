package com.thiago.bikeapp.padron.alicuota.repository;

import com.thiago.bikeapp.padron.alicuota.domain.Alicuota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlicuotaRepository extends JpaRepository<Alicuota, Long> {
}
