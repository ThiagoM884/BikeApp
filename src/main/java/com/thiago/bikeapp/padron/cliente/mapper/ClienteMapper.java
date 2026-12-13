package com.thiago.bikeapp.padron.cliente.mapper;

import com.thiago.bikeapp.padron.cliente.domain.Cliente;
import com.thiago.bikeapp.padron.cliente.dto.ClienteRequest;
import com.thiago.bikeapp.padron.cliente.dto.ClienteResponse;
import jakarta.persistence.ManyToOne;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    /* Pasar de ClienteRequest a Cliente (ignoramos id) */
    @Mapping(target = "id", ignore = true)
    Cliente toEntity(ClienteRequest clienteRequest);

    /* Pasar de Cliente a ClienteResponse */
    ClienteResponse toDto(Cliente cliente);

    /* Pasar de Lista de Clientes a Lista de ClientesResponse */
    List<ClienteResponse> toDtoList(List<Cliente> clienteList);

    /* Actualizar Cliente desde ClienteRequest (ignorando id) */
    @Mapping(target = "id", ignore = true)
    void updateClienteDesdeDto(ClienteRequest clienteRequest, @MappingTarget Cliente cliente);


}
