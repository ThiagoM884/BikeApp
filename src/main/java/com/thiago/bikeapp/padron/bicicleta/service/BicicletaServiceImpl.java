package com.thiago.bikeapp.padron.bicicleta.service;

import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import com.thiago.bikeapp.padron.bicicleta.dto.BicicletaRequest;
import com.thiago.bikeapp.padron.bicicleta.mapper.BicicletaMapper;
import com.thiago.bikeapp.padron.bicicleta.repository.BicicletaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BicicletaServiceImpl implements IBicicletaService{

    private final BicicletaRepository bicicletaRepository;
    private final BicicletaMapper bicicletaMapper;

    public BicicletaServiceImpl(BicicletaRepository bicicletaRepository, BicicletaMapper bicicletaMapper) {
        this.bicicletaRepository = bicicletaRepository;
        this.bicicletaMapper = bicicletaMapper;
    }

    @Override
    public List<Bicicleta> getAllBicicletas() {
        return List.of();
    }

    @Override
    public List<Bicicleta> buscarPorId(Long idBicicleta) {
        return List.of();
    }

    @Override
    public Bicicleta saveBicicleta(Long idCliente, BicicletaRequest bicicletaRequest) {
        return null;
    }

    @Override
    public Bicicleta updateBicicleta(Long idCliente, Long idBicicleta, BicicletaRequest bicicletaRequest) {
        return null;
    }

    @Override
    public void deleteBicicleta(Long idBicicleta) {

    }
}
