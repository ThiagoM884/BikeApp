package com.thiago.bikeapp.taller.presupuesto.mapper;

import com.thiago.bikeapp.taller.presupuesto.domain.DetallePresupuesto;
import com.thiago.bikeapp.taller.presupuesto.dto.DetallePresupuestoRequest;
import com.thiago.bikeapp.taller.presupuesto.dto.DetallePresupuestoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DetallePresupuestoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "servicio", ignore = true)
    @Mapping(target = "presupuesto", ignore = true)
    @Mapping(target = "descripcion", ignore = true)
    @Mapping(target = "precioUnitario", ignore = true)
    @Mapping(target = "alicuotaIva", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "importeIva", ignore = true)
    @Mapping(target = "total", ignore = true)
    DetallePresupuesto toEntity(DetallePresupuestoRequest request);



    @Mapping(target = "descripcion", source = "servicio.nombre")
    DetallePresupuestoResponse toDtoResponse(DetallePresupuesto detalle);



    @Mapping(target = "id", ignore = true)
    @Mapping(target = "servicio", ignore = true)
    @Mapping(target = "presupuesto", ignore = true)
    @Mapping(target = "descripcion", ignore = true)
    @Mapping(target = "precioUnitario", ignore = true)
    @Mapping(target = "alicuotaIva", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "importeIva", ignore = true)
    @Mapping(target = "total", ignore = true)
    void updateFromDto(DetallePresupuestoRequest request, @MappingTarget DetallePresupuesto detalle);
}
