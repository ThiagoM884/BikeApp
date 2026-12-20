package com.thiago.bikeapp.padron.bicicleta.service;

import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import com.thiago.bikeapp.padron.bicicleta.dto.BicicletaRequest;

import java.util.List;

public interface IBicicletaService {

    List<Bicicleta> getAllBicicletas();
    List<Bicicleta> buscarPorId(Long idBicicleta);


    Bicicleta saveBicicleta(Long idCliente, BicicletaRequest bicicletaRequest);
    Bicicleta updateBicicleta(Long idCliente, Long idBicicleta, BicicletaRequest bicicletaRequest);

    void deleteBicicleta(Long idBicicleta);

}
