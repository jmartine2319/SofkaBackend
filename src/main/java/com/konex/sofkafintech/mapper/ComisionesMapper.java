package com.konex.sofkafintech.mapper;

import com.konex.sofkafintech.dto.ComisionRequest;
import com.konex.sofkafintech.dto.ComisionResponse;
import com.konex.sofkafintech.dto.ComisionesResponse;
import com.konex.sofkafintech.entities.TransaccionesEntitie;
import com.konex.sofkafintech.util.UtilidadesService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Clase mapper de comisiones transaccion
 */
@Component
@RequiredArgsConstructor
public class ComisionesMapper {
    private final ModelMapper modelMapper;

    /**
     * Metodoapra convertir a entidad
     * @param request peticion recibida
     * @return entidad convertida
     */
    public TransaccionesEntitie toEntity(ComisionRequest request) {
        TransaccionesEntitie entity = modelMapper.map(request, TransaccionesEntitie.class);
        entity.setMonto(request.getMonto());
        entity.setFecha(UtilidadesService.convertirStringALocaldate(request.getFecha()));
        return entity;
    }

    /**
     * Metodo para generar la peticion de respuesta del calculo comision
     * @param entity entidad obtenida de la consulta
     * @param porcentaje porcentaje utilizado para el calculo
     * @param montoCalculado monto calculado con el porcentaje que le aplica
     * @return Dto convertido
     */
    public ComisionesResponse toComisionesResponse(
            TransaccionesEntitie entity,
            String porcentaje,
            BigDecimal montoCalculado
    ) {
        ComisionesResponse response = modelMapper.map(entity, ComisionesResponse.class);
        response.setPorcentaje(porcentaje);
        response.setMontoCalculado(montoCalculado);
        return response;
    }
}
