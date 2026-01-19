package com.konex.sofkafintech.utils;

import com.konex.sofkafintech.util.UtilidadesService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test para la clase utilidades
 */
@ExtendWith(MockitoExtension.class)
public class UtilidadesServiceTest {

    @Test
    void convertirStringALocaldateTest(){
        var response = UtilidadesService.convertirStringALocaldate("18/01/2025");
        assertThat(response).isNotNull();
    }
    @Test
    void convertirStringALocaldateNuloTest(){
        var response = UtilidadesService.convertirStringALocaldate("18-01-2025");
        assertThat(response).isNull();
    }
}
