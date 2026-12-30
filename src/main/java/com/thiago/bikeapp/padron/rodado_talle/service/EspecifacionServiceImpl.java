package com.thiago.bikeapp.padron.rodado_talle.service;

import com.thiago.bikeapp.padron.rodado_talle.domain.Rodado;
import com.thiago.bikeapp.padron.rodado_talle.domain.Talle;
import com.thiago.bikeapp.padron.rodado_talle.dto.RodadoDto;
import com.thiago.bikeapp.padron.rodado_talle.dto.TalleDto;
import com.thiago.bikeapp.padron.rodado_talle.repository.RodadoRepository;
import com.thiago.bikeapp.padron.rodado_talle.repository.TalleRepository;
import com.thiago.bikeapp.shared.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EspecifacionServiceImpl implements IEspecificacionService{

    private final RodadoRepository rodadoRepository;
    private final TalleRepository talleRepository;

    public EspecifacionServiceImpl(RodadoRepository rodadoRepository, TalleRepository talleRepository) {
        this.rodadoRepository = rodadoRepository;
        this.talleRepository = talleRepository;
    }

    @Override
    public List<Talle> getAllTalles() {
        return talleRepository.findAll();
    }

    @Override
    public Talle findByIdTalle(Integer idTalle) {
        return talleRepository.findById(idTalle).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró el talle con id: " + idTalle)
        );
    }

    @Override
    public Talle saveTalle(TalleDto talleRequest) {
        Talle talle = new Talle();
        talle.setDescripcion(talleRequest.getDescripcion());
        return talleRepository.save(talle);
    }

    @Override
    public Talle updateTalle(Integer idTalle, TalleDto talleRequest) {
        Talle talleActualizar = this.findByIdTalle(idTalle);
        talleActualizar.setDescripcion(talleRequest.getDescripcion());

        return talleRepository.save(talleActualizar);
    }

    @Override
    public void deleteTalle(Integer idTalle) {
        Talle talleEliminar = this.findByIdTalle(idTalle);
        talleRepository.delete(talleEliminar);
    }

    @Override
    public List<Rodado> getAllRodados() {
        return rodadoRepository.findAll();
    }

    @Override
    public Rodado findByIdRodado(Integer idRodado) {
        return rodadoRepository.findById(idRodado).orElseThrow(
                () -> new ResourceNotFoundException("No se encontro el rodado con id: " + idRodado)
        );
    }

    @Override
    public Rodado saveRodado(RodadoDto rodadoRequest) {
        Rodado rodado = new Rodado(null, rodadoRequest.getDescripcion());

        return rodadoRepository.save(rodado);
    }

    @Override
    public Rodado updateRodado(Integer idRodado, RodadoDto rodadoRequest) {
        Rodado rodadoActualizar = this.findByIdRodado(idRodado);
        rodadoActualizar.setDescripcion(rodadoRequest.getDescripcion());

        return rodadoRepository.save(rodadoActualizar);
    }

    @Override
    public void deleteRodado(Integer idRodado) {
        Rodado rodadoEliminar = this.findByIdRodado(idRodado);
        rodadoRepository.delete(rodadoEliminar);
    }
}
