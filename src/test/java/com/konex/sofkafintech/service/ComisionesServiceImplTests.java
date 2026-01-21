package com.konex.sofkafintech.service;

import com.konex.sofkafintech.dto.ComisionFiltroRequest;
import com.konex.sofkafintech.dto.ComisionRequest;
import com.konex.sofkafintech.dto.ComisionResponse;
import com.konex.sofkafintech.dto.ComisionesResponse;
import com.konex.sofkafintech.entities.TransaccionesEntitie;
import com.konex.sofkafintech.impl.ComisionValidadorService;
import com.konex.sofkafintech.impl.ComisionesCalculoService;
import com.konex.sofkafintech.impl.ComisionesServiceImpl;
import com.konex.sofkafintech.mapper.ComisionesMapper;
import com.konex.sofkafintech.repository.TransaccionesRepository;
import com.konex.sofkafintech.util.UtilidadesService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

/**
 * Test para validar la logica de transacciones
 */
@ExtendWith(MockitoExtension.class)
public class ComisionesServiceImplTests {
    @InjectMocks
    private ComisionesServiceImpl comisionesService;
    @Mock
    private TransaccionesRepository transaccionRepository;
    @Mock
    private ComisionesCalculoService comisionesCalculoService;
    @Mock
    private ComisionValidadorService comisionValidadorService;
    @Mock
    private ComisionesMapper comisionesMapper;

    private ComisionRequest request;

    @BeforeEach
    void setUp() {
        request = new ComisionRequest();
        request.setMonto(new BigDecimal("1000"));
        request.setFecha("2024-01-01");
    }

    @Test
    void debeCalcularYGuardarComision() {

        TransaccionesEntitie transaccionesEntitie = new TransaccionesEntitie();
        transaccionesEntitie.setId(1L);
        transaccionesEntitie.setMonto(new BigDecimal(1000));

        when(comisionesCalculoService.obtenerValorPorcentaje(any())).thenReturn(new BigDecimal("20"));
        when(comisionesMapper.toEntity(any())).thenReturn(transaccionesEntitie);
        when(transaccionRepository.save(any())).thenReturn(Mono.just(transaccionesEntitie));

        Mono<ComisionResponse> result = comisionesService.calcularComision(request);

        StepVerifier.create(result)
                .assertNext(response -> {
                    assertTrue(response.getExitoso());
                    assertEquals(
                            new BigDecimal("1020"),
                            response.getMonto()
                    );
                })
                .verifyComplete();
    }

    @Test
    void debeRetornarErrorCuandoMontoEsInvalido() {

        doThrow(new IllegalArgumentException("Monto inválido"))
                .when(comisionValidadorService).validar(any());

        StepVerifier.create(comisionesService.calcularComision(request))
                .expectError(IllegalArgumentException.class)
                .verify();
    }

    @Test
    void debeConsultarTodasLasComisiones() {

        TransaccionesEntitie entitie = new TransaccionesEntitie();
        entitie.setMonto(new BigDecimal(15000));

        when(transaccionRepository.findAll()).thenReturn(Flux.just(entitie));
        when(comisionesMapper.toComisionesResponse(any(), any(), any()))
                .thenReturn(new ComisionesResponse());

        StepVerifier.create(comisionesService.consultarComisiones())
                .assertNext(lista -> assertEquals(1, lista.size()))
                .verifyComplete();
    }

}
