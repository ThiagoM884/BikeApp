package com.thiago.bikeapp.padron.servicio.service;

import com.thiago.bikeapp.padron.servicio.domain.CategoriaServicio;
import com.thiago.bikeapp.padron.servicio.dto.CategoriaServicioDto;
import com.thiago.bikeapp.padron.servicio.mapper.CategoriaServicioMapper;
import com.thiago.bikeapp.padron.servicio.repository.CategoriaServicioRepository;
import com.thiago.bikeapp.shared.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServicioServiceImpl implements ICategoriaServicioService {


    private final CategoriaServicioRepository categoriaServicioRepository;
    private final CategoriaServicioMapper categoriaServicioMapper;

    public CategoriaServicioServiceImpl(CategoriaServicioRepository categoriaServicioRepository, CategoriaServicioMapper categoriaServicioMapper) {
        this.categoriaServicioRepository = categoriaServicioRepository;
        this.categoriaServicioMapper = categoriaServicioMapper;
    }

    @Override
    public List<CategoriaServicio> getAllCategorias(String nombre) {

        if(nombre != null && !nombre.trim().isEmpty()) {
            return categoriaServicioRepository.findByNombreContainsIgnoreCase(nombre);
        }

        return categoriaServicioRepository.findAll();
    }

    @Override
    public CategoriaServicio findById(Long idCategoria) {
        return categoriaServicioRepository.findById(idCategoria).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró la categoria servicio con id: " + idCategoria)
        );
    }

    @Override
    public CategoriaServicio saveCategoriaServicio(CategoriaServicioDto categoriaRequest) {
        CategoriaServicio aGuardar = categoriaServicioMapper.toEntity(categoriaRequest);

        return categoriaServicioRepository.save(aGuardar);
    }

    @Override
    public CategoriaServicio updateCategoriaServicio(Long idCategoria, CategoriaServicioDto categoriaRequest) {
        CategoriaServicio aActualizar = this.findById(idCategoria);

        categoriaServicioMapper.updateCategoriaServicioFromDto(categoriaRequest, aActualizar);

        return categoriaServicioRepository.save(aActualizar);
    }

    @Override
    public void deleteCategoriaServicio(Long idCategoria) {
        CategoriaServicio categoriaServicio = this.findById(idCategoria);
        categoriaServicioRepository.delete(categoriaServicio);
    }
}
