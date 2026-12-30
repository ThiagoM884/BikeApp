package com.thiago.bikeapp.taller.presupuesto.service;


import com.thiago.bikeapp.padron.alicuota.domain.Alicuota;
import com.thiago.bikeapp.padron.alicuota.service.IAlicuotaService;
import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import com.thiago.bikeapp.padron.bicicleta.service.IBicicletaService;
import com.thiago.bikeapp.padron.cliente.domain.Cliente;
import com.thiago.bikeapp.padron.cliente.service.IClienteService;
import com.thiago.bikeapp.padron.servicio.domain.Servicio;
import com.thiago.bikeapp.padron.servicio.service.IServicioService;
import com.thiago.bikeapp.taller.presupuesto.domain.DetallePresupuesto;
import com.thiago.bikeapp.taller.presupuesto.domain.EstadoPresupuesto;
import com.thiago.bikeapp.taller.presupuesto.domain.Presupuesto;
import com.thiago.bikeapp.taller.presupuesto.dto.DetallePresupuestoRequest;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoRequest;
import com.thiago.bikeapp.taller.presupuesto.mapper.PresupuestoMapper;
import com.thiago.bikeapp.taller.presupuesto.repository.PresupuestoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Service
public class PresupuestoServiceImpl implements IPresupuestoService {

    private final IClienteService clienteService;
    private final IBicicletaService bicicletaService;

    private final IAlicuotaService alicuotaService;
    private final IServicioService servicioService;
    private final PresupuestoRepository presupuestoRepository;
    private final PresupuestoMapper presupuestoMapper;

    public PresupuestoServiceImpl(IClienteService clienteService, IBicicletaService bicicletaService, IAlicuotaService alicuotaService, IServicioService servicioService, PresupuestoRepository presupuestoRepository, PresupuestoMapper presupuestoMapper) {
        this.clienteService = clienteService;
        this.bicicletaService = bicicletaService;
        this.alicuotaService = alicuotaService;
        this.servicioService = servicioService;
        this.presupuestoRepository = presupuestoRepository;
        this.presupuestoMapper = presupuestoMapper;
    }

    @Override
    @Transactional
    public Presupuesto savePresupuesto(PresupuestoRequest request) {

        if(request.getDetalles().isEmpty()) {
            throw new RuntimeException("No se puede crear un presupuesto sin servicios asignados");
        }


        Cliente cliente = clienteService.getClienteById(request.getIdCliente());
        Bicicleta bicicleta = bicicletaService.buscarPorId(request.getIdCliente(), request.getIdBicicleta());


        if( !bicicleta.getCliente().getId().equals(cliente.getId()) ) {
            throw new RuntimeException("La bicicleta asignada no corresponde al cliente. ");
        }


        Presupuesto presupuesto = presupuestoMapper.toEntity(request);
        presupuesto.setCliente( cliente );
        presupuesto.setBicicleta( bicicleta );
        presupuesto.setEstado(String.valueOf(EstadoPresupuesto.BORRADOR));
        presupuesto.setFechaEmision(LocalDate.now());
        presupuesto.setNumero( String.format("PRES-%06d", presupuestoRepository.getNextValueSequence()));



        BigDecimal subtotalGeneral = BigDecimal.ZERO;
        BigDecimal importeIvaGeneral = BigDecimal.ZERO;
        BigDecimal totalGeneral = BigDecimal.ZERO;

        for(DetallePresupuestoRequest requestDetalles: request.getDetalles()) {
            Servicio servicio = servicioService.findServicioById(requestDetalles.getIdServicio());
            Alicuota alicuota = alicuotaService.findById(servicio.getAlicuota().getId());

            if(servicio.getActivo() && alicuota.getActivo()) {

                // iva = porcentaje / 100; Ex: 21 / 100 = 0.21
                BigDecimal divisorIva = alicuota.getPorcentaje().divide(BigDecimal.valueOf(100), 3, RoundingMode.HALF_UP);
                BigDecimal subtotal = servicio.getPrecio().multiply(BigDecimal.valueOf(requestDetalles.getCantidad())).setScale(2, RoundingMode.HALF_UP);
                BigDecimal importeIva = subtotal.multiply(divisorIva).setScale(2, RoundingMode.HALF_UP);
                BigDecimal total = subtotal.add(importeIva);

                DetallePresupuesto detallePresupuesto = new DetallePresupuesto(
                        null,
                        servicio.getNombre(),
                        requestDetalles.getCantidad(),
                        servicio.getPrecio(),
                        null,
                        servicio,
                        alicuota.getPorcentaje(),
                        subtotal,
                        importeIva,
                        total
                        );

                presupuesto.agregarDetalle(detallePresupuesto);
                subtotalGeneral = subtotalGeneral.add(subtotal);
                importeIvaGeneral = importeIvaGeneral.add(importeIva);
                totalGeneral = totalGeneral.add(total);

            }

        }
        presupuesto.setSubtotal(subtotalGeneral);
        presupuesto.setTotalIva(importeIvaGeneral);
        presupuesto.setTotal(totalGeneral);

        return presupuestoRepository.save(presupuesto);
    }
}
