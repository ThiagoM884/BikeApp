package com.thiago.bikeapp.taller.presupuesto.controller;


import com.thiago.bikeapp.taller.presupuesto.domain.EstadoPresupuesto;
import com.thiago.bikeapp.taller.presupuesto.domain.Presupuesto;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoRequest;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoResponse;
import com.thiago.bikeapp.taller.presupuesto.mapper.PresupuestoMapper;
import com.thiago.bikeapp.taller.presupuesto.service.IPresupuestoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/presupuestos")
public class PresupuestoController {

    private final IPresupuestoService presupuestoService;
    private final PresupuestoMapper presupuestoMapper;

    public PresupuestoController(IPresupuestoService presupuestoService, PresupuestoMapper presupuestoMapper) {
        this.presupuestoService = presupuestoService;
        this.presupuestoMapper = presupuestoMapper;
    }

    @GetMapping
    public ResponseEntity<Page<PresupuestoResponse>> getPresupuestos(
            @RequestParam(required = false, name = "estado") EstadoPresupuesto estado,
            @RequestParam(required = false, name = "clienteId") Long clienteId,
            @RequestParam(required = false, name = "fechaInicial") LocalDate fechaInicial,
            @RequestParam(required = false, name = "fechaFinal") LocalDate fechaFinal,
            @PageableDefault(size = 10, page = 0) Pageable pageable
    ) {
        Page<PresupuestoResponse> presupuestos = presupuestoService.findAllByFiltros(estado, clienteId, fechaInicial, fechaFinal, pageable);

        return new ResponseEntity<>(
                presupuestos,
                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<PresupuestoResponse> findByIdPresupuesto(@PathVariable Long id) {

        Presupuesto presupuesto = presupuestoService.findById(id);


        return new ResponseEntity<>(
                presupuestoMapper.toDto(presupuesto),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<PresupuestoResponse> savePresupuesto(@Valid @RequestBody PresupuestoRequest request) {

        Presupuesto presupuesto = presupuestoService.savePresupuesto(request);

        return new ResponseEntity<>(
                presupuestoMapper.toDto(presupuesto),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<PresupuestoResponse> updatePresupuesto(@PathVariable Long id,
                                                                 @Valid @RequestBody PresupuestoRequest request) {

        Presupuesto presupuesto = presupuestoService.updatePresupuesto(id, request);

        return new ResponseEntity<>(
                presupuestoMapper.toDto(presupuesto),
                HttpStatus.OK
        );
    }


    @PatchMapping("/{id}/enviar")
    public ResponseEntity<PresupuestoResponse> enviarPresupuesto(@PathVariable Long id) {
        Presupuesto presupuesto = presupuestoService.enviarPresupuesto(id);
        return new ResponseEntity<>(
                presupuestoMapper.toDto(presupuesto),
                HttpStatus.OK
        );
    }


    @PatchMapping("/{id}/aprobar")
    public ResponseEntity<PresupuestoResponse> aprobarPresupuesto(@PathVariable Long id) {
        Presupuesto presupuesto = presupuestoService.aprobarPresupuesto(id);


        return new ResponseEntity<>(
                presupuestoMapper.toDto(presupuesto),
                HttpStatus.OK
        );

    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<PresupuestoResponse> cancelarPresupuesto(@PathVariable Long id) {
        Presupuesto presupuesto = presupuestoService.cancelarPresupuesto(id);

        return new ResponseEntity<>(
                presupuestoMapper.toDto(presupuesto),
                HttpStatus.OK
        );
    }

    @PatchMapping("/{id}/rechazar")
    public ResponseEntity<PresupuestoResponse> rechazarPresupuesto(@PathVariable Long id) {
        Presupuesto presupuesto = presupuestoService.rechazarPresupuesto(id);

        return new ResponseEntity<>(
                presupuestoMapper.toDto(presupuesto),
                HttpStatus.OK
        );
    }
}
