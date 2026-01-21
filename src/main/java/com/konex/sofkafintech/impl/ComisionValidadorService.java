package com.konex.sofkafintech.impl;

import com.konex.sofkafintech.dto.ComisionRequest;
import com.konex.sofkafintech.dto.ComisionResponse;
import com.konex.sofkafintech.dto.ComisionesResponse;
import com.konex.sofkafintech.util.ExcepcionComision;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Componente que permite validar la entrada de datos para validar el request
 */
@Component
public class ComisionValidadorService {

    /**
     * Metodo para validar la peticion recibida
     * @param request cuerpo de la peticion
     */
    public Mono<ComisionResponse> validar(ComisionRequest request) {
        if (request == null || request.getMonto() == null) {
            return Mono.error(new ExcepcionComision("El monto es requerido"));
        }

        if (request.getMonto().compareTo(BigDecimal.ZERO) <= 0) {
            return Mono.error(new ExcepcionComision("El monto debe ser mayor a cero"));
        }
        ComisionResponse response = ComisionResponse.builder()
                .fecha(new Date())
                .exitoso(false)
                .build();
        return Mono.just(response);
    }

}
