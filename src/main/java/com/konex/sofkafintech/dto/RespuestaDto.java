package com.konex.sofkafintech.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RespuestaDto {
    private Boolean exitoso;
    private String descripcion;
}
