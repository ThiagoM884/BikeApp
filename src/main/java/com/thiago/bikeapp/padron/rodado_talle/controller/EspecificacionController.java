package com.thiago.bikeapp.padron.rodado_talle.controller;

import com.thiago.bikeapp.padron.rodado_talle.domain.Rodado;
import com.thiago.bikeapp.padron.rodado_talle.domain.Talle;
import com.thiago.bikeapp.padron.rodado_talle.dto.RodadoDto;
import com.thiago.bikeapp.padron.rodado_talle.dto.TalleDto;
import com.thiago.bikeapp.padron.rodado_talle.mapper.EspecificacionMapper;
import com.thiago.bikeapp.padron.rodado_talle.service.IEspecificacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/especificacion/")
public class EspecificacionController {

    private final EspecificacionMapper especificacionMapper;
    private final IEspecificacionService especificacionService;

    public EspecificacionController(EspecificacionMapper especificacionMapper, IEspecificacionService especificacionService) {
        this.especificacionMapper = especificacionMapper;
        this.especificacionService = especificacionService;
    }

    @GetMapping("/talles")
    public ResponseEntity<List<TalleDto>> getAllTalles() {

        List<Talle> talles = especificacionService.getAllTalles();
        return new ResponseEntity<>
                (
                        especificacionMapper.toDtoTalleList(talles),
                        HttpStatus.OK
                );


    }
    @GetMapping("/talles/{idTalle}")
    public ResponseEntity<TalleDto> getTalleById(@PathVariable Integer idTalle) {
        Talle talleBuscado = especificacionService.findByIdTalle(idTalle);

        return new ResponseEntity<>(
                especificacionMapper.toDtoTalle(talleBuscado),
                HttpStatus.OK
       );
    }

    @PostMapping("/talles")
    public ResponseEntity<TalleDto> saveTalle(@Valid @RequestBody TalleDto talleRequest) {
        Talle talleGuardado = especificacionService.saveTalle(talleRequest);

        return new ResponseEntity<>(
                especificacionMapper.toDtoTalle(talleGuardado),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/talles/{idTalle}")
    public ResponseEntity<TalleDto> updateTalle(@PathVariable Integer idTalle,
                                                @Valid @RequestBody TalleDto talleRequest){
        Talle talleActualizado = especificacionService.updateTalle(idTalle, talleRequest);

        return new ResponseEntity<>(
                especificacionMapper.toDtoTalle(talleActualizado),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/talles/{idTalle}")
    public ResponseEntity<Void> deleteTalle(@PathVariable Integer idTalle) {
        especificacionService.deleteTalle(idTalle);

        return ResponseEntity
                .noContent()
                .build();
    }

    @GetMapping("/rodados")
    public ResponseEntity<List<RodadoDto>> getAllRodados() {
        List<Rodado> rodados = especificacionService.getAllRodados();

        return new ResponseEntity<>(
                especificacionMapper.toDtoRodadoList(rodados),
                HttpStatus.OK
        );
    }

    @GetMapping("/rodados/{idRodado}")
    public ResponseEntity<RodadoDto> getRodadoById(@PathVariable Integer idRodado) {
        Rodado rodadoBuscado = especificacionService.findByIdRodado(idRodado);

        return new ResponseEntity<>(
                especificacionMapper.toDtoRodado(rodadoBuscado),
                HttpStatus.OK
        );
    }

    @PostMapping("/rodados")
    public ResponseEntity<RodadoDto> saveRodado(@Valid @RequestBody RodadoDto rodadoRequest) {
        Rodado rodadoGuardado = especificacionService.saveRodado(rodadoRequest);

        return new ResponseEntity<>(
                especificacionMapper.toDtoRodado(rodadoGuardado),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/rodados/{idRodado}")
    public ResponseEntity<RodadoDto> updateRodado(@PathVariable Integer idRodado,
                                                  @Valid @RequestBody RodadoDto rodadoRequest) {
        Rodado rodadoActualizado = especificacionService.updateRodado(idRodado, rodadoRequest);

        return new ResponseEntity<>(
                especificacionMapper.toDtoRodado(rodadoActualizado),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/rodados/{idRodado}")
    public ResponseEntity<RodadoDto> deleteRodado(@PathVariable Integer idRodado) {
        especificacionService.deleteRodado(idRodado);

        return ResponseEntity
                .noContent()
                .build();
    }
}
