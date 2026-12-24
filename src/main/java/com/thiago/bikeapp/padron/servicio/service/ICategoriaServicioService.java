package com.thiago.bikeapp.padron.servicio.service;


import com.thiago.bikeapp.padron.servicio.domain.CategoriaServicio;
import com.thiago.bikeapp.padron.servicio.dto.CategoriaServicioDto;

import java.util.List;

public interface ICategoriaServicioService {

    List<CategoriaServicio> getAllCategorias(String nombre);
    CategoriaServicio findById(Long idCategoria);
    CategoriaServicio saveCategoriaServicio(CategoriaServicioDto categoriaRequest);
    CategoriaServicio updateCategoriaServicio(Long idCategoria, CategoriaServicioDto categoriaRequest);
    void deleteCategoriaServicio(Long idCategoria);
}
