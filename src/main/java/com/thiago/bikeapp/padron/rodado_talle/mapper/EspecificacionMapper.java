package com.thiago.bikeapp.padron.rodado_talle.mapper;

import com.thiago.bikeapp.padron.rodado_talle.domain.Rodado;
import com.thiago.bikeapp.padron.rodado_talle.domain.Talle;
import com.thiago.bikeapp.padron.rodado_talle.dto.RodadoDto;
import com.thiago.bikeapp.padron.rodado_talle.dto.TalleDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EspecificacionMapper {

    @Mapping(target = "id", ignore = true)
    Talle toEntityTalle(TalleDto talleRequest);

    TalleDto toDtoTalle(Talle talle);

    List<TalleDto> toDtoTalleList(List<Talle> talleList);

    @Mapping(target = "id", ignore = true)
    void updateFromTalleDto(TalleDto talleRequest, @MappingTarget Talle talle);


    @Mapping(target = "id", ignore = true)
    Rodado toEntityRodado(RodadoDto rodadoRequest);

    RodadoDto toDtoRodado(Rodado rodado);

    List<RodadoDto> toDtoRodadoList(List<Rodado> rodadoList);

    @Mapping(target = "id", ignore = true)
    void updateFromDtoRodado(RodadoDto rodadoRequest, @MappingTarget Rodado rodado);
}
