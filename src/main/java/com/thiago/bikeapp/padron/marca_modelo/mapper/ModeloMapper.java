package com.thiago.bikeapp.padron.marca_modelo.mapper;

import com.thiago.bikeapp.padron.marca_modelo.domain.Modelo;
import com.thiago.bikeapp.padron.marca_modelo.dto.ModeloRequest;
import com.thiago.bikeapp.padron.marca_modelo.dto.ModeloResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ModeloMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "vecesUsado", ignore = true)
    @Mapping(target = "marca", ignore = true)
    @Mapping(target = "tipo", source = "tipo")
    Modelo toEntity(ModeloRequest modeloRequest);



    @Mapping(target = "id", ignore = true)
    @Mapping(target = "vecesUsado", ignore = true)
    @Mapping(target = "marca", ignore = true)
    @Mapping(target = "tipo", source = "tipo")
    List<Modelo> toEntityList(List<ModeloRequest> modeloRequests);

    @Mapping(target = "nombreCompleto",
        expression = "java(modelo.getMarca().getNombreMarca() + \" \" + modelo.getNombreModelo())")
    @Mapping(target = "nombreMarca", source = "marca.nombreMarca")
    ModeloResponse toDtoResponse(Modelo modelo);




    @Mapping(target = "nombreCompleto",
            expression = "java(modelos.getMarca().getNombreMarca() + \" \" + modelos.getNombreModelo())")
    @Mapping(target = "nombreMarca", source = "marca.nombreMarca")
    List<ModeloResponse> toDtoResponseList(List<Modelo> modelos);


    @Mapping(target = "marca", ignore = true)
    @Mapping(target = "vecesUsado", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "tipo", source = "tipo")
    void updateModeloFromDtoRequest(ModeloRequest modeloRequest, @MappingTarget Modelo modelo);

}
