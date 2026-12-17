package com.thiago.bikeapp.padron.marca_modelo.service;

import com.thiago.bikeapp.padron.marca_modelo.domain.Modelo;
import com.thiago.bikeapp.padron.marca_modelo.dto.ModeloRequest;

import java.util.List;

public interface IModeloService {

    Modelo saveModelo(ModeloRequest modeloRequest);
    Modelo updateModelo(ModeloRequest modeloRequest, Long idModelo);
    void deleteModelo(Long idModelo);

    Modelo buscarPorIdModelo(Long id);
    List<Modelo> busquedaGeneral(String query);
    List<Modelo> obtenerModelosByMarca(Long marcaId);


    List<Modelo> saveAllModelos(List<ModeloRequest> modelosRequests);
}
