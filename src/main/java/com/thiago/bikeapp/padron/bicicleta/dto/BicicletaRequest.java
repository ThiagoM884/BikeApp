package com.thiago.bikeapp.padron.bicicleta.dto;

import jakarta.validation.constraints.Size;

public class BicicletaRequest {


    @Size(min = 0, max = 255, message = "El numero de serie debe contener entre 0 y 255 carácteres")
    private String numeroSerie;




}
