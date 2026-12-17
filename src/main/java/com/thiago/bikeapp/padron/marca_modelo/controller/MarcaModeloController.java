package com.thiago.bikeapp.padron.marca_modelo.controller;

import com.thiago.bikeapp.padron.marca_modelo.domain.Marca;
import com.thiago.bikeapp.padron.marca_modelo.domain.Modelo;
import com.thiago.bikeapp.padron.marca_modelo.dto.MarcaRequest;
import com.thiago.bikeapp.padron.marca_modelo.dto.MarcaResponse;
import com.thiago.bikeapp.padron.marca_modelo.dto.ModeloRequest;
import com.thiago.bikeapp.padron.marca_modelo.dto.ModeloResponse;
import com.thiago.bikeapp.padron.marca_modelo.mapper.MarcaMapper;
import com.thiago.bikeapp.padron.marca_modelo.mapper.ModeloMapper;
import com.thiago.bikeapp.padron.marca_modelo.service.IMarcaService;
import com.thiago.bikeapp.padron.marca_modelo.service.IModeloService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/marcas-bicicleta")
public class MarcaModeloController {

    private final IMarcaService marcaService;
    private final IModeloService modeloService;
    private final MarcaMapper marcaMapper;
    private final ModeloMapper modeloMapper;

    public MarcaModeloController(IMarcaService marcaService, IModeloService modeloService, MarcaMapper marcaMapper, ModeloMapper modeloMapper) {
        this.marcaService = marcaService;
        this.modeloService = modeloService;
        this.marcaMapper = marcaMapper;
        this.modeloMapper = modeloMapper;
    }

    @GetMapping
    public ResponseEntity<List<MarcaResponse>> getAllMarcas(@RequestParam(required = false) String nombreMarca) {
        List<Marca> marcas = marcaService.getAllMarcas(nombreMarca);
        return new ResponseEntity<>(marcaMapper.toDtoList(marcas), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<MarcaResponse> saveMarca(@Valid @RequestBody MarcaRequest marcaRequest) {

        Marca marcaGuardada = marcaService.saveMarca(marcaRequest);
        return new ResponseEntity<>(marcaMapper.toDto(marcaGuardada), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMarca(@PathVariable Long id) {
        marcaService.deleteMarca(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<MarcaResponse> updateMarca(@PathVariable Long id, @Valid @RequestBody MarcaRequest marcaRequest) {

        Marca marcaActualizada = marcaService.updateMarca(marcaRequest, id);
        return new ResponseEntity<>(marcaMapper.toDto(marcaActualizada), HttpStatus.OK);
    }


    @GetMapping("/{idMarca}/modelos")
    public ResponseEntity<List<ModeloResponse>> getAllModelosByMarca(@PathVariable Long idMarca) {
        List<Modelo> modelos = modeloService.obtenerModelosByMarca(idMarca);

        return new ResponseEntity<>(modeloMapper.toDtoResponseList(modelos), HttpStatus.OK);

    }

    @GetMapping("/buscar")
    public ResponseEntity<List<ModeloResponse>> searchModelos(@RequestParam String query) {

        List<Modelo> modelos = modeloService.busquedaGeneral(query);

        return new ResponseEntity<>(modeloMapper.toDtoResponseList(modelos),HttpStatus.OK);
    }


    @PostMapping("/{id}/modelos")
    public ResponseEntity<ModeloResponse> saveModelo(@PathVariable(required = true) Long id,
                                                    @Valid @RequestBody ModeloRequest modeloRequest) {

        modeloRequest.setIdMarca(id);
        Modelo modeloGuardado = modeloService.saveModelo(modeloRequest);

        return new ResponseEntity<>(modeloMapper.toDtoResponse(modeloGuardado),HttpStatus.CREATED);
    }

    @PostMapping("/modelos/all")
    public ResponseEntity<List<ModeloResponse>> saveAllModelos(@Valid @RequestBody List<ModeloRequest> modeloRequests) {
        List<Modelo> modelos = modeloService.saveAllModelos(modeloRequests);

        return new ResponseEntity<>(modeloMapper.toDtoResponseList(modelos), HttpStatus.CREATED);
    }


    @PutMapping("/{id}/modelos/{idModelo}")
    public ResponseEntity<ModeloResponse> updateModelo(@PathVariable(required = true) Long id,
                                                       @PathVariable(required = true) Long idModelo,
                                                       @Valid @RequestBody ModeloRequest modeloRequest) {

        modeloRequest.setIdMarca(id);
        Modelo modeloActualizado = modeloService.updateModelo(modeloRequest, idModelo);

        return new ResponseEntity<>(modeloMapper.toDtoResponse(modeloActualizado),HttpStatus.OK);
    }

    @DeleteMapping("/{id}/modelos/{idModelo}")
    public ResponseEntity<Void> deleteModelo(@PathVariable(required = true) Long id,
                                             @PathVariable(required = true) Long idModelo) {

        modeloService.deleteModelo(idModelo);
        return ResponseEntity.noContent().build();
    }
}
