package com.thiago.bikeapp.taller.presupuesto.mapper;

import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import com.thiago.bikeapp.padron.bicicleta.mapper.BicicletaMapper;
import com.thiago.bikeapp.padron.cliente.mapper.ClienteMapper;
import com.thiago.bikeapp.taller.presupuesto.domain.DetallePresupuesto;
import com.thiago.bikeapp.taller.presupuesto.domain.Presupuesto;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoRequest;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ClienteMapper.class, BicicletaMapper.class, DetallePresupuestoMapper.class})
public interface PresupuestoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "bicicleta", ignore = true)
    @Mapping(target = "detalles", ignore = true)
    @Mapping(target = "fechaEmision", ignore = true)
    @Mapping(target = "numero", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "totalIva", ignore = true)
    @Mapping(target = "total", ignore = true)
    Presupuesto toEntity(PresupuestoRequest presupuestoRequest);


    PresupuestoResponse toDto(Presupuesto presupuesto);

    List<PresupuestoResponse> toDtoList(List<Presupuesto> presupuestos);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "bicicleta", ignore = true)
    @Mapping(target = "detalles", ignore = true)
    @Mapping(target = "fechaEmision", ignore = true)
    @Mapping(target = "numero", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "totalIva", ignore = true)
    @Mapping(target = "total", ignore = true)
    void updateFromDto(PresupuestoRequest request, @MappingTarget Presupuesto presupuesto);
}
