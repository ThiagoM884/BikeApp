package com.thiago.bikeapp.padron.cliente.service;

import com.thiago.bikeapp.padron.cliente.domain.Cliente;
import com.thiago.bikeapp.padron.cliente.dto.ClienteRequest;
import com.thiago.bikeapp.padron.cliente.dto.ClienteResponse;
import com.thiago.bikeapp.padron.cliente.mapper.ClienteMapper;
import com.thiago.bikeapp.padron.cliente.repository.ClienteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class ClienteServiceImpl implements IClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteServiceImpl(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    @Override
    public Page<ClienteResponse> getAllClientes(String q, Pageable page) {

        /* Utilizamos page para poder hacer paginaciones con filtros de búsqueda "q" */
        Page<Cliente> clientesPage;

        if (q != null && !q.trim().isEmpty()) {

            clientesPage = clienteRepository.getAll(q,page);
        } else {
            clientesPage = clienteRepository.findAll(page);
        }

        List<ClienteResponse> clientesResponse = clientesPage.get().map(clienteMapper::toDto).toList();


        return new PageImpl<>(clientesResponse, page, clientesPage.getTotalElements());
    }


    @Override
    public Cliente getClienteById(Long id) {
        return this.clienteRepository.findById(id).orElseThrow(
                () -> new RuntimeException("No fue encontrado el cliente con id: " + id)
        );
    }

    @Override
    public Cliente saveCliente(ClienteRequest clienteRequest) {
        /* Mapeamos clienteRequest a cliente y luego guardamos */
        Cliente cliente = this.clienteMapper.toEntity(clienteRequest);
        Cliente clienteGuardado = clienteRepository.save(cliente);
        return clienteGuardado;
    }

    @Override
    public Cliente updateCliente(ClienteRequest clienteRequest, Long id) {
        /* Obtenemos el cliente con el id  y luego actualizamos a partir de el dto */
        Cliente aActualizar = this.getClienteById(id);


        this.clienteMapper.updateClienteDesdeDto(clienteRequest, aActualizar);

        Cliente clienteActualizado  = this.clienteRepository.save(aActualizar);
        return clienteActualizado;
    }

    @Override
    public void deleteCliente(Long id) {

        Cliente cliente = this.getClienteById(id);
        this.clienteRepository.delete(cliente);
    }
}
