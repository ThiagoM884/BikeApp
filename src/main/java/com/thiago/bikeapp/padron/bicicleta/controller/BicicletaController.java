package com.thiago.bikeapp.padron.bicicleta.controller;

import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import com.thiago.bikeapp.padron.bicicleta.dto.BicicletaResponse;
import com.thiago.bikeapp.padron.bicicleta.mapper.BicicletaMapper;
import com.thiago.bikeapp.padron.bicicleta.service.IBicicletaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bicicletas")
public class BicicletaController {

    private final IBicicletaService bicicletaService;
    private final BicicletaMapper bicicletaMapper;

    public BicicletaController(IBicicletaService bicicletaService, BicicletaMapper bicicletaMapper) {
        this.bicicletaService = bicicletaService;
        this.bicicletaMapper = bicicletaMapper;
    }

    @GetMapping
    public ResponseEntity<List<BicicletaResponse>> getAllBicicletas(@RequestParam(required = false, name = "numeroSerie") String numeroSerie) {
        List<Bicicleta> bicicletaList = bicicletaService.obtenerBicicletas(numeroSerie);

        return new ResponseEntity<>(
                bicicletaMapper.toDtoBicicletaList(bicicletaList),
                HttpStatus.OK
        );

    }
}
