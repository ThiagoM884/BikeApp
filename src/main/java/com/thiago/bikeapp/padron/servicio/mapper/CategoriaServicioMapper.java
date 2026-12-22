package com.thiago.bikeapp.padron.servicio.mapper;

import com.thiago.bikeapp.padron.servicio.domain.CategoriaServicio;
import com.thiago.bikeapp.padron.servicio.dto.CategoriaServicioDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoriaServicioMapper {

    @Mapping(target = "id", ignore = true)
    CategoriaServicio toEntity(CategoriaServicioDto categoriaServicioRequest);


    CategoriaServicioDto toDtoResponse(CategoriaServicio categoriaServicio);

    List<CategoriaServicioDto> toDtoResponseList(List<CategoriaServicio> categoriaServicioList);

    @Mapping(target = "id", ignore = true)
    void updateCategoriaServicioFromDto(CategoriaServicioDto categoriaRequest, @MappingTarget CategoriaServicio categoriaServicio);
}
