package com.thiago.bikeapp.padron.alicuota.service;

import com.thiago.bikeapp.padron.alicuota.domain.Alicuota;
import com.thiago.bikeapp.padron.alicuota.dto.AlicuotaDto;
import com.thiago.bikeapp.padron.alicuota.repository.AlicuotaRepository;
import com.thiago.bikeapp.shared.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlicuotaServiceImpl implements IAlicuotaService{

    private final AlicuotaRepository alicuotaRepository;

    public AlicuotaServiceImpl(AlicuotaRepository alicuotaRepository) {
        this.alicuotaRepository = alicuotaRepository;
    }

    @Override
    public List<Alicuota> getAll() {
        return alicuotaRepository.findAll();
    }

    @Override
    public Alicuota findById(Long id) {
        return alicuotaRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró la alicuota con id: " + id)
        );
    }

    @Override
    public Alicuota saveAlicuota(AlicuotaDto alicuotaRequest) {

        Alicuota alicuota = new Alicuota(
                null,
                alicuotaRequest.getNombre(),
                alicuotaRequest.getPorcentaje(),
                alicuotaRequest.getActivo()
        );

        return alicuotaRepository.save(alicuota);
    }

    @Override
    public Alicuota updateAlicuota(Long id, AlicuotaDto alicuotaRequest) {
        Alicuota alicuota = this.findById(id);

        alicuota.setNombre(alicuotaRequest.getNombre());
        alicuota.setPorcentaje(alicuotaRequest.getPorcentaje());
        alicuota.setActivo(alicuotaRequest.getActivo());

        return alicuotaRepository.save(alicuota);
    }

    @Override
    public void deleteAlicuota(Long id) {
        Alicuota alicuota = this.findById(id);
        alicuota.setActivo(false);

        alicuotaRepository.save(alicuota);
    }

    @Override
    public Alicuota activarAlicuota(Long id) {
        Alicuota alicuota = this.findById(id);
        alicuota.setActivo(true);

        return alicuotaRepository.save(alicuota);
    }
}
