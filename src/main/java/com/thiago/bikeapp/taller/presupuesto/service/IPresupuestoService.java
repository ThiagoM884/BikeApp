package com.thiago.bikeapp.taller.presupuesto.service;

import com.thiago.bikeapp.taller.presupuesto.domain.Presupuesto;
import com.thiago.bikeapp.taller.presupuesto.dto.PresupuestoRequest;

public interface IPresupuestoService {


    Presupuesto savePresupuesto(PresupuestoRequest request);
}
