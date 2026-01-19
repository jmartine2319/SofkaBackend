package com.konex.sofkafintech.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import com.konex.sofkafintech.dto.ComisionRequest;
import com.konex.sofkafintech.dto.ComisionResponse;
import com.konex.sofkafintech.dto.ComisionesResponse;
import com.konex.sofkafintech.service.IComisionesService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Test para el controlador de transacciones
 */
@ExtendWith(MockitoExtension.class)
public class ComisionesControllerTest {
    @Mock
    private IComisionesService comisionesService;
    @InjectMocks
    ComisionesController comisionesController;

    @Test
    void testRregistrarTransaccion(){
        ComisionResponse comision= ComisionResponse.builder()
                .monto(BigDecimal.valueOf(10L)).build();
        ComisionRequest comisionDto = new ComisionRequest();
        comisionDto.setMonto(
                BigDecimal.valueOf(10L)
        );
        when(comisionesService.calcularComision(comisionDto)).thenReturn(Mono.just(comision));
        var response = comisionesController.calcularComision(comisionDto);

        assertThat(response).isNotNull();
    }

    @Test
    void testRecuperarTransacciones(){

        List<ComisionesResponse> listaComision = new ArrayList<>();
        ComisionesResponse comision = new ComisionesResponse();
        listaComision.add(comision);
        Mono<List<ComisionesResponse>> listaMock = Mono.just(listaComision);
        when(comisionesService.consultarComisiones()).thenReturn(listaMock);
        var response = comisionesController.consultarTransacciones();

        assertThat(response).isNotNull();
    }
}
