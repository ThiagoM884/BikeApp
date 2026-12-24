package com.thiago.bikeapp.padron.cliente.controller;


import com.thiago.bikeapp.padron.bicicleta.domain.Bicicleta;
import com.thiago.bikeapp.padron.bicicleta.dto.BicicletaRequest;
import com.thiago.bikeapp.padron.bicicleta.dto.BicicletaResponse;
import com.thiago.bikeapp.padron.bicicleta.mapper.BicicletaMapper;
import com.thiago.bikeapp.padron.bicicleta.service.IBicicletaService;
import com.thiago.bikeapp.padron.cliente.domain.Cliente;
import com.thiago.bikeapp.padron.cliente.dto.ClienteRequest;
import com.thiago.bikeapp.padron.cliente.dto.ClienteResponse;
import com.thiago.bikeapp.padron.cliente.mapper.ClienteMapper;
import com.thiago.bikeapp.padron.cliente.service.IClienteService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    private final IClienteService clienteService;
    private final ClienteMapper clienteMapper;
    private final IBicicletaService bicicletaService;
    private final BicicletaMapper bicicletaMapper;

    public ClienteController(IClienteService clienteService, ClienteMapper clienteMapper, IBicicletaService bicicletaService, BicicletaMapper bicicletaMapper) {
        this.clienteService = clienteService;
        this.clienteMapper = clienteMapper;
        this.bicicletaService = bicicletaService;
        this.bicicletaMapper = bicicletaMapper;
    }

    @GetMapping
    public ResponseEntity<Page<ClienteResponse>> getAllClientes(@PageableDefault(page = 0, size = 10, sort = "nombre") Pageable page,
                                                                @RequestParam(name = "q", required = false) String q,
                                                                @RequestParam(name="activo", required = false, defaultValue = "true") Boolean activo){

        /* q refiere al filtro de búsqueda general */
        Page<ClienteResponse> pageClientes = this.clienteService.getAllClientes(q,page, activo);
        return new ResponseEntity<>(pageClientes, HttpStatus.OK);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> getClientePorId(@PathVariable Long id) {
        Cliente cliente = this.clienteService.getClienteById(id);
        return new ResponseEntity<>(this.clienteMapper.toDto(cliente), HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<ClienteResponse> saveCliente(@Valid @RequestBody ClienteRequest clienteRequest) {
        Cliente clienteGuardado = this.clienteService.saveCliente(clienteRequest);
        return new ResponseEntity<>(this.clienteMapper.toDto(clienteGuardado), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponse> updateCliente(@PathVariable Long id,
                                                         @Valid @RequestBody ClienteRequest clienteRequest) {
        Cliente clienteActualizado = this.clienteService.updateCliente(clienteRequest, id);

        return new ResponseEntity<>(this.clienteMapper.toDto(clienteActualizado), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(@PathVariable Long id) {
        this.clienteService.deleteCliente(id);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/activar")
    public ResponseEntity<ClienteResponse> activarCliente(@PathVariable Long id) {
        Cliente clienteActivado = clienteService.activarCliente(id);

        return new ResponseEntity<>(
                clienteMapper.toDto(clienteActivado),
                HttpStatus.OK
        );
    }


    @GetMapping("/{idCliente}/bicicletas")
    public ResponseEntity<List<BicicletaResponse>> getAllBicicletasByCliente(@PathVariable Long idCliente) {
        List<Bicicleta> bicicletas = bicicletaService.getAllBicicletasByCliente(idCliente);

        return new ResponseEntity<>(
                bicicletaMapper.toDtoBicicletaList(bicicletas),
                HttpStatus.OK
        );
    }

    @PostMapping("/{idCliente}/bicicletas")
    public ResponseEntity<BicicletaResponse> saveBicicleta(@PathVariable Long idCliente,
                                                                    @Valid @RequestBody BicicletaRequest bicicletaRequest){

        Bicicleta bicicletaGuardada = bicicletaService.saveBicicleta(idCliente, bicicletaRequest);

        return new ResponseEntity<>(
                bicicletaMapper.toDtoResponse(bicicletaGuardada),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{idCliente}/bicicletas/{idBicicleta}")
    public ResponseEntity<BicicletaResponse> updateBicicleta(@PathVariable Long idCliente,
                                                             @PathVariable Long idBicicleta,
                                                             @Valid @RequestBody BicicletaRequest bicicletaRequest){
        Bicicleta bicicletaActualizada = bicicletaService.updateBicicleta(idCliente, idBicicleta, bicicletaRequest);

        return new ResponseEntity<>(
                bicicletaMapper.toDtoResponse(bicicletaActualizada),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{idCliente}/bicicletas/{idBicicleta}")
    public ResponseEntity<Void> deleteBicicleta(@PathVariable Long idCliente,
                                                @PathVariable Long idBicicleta){
        bicicletaService.deleteBicicleta(idCliente, idBicicleta);

        return ResponseEntity
                .noContent()
                .build();
    }

}
