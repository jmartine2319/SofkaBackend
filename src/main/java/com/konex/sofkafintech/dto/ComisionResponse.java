package com.konex.sofkafintech.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@Builder
public class ComisionResponse{
    public BigDecimal monto;
    public Date fecha;
    private Boolean exitoso;
    private String descripcion;
}
