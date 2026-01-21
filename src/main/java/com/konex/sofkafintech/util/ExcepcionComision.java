package com.konex.sofkafintech.util;

import lombok.Data;

/**
 *
 */
@Data
public class ExcepcionComision extends RuntimeException{
    private final String codigo;

    public ExcepcionComision(String mensaje) {
        super(mensaje);
        this.codigo = "Error de negocio";
    }

    public ExcepcionComision(String code, String mensaje) {
        super(mensaje);
        this.codigo = code;
    }
}
