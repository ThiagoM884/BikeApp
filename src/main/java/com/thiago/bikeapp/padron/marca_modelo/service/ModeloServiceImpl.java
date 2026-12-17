package com.thiago.bikeapp.padron.marca_modelo.service;

import com.thiago.bikeapp.padron.marca_modelo.domain.Marca;
import com.thiago.bikeapp.padron.marca_modelo.domain.Modelo;
import com.thiago.bikeapp.padron.marca_modelo.dto.ModeloRequest;
import com.thiago.bikeapp.padron.marca_modelo.mapper.ModeloMapper;
import com.thiago.bikeapp.padron.marca_modelo.repository.MarcaRepository;
import com.thiago.bikeapp.padron.marca_modelo.repository.ModeloRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ModeloServiceImpl implements IModeloService{
    private final ModeloRepository modeloRepository;
    private final ModeloMapper modeloMapper;
    private final MarcaRepository marcaRepository;


    public ModeloServiceImpl(ModeloRepository modeloRepository, ModeloMapper modeloMapper, MarcaRepository marcaRepository) {
        this.modeloRepository = modeloRepository;
        this.modeloMapper = modeloMapper;
        this.marcaRepository = marcaRepository;
    }

    @Override
    public Modelo saveModelo(ModeloRequest modeloRequest) {
        Marca marcaBuscada = marcaRepository.findById(modeloRequest.getIdMarca()).orElseThrow(
                () -> new IllegalArgumentException("No existe la marca con id: " + modeloRequest.getIdMarca())
        );

        Modelo aGuardar = modeloMapper.toEntity(modeloRequest);
        aGuardar.setMarca(marcaBuscada);

        return modeloRepository.save(aGuardar);
    }

    @Override
    public List<Modelo> saveAllModelos(List<ModeloRequest> modelosRequests) {

        List<Modelo> modelos = new ArrayList<>();

        for(ModeloRequest modeloRequest : modelosRequests) {
            Marca marcaBuscada = marcaRepository.findById(modeloRequest.getIdMarca()).orElseThrow(
                    () -> new IllegalArgumentException("No existe la marca con id: " + modeloRequest.getIdMarca())
            );
            Modelo aGuardar = modeloMapper.toEntity(modeloRequest);
            aGuardar.setMarca(marcaBuscada);

            modelos.add(aGuardar);
        }

        return modeloRepository.saveAll(modelos);
    }

    @Override
    public List<Modelo> busquedaGeneral(String query) {

        if(query.trim().length() < 2) {
            return null;
        }

        return modeloRepository.search(query.trim());
    }

    @Override
    public Modelo updateModelo(ModeloRequest modeloRequest, Long idModelo) {
        Modelo modeloBuscado = this.buscarPorIdModelo(idModelo);
        Marca marcaBuscada = this.marcaRepository.findById(modeloRequest.getIdMarca()).orElseThrow(
                () -> new IllegalArgumentException("No existe la marca con id: " + modeloRequest.getIdMarca())
        );

        modeloMapper.updateModeloFromDtoRequest(modeloRequest, modeloBuscado);
        modeloBuscado.setMarca(marcaBuscada);


        return modeloRepository.save(modeloBuscado);

    }

    @Override
    public void deleteModelo(Long idModelo) {

        Modelo aBorrar = this.buscarPorIdModelo(idModelo);
        modeloRepository.delete(aBorrar);
    }

    @Override
    public Modelo buscarPorIdModelo(Long id) {
        return modeloRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("No se encontro el modelo con id: " + id) );
    }

    @Override
    public List<Modelo> obtenerModelosByMarca(Long marcaId) {
        return  modeloRepository.findAllByMarca_Id(marcaId);
    }
}
