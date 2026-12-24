package com.thiago.bikeapp.padron.cliente.repository;

import com.thiago.bikeapp.padron.cliente.domain.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Long> {



    // Query para busqueda general
    @Query("""
    SELECT c
    FROM Cliente c
    WHERE (
        :q IS NULL
        OR LOWER(c.nombre) LIKE LOWER(CONCAT('%', :q, '%'))
        OR c.dni LIKE CONCAT('%', :q, '%')
        OR LOWER(c.email) LIKE LOWER(CONCAT('%', :q, '%'))
        OR c.telefono LIKE CONCAT('%', :q, '%')
        )
    """)
    List<Cliente> buscar(@Param("q") String q);




    @Query("""
    SELECT c
    FROM Cliente c
    WHERE (
        LOWER(c.nombre) LIKE LOWER(CONCAT('%', :q, '%'))
        OR c.dni LIKE CONCAT('%', :q, '%')
        OR LOWER(c.email) LIKE LOWER(CONCAT('%', :q, '%'))
        OR c.telefono LIKE CONCAT('%', :q, '%')
        OR :q IS NULL
        ) AND c.estado = :e
    """)
    Page<Cliente> getAll(@Param("q") String q, Pageable pageable, @Param("e") Boolean estado);
}
