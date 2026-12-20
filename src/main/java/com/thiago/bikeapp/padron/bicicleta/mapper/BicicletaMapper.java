package com.thiago.bikeapp.padron.bicicleta.mapper;

import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import com.thiago.bikeapp.padron.bicicleta.dto.BicicletaRequest;
import com.thiago.bikeapp.padron.bicicleta.dto.BicicletaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BicicletaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "modelo", ignore = true)
    @Mapping(target = "rodado", ignore = true)
    @Mapping(target = "talla", ignore = true)
    @Mapping(target = "materialCuadro", source = "materialCuadro")
    Bicicleta toEntity(BicicletaRequest bicicletaRequest);


    @Mapping(target = "nombreCliente", source = "cliente.nombre")
    @Mapping(target = "marca", source = "modelo.marca.nombreMarca")
    @Mapping(target = "modelo", source = "modelo.nombreModelo")
    @Mapping(target = "talle", source = "talla.descripcion")
    @Mapping(target = "rodado", source = "rodado.descripcion")
    BicicletaResponse toDtoResponse(Bicicleta bicicleta);


    @Mapping(target = "nombreCliente", source = "cliente.nombre")
    @Mapping(target = "marca", source = "modelo.marca.nombreMarca")
    @Mapping(target = "modelo", source = "modelo.nombreModelo")
    @Mapping(target = "talle", source = "talla.descripcion")
    @Mapping(target = "rodado", source = "rodado.descripcion")
    List<BicicletaResponse> toDtoBicicletaList(List<Bicicleta> bicicletas);



    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "modelo", ignore = true)
    @Mapping(target = "rodado", ignore = true)
    @Mapping(target = "talla", ignore = true)
    @Mapping(target = "materialCuadro", source = "materialCuadro")
    void updateBicicletaFromDto(BicicletaRequest bicicletaRequest, @MappingTarget Bicicleta bicicleta);
}
