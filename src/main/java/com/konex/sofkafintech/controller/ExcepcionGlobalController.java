package com.konex.sofkafintech.controller;

import com.konex.sofkafintech.dto.ComisionResponse;
import com.konex.sofkafintech.dto.ComisionesResponse;
import com.konex.sofkafintech.util.ExcepcionComision;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import reactor.core.publisher.Mono;

import java.util.Date;

@RestControllerAdvice
public class ExcepcionGlobalController {
    @ExceptionHandler(ExcepcionComision.class)
    public Mono<ComisionResponse> handleBusinessException(
            ExcepcionComision ex) {

        ComisionResponse response = ComisionResponse.builder()
                .fecha(new Date())
                .exitoso(false)
                .descripcion(ex.getMessage())
                .build();

        return Mono.just(response);
    }
}
