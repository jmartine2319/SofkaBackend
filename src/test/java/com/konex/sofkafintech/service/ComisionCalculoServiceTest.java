package com.konex.sofkafintech.service;

import com.konex.sofkafintech.impl.ComisionesCalculoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ComisionCalculoServiceTest {
    private ComisionesCalculoService comisionesCalculoService;

    @BeforeEach
    void setUp() {
        comisionesCalculoService = new ComisionesCalculoService();
    }

    @Test
    void debeCalcularComisionAlta() {
        BigDecimal monto = new BigDecimal("15000");

        BigDecimal comision = comisionesCalculoService.obtenerValorPorcentaje(monto);

        assertEquals(new BigDecimal("750.00"), comision.setScale(2));
    }

    @Test
    void debeCalcularComisionBaja() {
        BigDecimal monto = new BigDecimal("5000");

        BigDecimal comision = comisionesCalculoService.obtenerValorPorcentaje(monto);

        assertEquals(new BigDecimal("100.00"), comision.setScale(2));
    }
}
