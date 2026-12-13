package com.thiago.bikeapp.padron.marca_modelo.service;

import com.thiago.bikeapp.padron.marca_modelo.domain.Marca;
import com.thiago.bikeapp.padron.marca_modelo.dto.MarcaRequest;

import java.util.List;

public interface IMarcaService {

    List<Marca> getAllMarcas(String nombreMarca);
    Marca findMarcaById(Long id);
    Marca saveMarca(MarcaRequest marcaRequest);
    Marca updateMarca(MarcaRequest marcaRequest, Long id);
    void deleteMarca(Long id);

}
