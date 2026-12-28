package com.thiago.bikeapp.padron.servicio.mapper;

import com.thiago.bikeapp.padron.servicio.domain.Servicio;
import com.thiago.bikeapp.padron.servicio.dto.ServicioRequest;
import com.thiago.bikeapp.padron.servicio.dto.ServicioResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ServicioMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categoriaServicio", ignore = true)
    @Mapping(target = "alicuota", ignore = true)
    Servicio toEntity(ServicioRequest servicioRequest);


    @Mapping(target = "categoria", source = "categoriaServicio.nombre")
    @Mapping(target = "iva", source = "alicuota.porcentaje")
    ServicioResponse toDtoResponse(Servicio servicio);


    @Mapping(target = "categoria", source = "categoriaServicio.nombre")
    @Mapping(target = "iva", source = "alicuota.porcentaje")
    List<ServicioResponse> toDtoResponseList(List<Servicio> servicios);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categoriaServicio", ignore = true)
    @Mapping(target = "alicuota", ignore = true)
    void updateFromDtoServicio(ServicioRequest servicioRequest, @MappingTarget Servicio servicio);

}
