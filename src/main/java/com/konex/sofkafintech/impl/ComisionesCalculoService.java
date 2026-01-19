package com.konex.sofkafintech.impl;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Clase para realizar los calculos de la comision
 */
@Component
public class ComisionesCalculoService {
    private static final BigDecimal LIMITE = new BigDecimal("10000");
    private static final BigDecimal PORCENTAJE_ALTO = new BigDecimal("0.05");
    private static final BigDecimal PORCENTAJE_BAJO = new BigDecimal("0.02");

    /**
     * Metodo que obtiene el valor calculado con el porcentaje correspondiente
     * @param monto valor ingresado a calcular
     * @return monto calculado con el porcentaje
     */
    public BigDecimal obtenerValorPorcentaje(BigDecimal monto) {
        return monto.compareTo(LIMITE) > 0
                ? monto.multiply(PORCENTAJE_ALTO)
                : monto.multiply(PORCENTAJE_BAJO);
    }

    /**
     * Metodo del Porcentaje a aplicar
     * @param monto monto a validar
     * @return porcentaje que corresponde
     */
    public String obtenerPorcentaje(BigDecimal monto) {
        return monto.compareTo(LIMITE) > 0 ? "5%" : "2%";
    }
}
