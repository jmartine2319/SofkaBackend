package com.konex.sofkafintech.impl;

import com.konex.sofkafintech.dto.ComisionRequest;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ComisionValidadorService {

    /**
     * Metodo para validar la peticion recibida
     * @param request cuerpo de la peticion
     */
    public void validar(ComisionRequest request) {
        if (request == null || request.getMonto() == null) {
            throw new IllegalArgumentException("El monto es requerido");
        }

        if (request.getMonto().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }
    }

}
