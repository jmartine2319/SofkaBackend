package com.konex.sofkafintech.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ComisionRequest {
    private BigDecimal monto;
    private Long comisionPorcentaje;
    private String fecha;
    private Long id;
}
