package com.thiago.bikeapp.padron.servicio.controller;

import com.thiago.bikeapp.padron.servicio.domain.CategoriaServicio;
import com.thiago.bikeapp.padron.servicio.dto.CategoriaServicioDto;
import com.thiago.bikeapp.padron.servicio.mapper.CategoriaServicioMapper;
import com.thiago.bikeapp.padron.servicio.service.ICategoriaServicioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categorias-servicio")
public class CategoriaServicioController {

    private final ICategoriaServicioService categoriaServicioService;
    private final CategoriaServicioMapper categoriaServicioMapper;

    public CategoriaServicioController(ICategoriaServicioService categoriaServicioService, CategoriaServicioMapper categoriaServicioMapper) {
        this.categoriaServicioService = categoriaServicioService;
        this.categoriaServicioMapper = categoriaServicioMapper;
    }

    @GetMapping
    public ResponseEntity<List<CategoriaServicioDto>> getAllCategoriaServicio(@RequestParam(required = false, name = "nombre") String nombre) {
        List<CategoriaServicio> categoriaServicioList = categoriaServicioService.getAllCategorias(nombre);
        return new ResponseEntity<>(
                categoriaServicioMapper.toDtoResponseList(categoriaServicioList),
                HttpStatus.OK
        );
    }

    @GetMapping("/{idCatServicio}")
    public ResponseEntity<CategoriaServicioDto> getCategoriaServicio(@PathVariable Long idCatServicio) {
        CategoriaServicio categoriaBuscada = categoriaServicioService.findById(idCatServicio);

        return new ResponseEntity<>(
                categoriaServicioMapper.toDtoResponse(categoriaBuscada),
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<CategoriaServicioDto> saveCategoriaServicio(@Valid @RequestBody CategoriaServicioDto categoriaRequest) {
        CategoriaServicio categoriaGuardada = categoriaServicioService.saveCategoriaServicio(categoriaRequest);


        return new ResponseEntity<>(
            categoriaServicioMapper.toDtoResponse(categoriaGuardada),
            HttpStatus.CREATED
        );
    }

    @PutMapping("/{idCatServicio}")
    public ResponseEntity<CategoriaServicioDto> updateCategoriaServicio(@PathVariable Long idCatServicio,
                                                                        @Valid @RequestBody CategoriaServicioDto categoriaRequest) {
        CategoriaServicio categoriaActualizada = categoriaServicioService.updateCategoriaServicio(idCatServicio, categoriaRequest);

        return new ResponseEntity<>(
                categoriaServicioMapper.toDtoResponse(categoriaActualizada),
                HttpStatus.OK
        );
    }


    @DeleteMapping("/{idCatServicio}")
    public ResponseEntity<Void> deleteCategoriaServicio(@PathVariable Long idCatServicio) {

        categoriaServicioService.deleteCategoriaServicio(idCatServicio);
        return ResponseEntity.noContent().build();
    }


}
