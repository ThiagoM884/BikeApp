package com.thiago.bikeapp.padron.alicuota.controller;

import com.thiago.bikeapp.padron.alicuota.domain.Alicuota;
import com.thiago.bikeapp.padron.alicuota.dto.AlicuotaDto;
import com.thiago.bikeapp.padron.alicuota.service.IAlicuotaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/alicuotas")
public class AlicuotaController {

    private final IAlicuotaService alicuotaService;

    public AlicuotaController(IAlicuotaService alicuotaService) {
        this.alicuotaService = alicuotaService;
    }

    @GetMapping
    public ResponseEntity<List<AlicuotaDto>> getAllAlicuotas() {

        List<Alicuota> alicuotaList = alicuotaService.getAll();

        List<AlicuotaDto> alicuotas = alicuotaList
                .stream()
                .map(alicuota -> new AlicuotaDto(alicuota.getId(),alicuota.getNombre(),alicuota.getPorcentaje(), alicuota.getActivo()))
                .toList();

        return new ResponseEntity<>(alicuotas, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<AlicuotaDto> saveAlicuota(@Valid @RequestBody AlicuotaDto alicuotaRequest) {
        Alicuota alicuota = alicuotaService.saveAlicuota(alicuotaRequest);

        return new ResponseEntity<>(
                new AlicuotaDto(alicuota.getId(), alicuota.getNombre(), alicuota.getPorcentaje(),alicuota.getActivo()),
                HttpStatus.CREATED
        );

    }

    @PutMapping("/{id}")
    public ResponseEntity<AlicuotaDto> updateAlicuota(@PathVariable Long id,
                                                      @Valid @RequestBody AlicuotaDto alicuotaRequest) {

        Alicuota alicuota = alicuotaService.updateAlicuota(id, alicuotaRequest);

        return new ResponseEntity<>(
                new AlicuotaDto(alicuota.getId(), alicuota.getNombre(), alicuota.getPorcentaje(),alicuota.getActivo()),
                HttpStatus.OK
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlicuota(@PathVariable Long id) {
        alicuotaService.deleteAlicuota(id);

        return ResponseEntity
                .noContent()
                .build();
    }

    @PatchMapping("/{id}/activar")
    public ResponseEntity<AlicuotaDto> activarAlicuota(@PathVariable Long id) {

        Alicuota alicuota = alicuotaService.activarAlicuota(id);

        return new ResponseEntity<>(
                new AlicuotaDto(alicuota.getId(), alicuota.getNombre(), alicuota.getPorcentaje(),alicuota.getActivo()),
                HttpStatus.OK
        );
    }
}
