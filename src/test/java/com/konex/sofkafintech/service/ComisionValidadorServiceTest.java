package com.konex.sofkafintech.service;

import com.konex.sofkafintech.dto.ComisionRequest;
import com.konex.sofkafintech.impl.ComisionValidadorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class ComisionValidadorServiceTest {
    private ComisionValidadorService comisionValidador;

    @BeforeEach
    void setUp() {
        comisionValidador = new ComisionValidadorService();
    }

    @Test
    void debeLanzarExcepcionCuandoMontoEsNull() {
        ComisionRequest request = new ComisionRequest();

        assertThrows(
                IllegalArgumentException.class,
                () -> comisionValidador.validar(request)
        );
    }

    @Test
    void debeLanzarExcepcionCuandoMontoEsCero() {
        ComisionRequest request = new ComisionRequest();
        request.setMonto(BigDecimal.ZERO);

        assertThrows(
                IllegalArgumentException.class,
                () -> comisionValidador.validar(request)
        );
    }

    @Test
    void noDebeLanzarExcepcionCuandoMontoEsValido() {
        ComisionRequest request = new ComisionRequest();
        request.setMonto(new BigDecimal("1000"));

        assertDoesNotThrow(() -> comisionValidador.validar(request));
    }
}
