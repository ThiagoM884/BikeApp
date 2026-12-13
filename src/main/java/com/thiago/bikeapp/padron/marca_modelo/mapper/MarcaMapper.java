package com.thiago.bikeapp.padron.marca_modelo.mapper;

import com.thiago.bikeapp.padron.marca_modelo.domain.Marca;
import com.thiago.bikeapp.padron.marca_modelo.dto.MarcaRequest;
import com.thiago.bikeapp.padron.marca_modelo.dto.MarcaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MarcaMapper {

    MarcaResponse toDto(Marca marca);
    List<MarcaResponse> toDtoList(List<Marca> marcas);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "vecesUsado", ignore = true)
    @Mapping(target = "modelos", ignore = true)
    Marca toEntity(MarcaRequest marcaRequest);



    @Mapping(target = "id", ignore = true)
    @Mapping(target = "vecesUsado", ignore = true)
    @Mapping(target = "modelos", ignore = true)
    List<Marca> toEntityList(List<MarcaRequest> marcaRequests);


    @Mapping(target="id", ignore = true)
    @Mapping(target = "vecesUsado", ignore = true)
    @Mapping(target = "modelos", ignore = true)
    void updateMarcaFromDto(MarcaRequest marcaRequest, @MappingTarget Marca marca);
}
