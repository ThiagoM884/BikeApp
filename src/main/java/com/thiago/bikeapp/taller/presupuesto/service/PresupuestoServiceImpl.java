package com.thiago.bikeapp.taller.presupuesto.service;


import com.thiago.bikeapp.padron.alicuota.domain.Alicuota;
import com.thiago.bikeapp.padron.alicuota.service.IAlicuotaService;
import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import com.thiago.bikeapp.padron.bicicleta.service.IBicicletaService;
import com.thiago.bikeapp.padron.cliente.domain.Cliente;
import com.thiago.bikeapp.padron.cliente.service.IClienteService;
import com.thiago.bikeapp.padron.servicio.domain.Servicio;
import com.thiago.bikeapp.padron.servicio.service.IServicioService;
import com.thiago.bikeapp.shared.exception.ResourceNotFoundException;
import com.thiago.bikeapp.taller.presupuesto.domain.DetallePresupuesto;
import com.thiago.bikeapp.taller.presupuesto.domain.EstadoPresupuesto;
import com.thiago.bikeapp.taller.presupuesto.domain.Presupuesto;
import com.thiago.bikeapp.taller.presupuesto.dto.DetallePresupuestoRequest;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoRequest;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoResponse;
import com.thiago.bikeapp.taller.presupuesto.mapper.PresupuestoMapper;
import com.thiago.bikeapp.taller.presupuesto.repository.PresupuestoRepository;
import com.thiago.bikeapp.taller.presupuesto.repository.specification.PresupuestoSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PresupuestoServiceImpl implements IPresupuestoService {

    private final IClienteService clienteService;
    private final IBicicletaService bicicletaService;

    private final IServicioService servicioService;
    private final PresupuestoRepository presupuestoRepository;
    private final PresupuestoMapper presupuestoMapper;

    public PresupuestoServiceImpl(IClienteService clienteService, IBicicletaService bicicletaService, IServicioService servicioService, PresupuestoRepository presupuestoRepository, PresupuestoMapper presupuestoMapper) {
        this.clienteService = clienteService;
        this.bicicletaService = bicicletaService;
        this.servicioService = servicioService;
        this.presupuestoRepository = presupuestoRepository;
        this.presupuestoMapper = presupuestoMapper;
    }

    @Override
    public Page<PresupuestoResponse> findAllByFiltros(EstadoPresupuesto estado, Long clienteId, LocalDate fechaInicial, LocalDate fechaFin, Pageable pageable) {
        Page<Presupuesto> pagePresupuesto;


        LocalDateTime inicio = fechaInicial != null ? fechaInicial.atStartOfDay() : null;
        LocalDateTime fin = fechaFin != null ? fechaFin.atStartOfDay() : null;

        pagePresupuesto = presupuestoRepository.findAll(
                PresupuestoSpecification.conFiltros(
                        estado,
                        clienteId,
                        inicio,
                        fin
                ),
                pageable
        );

        List<PresupuestoResponse> presupuestos = pagePresupuesto.stream()
                .map(presupuestoMapper::toDto).toList();

        return new PageImpl<>(
                presupuestos,
                pageable,
                pagePresupuesto.getTotalElements()
        );
    }

    @Override
    public Presupuesto findById(Long idPresupuesto) {
        return presupuestoRepository.findById(idPresupuesto).orElseThrow(
                () -> new ResourceNotFoundException("No se encontro el presupuesto con id: " + idPresupuesto)
        );
    }

    @Override
    @Transactional
    public Presupuesto savePresupuesto(PresupuestoRequest request) {

        validarDetalles(request);

        Cliente cliente = clienteService.getClienteById(
                request.getIdCliente()
        );

        Bicicleta bicicleta = bicicletaService.buscarPorId(
                request.getIdCliente(),
                request.getIdBicicleta()
        );

        Presupuesto presupuesto = presupuestoMapper.toEntity(request);

        presupuesto.setCliente(cliente);
        presupuesto.setBicicleta(bicicleta);
        presupuesto.setEstado(EstadoPresupuesto.BORRADOR);
        presupuesto.setFechaEmision(LocalDateTime.now());
        presupuesto.setNumero(
                generarNumeroPresupuesto()
        );

        BigDecimal subtotalGeneral = BigDecimal.ZERO;
        BigDecimal importeIvaGeneral = BigDecimal.ZERO;
        BigDecimal totalGeneral = BigDecimal.ZERO;

        for (DetallePresupuestoRequest detalleRequest : request.getDetalles()) {

            Servicio servicio = servicioService.findServicioById(
                    detalleRequest.getIdServicio()
            );

            validarServicio(servicio);

            DetallePresupuesto detalle = construirDetalle(servicio, detalleRequest);

            presupuesto.agregarDetalle(detalle);

            subtotalGeneral = subtotalGeneral.add(detalle.getSubtotal());
            importeIvaGeneral = importeIvaGeneral.add(detalle.getImporteIva());
            totalGeneral = totalGeneral.add(detalle.getTotal());
        }

        presupuesto.setSubtotal(subtotalGeneral);
        presupuesto.setTotalIva(importeIvaGeneral);
        presupuesto.setTotal(totalGeneral);

        return presupuestoRepository.save(presupuesto);

    }


    private void validarDetalles(PresupuestoRequest request) {
        if(request.getDetalles() == null || request.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("El presupuesto debe contener al menos un servicio");
        }
    }

    private void validarServicio(Servicio servicio) {

        if(!Boolean.TRUE.equals(servicio.getActivo())) {
            throw new IllegalArgumentException("El servicio: " + servicio.getNombre() + "está inactivo");
        }

        if(!Boolean.TRUE.equals(servicio.getAlicuota().getActivo())) {
            throw new IllegalArgumentException("La alicuota del servicio está inactiva");
        }

    }

    private String generarNumeroPresupuesto() {
        Long secuencia = presupuestoRepository.getNextValueSequence();
        return String.format("PRES-%06d", secuencia);
    }

    private DetallePresupuesto construirDetalle(Servicio servicio, DetallePresupuestoRequest request) {
        Alicuota alicuota = servicio.getAlicuota();

        BigDecimal precioUnitario = servicio.getPrecio();

        BigDecimal subtotal = precioUnitario
                .multiply(BigDecimal.valueOf(request.getCantidad()))
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal importeIva = subtotal
                .multiply(alicuota.getPorcentaje().movePointLeft(2))
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal total = subtotal.add(importeIva);

        return new DetallePresupuesto(
                null,
                servicio.getNombre(),
                request.getCantidad(),
                precioUnitario,
                null,
                servicio,
                alicuota.getPorcentaje(),
                subtotal,
                importeIva,
                total
        );

    }
}
