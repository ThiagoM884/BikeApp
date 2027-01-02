package com.thiago.bikeapp.taller.presupuesto.repository.specification;

import com.thiago.bikeapp.taller.presupuesto.domain.EstadoPresupuesto;
import com.thiago.bikeapp.taller.presupuesto.domain.Presupuesto;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class PresupuestoSpecification {

    private PresupuestoSpecification() {}

    public static Specification<Presupuesto> conFiltros(
            EstadoPresupuesto estado,
            Long clienteId,
            LocalDateTime fechaInicial,
            LocalDateTime fechaFinal
    ) {
        return ((root, query, cb) -> {
            Predicate predicate = cb.conjunction();

            if(estado != null ) {
               predicate = cb.and(predicate,
                       cb.equal(root.get("estado"), estado)
               );
            }

            if(clienteId != null) {
                predicate = cb.and(predicate,
                        cb.equal(root.get("cliente").get("id"), clienteId)
                );
            }

            if(fechaInicial != null ) {
                predicate = cb.and(predicate,
                        cb.greaterThanOrEqualTo(root.get("fechaEmision"), fechaInicial)
                );
            }

            if(fechaFinal != null) {
                predicate = cb.and(predicate,
                        cb.lessThan(root.get("fechaEmision"), fechaFinal)
                );
            }

            return predicate;
        });
    }
}
