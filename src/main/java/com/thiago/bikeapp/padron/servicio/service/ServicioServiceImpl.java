package com.thiago.bikeapp.padron.servicio.service;

import com.thiago.bikeapp.padron.alicuota.domain.Alicuota;
import com.thiago.bikeapp.padron.alicuota.service.IAlicuotaService;
import com.thiago.bikeapp.padron.servicio.domain.CategoriaServicio;
import com.thiago.bikeapp.padron.servicio.domain.Servicio;
import com.thiago.bikeapp.padron.servicio.dto.ServicioRequest;
import com.thiago.bikeapp.padron.servicio.dto.ServicioResponse;
import com.thiago.bikeapp.padron.servicio.mapper.ServicioMapper;
import com.thiago.bikeapp.padron.servicio.repository.ServicioRepository;
import com.thiago.bikeapp.shared.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioServiceImpl implements IServicioService {

    private final IAlicuotaService alicuotaService;
    private final ICategoriaServicioService categoriaServicioService;
    private final ServicioRepository servicioRepository;
    private final ServicioMapper servicioMapper;

    public ServicioServiceImpl(IAlicuotaService alicuotaService, ICategoriaServicioService categoriaServicioService, ServicioRepository servicioRepository, ServicioMapper servicioMapper) {
        this.alicuotaService = alicuotaService;
        this.categoriaServicioService = categoriaServicioService;
        this.servicioRepository = servicioRepository;
        this.servicioMapper = servicioMapper;
    }

    @Override
    public Page<ServicioResponse> getAllServicios(String q, Pageable page, Boolean estado) {
        Page<Servicio> p;

//        if( q != null && !q.trim().isEmpty()) {
//            p = servicioRepository.buscar(q.trim(), page);
//        } else {
//            p = servicioRepository.findAll(page);
//        }

        p = servicioRepository.buscar(q,page, estado);

        List<ServicioResponse> servicios = p
                .stream()
                .map(servicioMapper::toDtoResponse)
                .toList();

       return new PageImpl<>(
               servicios,
               page,
               p.getTotalElements()
       );
    }

    @Override
    public Servicio findServicioById(Long idServicio) {
        return servicioRepository.findById(idServicio).orElseThrow(
                () -> new ResourceNotFoundException("No se encontró el servicio con id: "+ idServicio)
        );
    }

    @Override
    public Servicio saveServicio( ServicioRequest servicioRequest) {
        CategoriaServicio categoriaServicio = categoriaServicioService.findById(servicioRequest.getIdCategoria());
        Alicuota alicuota = alicuotaService.findById(servicioRequest.getIdAlicuota());

        Servicio aGuardar = servicioMapper.toEntity(servicioRequest);
        aGuardar.setCategoriaServicio(categoriaServicio);
        aGuardar.setAlicuota(alicuota);

        return servicioRepository.save(aGuardar);
    }

    @Override
    public Servicio updateServicio(Long idServicio, ServicioRequest servicioRequest) {
        CategoriaServicio categoriaServicio = categoriaServicioService.findById(servicioRequest.getIdCategoria());
        Alicuota alicuota = alicuotaService.findById(servicioRequest.getIdAlicuota());

        Servicio aActualizar = this.findServicioById(idServicio);

        servicioMapper.updateFromDtoServicio(servicioRequest, aActualizar);
        aActualizar.setCategoriaServicio(categoriaServicio);
        aActualizar.setAlicuota(alicuota);
        return servicioRepository.save(aActualizar);
    }

    @Override
    public void deleteServicio(Long idServicio) {
        Servicio servicioDesactivado = this.findServicioById(idServicio);
        servicioDesactivado.setActivo(false);
        servicioRepository.save(servicioDesactivado);

    }

    @Override
    public Servicio activarServicio(Long idServicio) {
        Servicio servicioActivar = this.findServicioById(idServicio);
        servicioActivar.setActivo(true);

        return servicioRepository.save(servicioActivar);
    }
}
