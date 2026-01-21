package com.konex.sofkafintech.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ComisionesResponse {
    private Long id;
    private BigDecimal monto;
    private String fecha;
    private String porcentaje;
    private BigDecimal montoCalculado;
}
