package com.thiago.bikeapp.padron.servicio.controller;


import com.thiago.bikeapp.padron.servicio.domain.Servicio;
import com.thiago.bikeapp.padron.servicio.dto.ServicioRequest;
import com.thiago.bikeapp.padron.servicio.dto.ServicioResponse;
import com.thiago.bikeapp.padron.servicio.mapper.ServicioMapper;
import com.thiago.bikeapp.padron.servicio.service.IServicioService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/servicios")
public class ServiceController {

    private final IServicioService servicioService;
    private final ServicioMapper servicioMapper;

    public ServiceController(IServicioService servicioService, ServicioMapper servicioMapper) {
        this.servicioService = servicioService;
        this.servicioMapper = servicioMapper;
    }

    @GetMapping
    public ResponseEntity<Page<ServicioResponse>> getAllServicios(@RequestParam(required = false, name = "q") String q,
                                                                  @PageableDefault(size = 10, page = 0) Pageable page,
                                                                  @RequestParam(required = false, name = "activo", defaultValue = "true") Boolean activo) {

        Page<ServicioResponse> servicios = servicioService.getAllServicios(q, page, activo);

        return new ResponseEntity<>(
                servicios,
                HttpStatus.OK
        );
    }

    @PostMapping
    public ResponseEntity<ServicioResponse> saveServicio(@Valid @RequestBody ServicioRequest servicioRequest) {
        Servicio servicioGuardado = servicioService.saveServicio(servicioRequest);

        return new ResponseEntity<>(
                servicioMapper.toDtoResponse(servicioGuardado),
                HttpStatus.OK
        );
    }

    @PutMapping("/{idServicio}")
    public ResponseEntity<ServicioResponse> updateServicio(@PathVariable Long idServicio,
                                                           @RequestBody ServicioRequest servicioRequest) {
        Servicio servicioActualizado = servicioService.updateServicio(idServicio, servicioRequest);

        return new ResponseEntity<>(
                servicioMapper.toDtoResponse(servicioActualizado),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{idServicio}")
    public ResponseEntity<Void> deleteServicio(@PathVariable Long idServicio) {
        servicioService.deleteServicio(idServicio);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{idServicio}/activar")
    public ResponseEntity<ServicioResponse> activarServicio(@PathVariable Long idServicio) {
        Servicio servicioActivado = servicioService.activarServicio(idServicio);

        return new ResponseEntity<>(
                servicioMapper.toDtoResponse(servicioActivado),
                HttpStatus.OK
        );
    }

}
