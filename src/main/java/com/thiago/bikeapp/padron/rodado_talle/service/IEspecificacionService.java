package com.thiago.bikeapp.padron.rodado_talle.service;


import com.thiago.bikeapp.padron.rodado_talle.domain.Rodado;
import com.thiago.bikeapp.padron.rodado_talle.domain.Talle;
import com.thiago.bikeapp.padron.rodado_talle.dto.RodadoDto;
import com.thiago.bikeapp.padron.rodado_talle.dto.TalleDto;

import java.util.List;

public interface IEspecificacionService {

    List<Talle> getAllTalles();
    Talle findByIdTalle(Integer idTalle);
    Talle saveTalle(TalleDto talleRequest);
    Talle updateTalle(Integer idTalle, TalleDto talleRequest);
    void deleteTalle(Integer idTalle);


    List<Rodado> getAllRodados();
    Rodado findByIdRodado(Integer idRodado);
    Rodado saveRodado(RodadoDto rodadoRequest);
    Rodado updateRodado(Integer idRodado, RodadoDto rodadoRequest);
    void deleteRodado(Integer idRodado);
}
