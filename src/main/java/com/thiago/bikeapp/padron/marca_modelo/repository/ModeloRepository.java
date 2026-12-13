package com.thiago.bikeapp.padron.marca_modelo.repository;

import com.thiago.bikeapp.padron.marca_modelo.domain.Modelo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ModeloRepository extends JpaRepository<Modelo, Long> {

    List<Modelo> findModelosByMarca_Id(Long marcaId);


    @Query("""
    SELECT m
    FROM Modelo m
    JOIN FETCH m.marca marca
    WHERE LOWER (
            CONCAT(
                CONCAT(marca.nombreMarca, ' '),
                 m.nombreModelo)
          )LIKE LOWER (CONCAT('%', :search, '%'))
    LIMIT 15
    """)
    List<Modelo> search(@Param("search") String search);
}
