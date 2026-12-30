package com.thiago.bikeapp.padron.bicicleta.service;

import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import com.thiago.bikeapp.padron.bicicleta.dto.BicicletaRequest;
import com.thiago.bikeapp.padron.bicicleta.mapper.BicicletaMapper;
import com.thiago.bikeapp.padron.bicicleta.repository.BicicletaRepository;
import com.thiago.bikeapp.padron.cliente.domain.Cliente;
import com.thiago.bikeapp.padron.cliente.service.IClienteService;
import com.thiago.bikeapp.padron.marca_modelo.domain.Modelo;
import com.thiago.bikeapp.padron.marca_modelo.service.IModeloService;
import com.thiago.bikeapp.padron.rodado_talle.domain.Rodado;
import com.thiago.bikeapp.padron.rodado_talle.domain.Talle;
import com.thiago.bikeapp.padron.rodado_talle.service.IEspecificacionService;
import com.thiago.bikeapp.shared.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BicicletaServiceImpl implements IBicicletaService{

    private final IClienteService clienteService;
    private final IModeloService modeloService;
    private final IEspecificacionService especificacionService;

    private final BicicletaRepository bicicletaRepository;
    private final BicicletaMapper bicicletaMapper;

    public BicicletaServiceImpl(IClienteService clienteService, IModeloService modeloService, IEspecificacionService especificacionService, BicicletaRepository bicicletaRepository, BicicletaMapper bicicletaMapper) {
        this.clienteService = clienteService;
        this.modeloService = modeloService;
        this.especificacionService = especificacionService;
        this.bicicletaRepository = bicicletaRepository;
        this.bicicletaMapper = bicicletaMapper;
    }

    @Override
    public List<Bicicleta> obtenerBicicletas(String numeroSerie) {

        if(numeroSerie != null && !numeroSerie.trim().isEmpty()) {
            return bicicletaRepository.findByNumeroSerieContainsIgnoreCase(numeroSerie);
        }

        return bicicletaRepository.findAll();
    }

    @Override
    public List<Bicicleta> getAllBicicletasByCliente(Long idCliente) {
        Cliente cliente = clienteService.getClienteById(idCliente);

        return bicicletaRepository.findByCliente_Id(idCliente);
    }

    @Override
    public Bicicleta buscarPorId(Long idCliente, Long idBicicleta) {
        return bicicletaRepository.findByCliente_IdAndId(idCliente, idBicicleta).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró la bicicleta correspondiente con id: "+ idBicicleta + " y cliente id: " + idCliente)
        );
    }

    @Override
    public Bicicleta saveBicicleta(Long idCliente, BicicletaRequest bicicletaRequest) {
        Cliente cliente = clienteService.getClienteById(idCliente);
        Rodado rodado = especificacionService.findByIdRodado(bicicletaRequest.getIdRodado());
        Talle talle = especificacionService.findByIdTalle(bicicletaRequest.getIdTalle());
        Modelo modelo = modeloService.buscarPorIdModelo(bicicletaRequest.getIdModelo());

        Bicicleta bicicleta = bicicletaMapper.toEntity(bicicletaRequest);
        bicicleta.setCliente(cliente);
        bicicleta.setRodado(rodado);
        bicicleta.setTalla(talle);
        bicicleta.setModelo(modelo);

        return bicicletaRepository.save(bicicleta);
    }

    @Override
    public Bicicleta updateBicicleta(Long idCliente, Long idBicicleta, BicicletaRequest bicicletaRequest) {
        Cliente cliente = clienteService.getClienteById(idCliente);
        Rodado rodado = especificacionService.findByIdRodado(bicicletaRequest.getIdRodado());
        Talle talle = especificacionService.findByIdTalle(bicicletaRequest.getIdTalle());
        Modelo modelo = modeloService.buscarPorIdModelo(bicicletaRequest.getIdModelo());
        Bicicleta aActualizar = this.buscarPorId(idCliente, idBicicleta);

        bicicletaMapper.updateBicicletaFromDto(bicicletaRequest, aActualizar);
        aActualizar.setCliente(cliente);
        aActualizar.setRodado(rodado);
        aActualizar.setTalla(talle);
        aActualizar.setModelo(modelo);

        return bicicletaRepository.save(aActualizar);
    }

    @Override
    public void deleteBicicleta(Long idCliente, Long idBicicleta) {
        Bicicleta aBorrar = this.buscarPorId( idCliente, idBicicleta);

        bicicletaRepository.delete(aBorrar);
    }
}
