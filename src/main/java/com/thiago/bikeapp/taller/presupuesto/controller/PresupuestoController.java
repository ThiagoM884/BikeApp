package com.thiago.bikeapp.taller.presupuesto.controller;


import com.thiago.bikeapp.taller.presupuesto.domain.Presupuesto;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoRequest;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoResponse;
import com.thiago.bikeapp.taller.presupuesto.mapper.PresupuestoMapper;
import com.thiago.bikeapp.taller.presupuesto.service.IPresupuestoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/presupuestos")
public class PresupuestoController {

    private final IPresupuestoService presupuestoService;
    private final PresupuestoMapper presupuestoMapper;

    public PresupuestoController(IPresupuestoService presupuestoService, PresupuestoMapper presupuestoMapper) {
        this.presupuestoService = presupuestoService;
        this.presupuestoMapper = presupuestoMapper;
    }

    @PostMapping
    public ResponseEntity<PresupuestoResponse> savePresupuesto(@Valid @RequestBody PresupuestoRequest request) {

        Presupuesto presupuesto = presupuestoService.savePresupuesto(request);

        return new ResponseEntity<>(
                presupuestoMapper.toDto(presupuesto),
                HttpStatus.CREATED
        );
    }
}
