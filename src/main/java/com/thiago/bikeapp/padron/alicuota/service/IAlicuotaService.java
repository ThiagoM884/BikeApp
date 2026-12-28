package com.thiago.bikeapp.padron.alicuota.service;

import com.thiago.bikeapp.padron.alicuota.domain.Alicuota;
import com.thiago.bikeapp.padron.alicuota.dto.AlicuotaDto;

import java.util.List;

public interface IAlicuotaService {

    List<Alicuota> getAll();
    Alicuota findById(Long id);
    Alicuota saveAlicuota(AlicuotaDto alicuotaRequest);
    Alicuota updateAlicuota(Long id, AlicuotaDto alicuotaRequest);
    void deleteAlicuota(Long id);
    Alicuota activarAlicuota(Long id);
}
