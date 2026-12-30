package com.thiago.bikeapp.padron.marca_modelo.service;

import com.thiago.bikeapp.padron.marca_modelo.domain.Marca;
import com.thiago.bikeapp.padron.marca_modelo.dto.MarcaRequest;
import com.thiago.bikeapp.padron.marca_modelo.mapper.MarcaMapper;
import com.thiago.bikeapp.padron.marca_modelo.repository.MarcaRepository;
import com.thiago.bikeapp.shared.exception.ResourceNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarcaServiceImpl implements IMarcaService{

    private final MarcaRepository marcaRepository;
    private final MarcaMapper marcaMapper;

    public MarcaServiceImpl(MarcaRepository marcaRepository, MarcaMapper marcaMapper) {
        this.marcaRepository = marcaRepository;
        this.marcaMapper = marcaMapper;
    }

    @Override
    public List<Marca> getAllMarcas(String nombreMarca)
    {
        if(nombreMarca != null && nombreMarca.trim().isEmpty()) {
            return this.marcaRepository.findByNombreMarcaContainsIgnoreCase(nombreMarca.trim());
        }

        return this.marcaRepository.findAll();
    }

    @Override
    public Marca saveMarca(MarcaRequest marcaRequest) {
        Marca aGuardar = this.marcaRepository.findByNombreMarcaIgnoreCase(marcaRequest.getNombreMarca());
        if(aGuardar != null) {
            throw new DataIntegrityViolationException("La marca ya existe");
        } else {
            aGuardar = this.marcaMapper.toEntity(marcaRequest);
        }

        return this.marcaRepository.save(aGuardar);
    }


    @Override
    public Marca findMarcaById(Long id) {
        return this.marcaRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("No se encontro la marca con id: " + id)
        );
    }

    @Override
    public Marca updateMarca(MarcaRequest marcaRequest, Long id) {
        Marca actualizar = this.findMarcaById(id);

        this.marcaMapper.updateMarcaFromDto(marcaRequest, actualizar);

        return  this.marcaRepository.save(actualizar);
    }

    @Override
    public void deleteMarca(Long id) {
        Marca aBorrar = this.findMarcaById(id);
        this.marcaRepository.delete(aBorrar);
    }

}
