package com.konex.sofkafintech.util;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Clase de utilidades
 */
@Component
public class UtilidadesService {
    /**
     * Metodo para convertir cadena de string a localdate
     * @param fecha fecha a convertir
     * @return localdate convertido
     */
    public static LocalDate convertirStringALocaldate(String fecha){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            return LocalDate.parse(fecha, formatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

}
