package com.thiago.bikeapp.padron.cliente.service;

import com.thiago.bikeapp.padron.cliente.domain.Cliente;
import com.thiago.bikeapp.padron.cliente.dto.ClienteRequest;
import com.thiago.bikeapp.padron.cliente.dto.ClienteResponse;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;


public interface IClienteService {

    Page<ClienteResponse> getAllClientes(String q, Pageable page, Boolean estado);
    Cliente getClienteById(Long id);
    Cliente saveCliente(ClienteRequest clienteRequest);
    Cliente updateCliente(ClienteRequest clienteRequest, Long id);
    void deleteCliente(Long id);
    Cliente activarCliente(Long id);
}
