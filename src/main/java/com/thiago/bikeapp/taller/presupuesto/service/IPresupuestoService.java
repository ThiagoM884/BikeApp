package com.thiago.bikeapp.taller.presupuesto.service;

import com.thiago.bikeapp.taller.presupuesto.domain.EstadoPresupuesto;
import com.thiago.bikeapp.taller.presupuesto.domain.Presupuesto;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoRequest;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface IPresupuestoService {

    Page<PresupuestoResponse> findAllByFiltros(EstadoPresupuesto estado, Long clienteId, LocalDate fechaInicial, LocalDate fechaFin, Pageable pageable);
    Presupuesto findById(Long idPresupuesto);
    Presupuesto savePresupuesto(PresupuestoRequest request);
}
