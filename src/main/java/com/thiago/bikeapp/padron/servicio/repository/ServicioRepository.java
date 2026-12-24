package com.thiago.bikeapp.padron.servicio.repository;

import com.thiago.bikeapp.padron.servicio.domain.Servicio;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio,Long> {

    List<Servicio> findAllByCategoriaServicio_Id(Long idCategoria);


    @Query("""
        SELECT s
        FROM Servicio s
        WHERE (
            LOWER(s.nombre) LIKE LOWER(CONCAT('%', :q , '%'))
            OR LOWER(s.codigo) LIKE LOWER(CONCAT('%', :q , '%'))
            OR :q IS NULL)
            AND s.activo = :b
        """)
    Page<Servicio> buscar(@Param("q") String query, Pageable page, @Param("b") Boolean active);


    List<Servicio> findByActivoTrueAndCategoriaServicio_ActivoTrue(Pageable page);
}
