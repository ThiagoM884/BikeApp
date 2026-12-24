package com.thiago.bikeapp.padron.servicio.service;

import com.thiago.bikeapp.padron.servicio.domain.Servicio;
import com.thiago.bikeapp.padron.servicio.dto.ServicioRequest;
import com.thiago.bikeapp.padron.servicio.dto.ServicioResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface IServicioService {

    Page<ServicioResponse> getAllServicios(String q, Pageable page, Boolean estado);
    Servicio findServicioById(Long idServicio);
    Servicio saveServicio(ServicioRequest servicioRequest);
    Servicio updateServicio(Long idServicio, ServicioRequest servicioRequest);
    void deleteServicio(Long idServicio);

    Servicio activarServicio(Long idServicio);
}
