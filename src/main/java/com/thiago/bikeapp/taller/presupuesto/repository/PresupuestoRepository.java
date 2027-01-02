package com.thiago.bikeapp.taller.presupuesto.repository;

import com.thiago.bikeapp.taller.presupuesto.domain.Presupuesto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface PresupuestoRepository extends JpaRepository<Presupuesto, Long>,
        JpaSpecificationExecutor<Presupuesto> {



    @Query(value="SELECT NEXTVAL('padron.secuencia_presupuesto')", nativeQuery = true)
    Long getNextValueSequence();
}
