package com.konex.sofkafintech.impl;

import com.konex.sofkafintech.dto.ComisionFiltroRequest;
import com.konex.sofkafintech.dto.ComisionRequest;
import com.konex.sofkafintech.dto.ComisionResponse;
import com.konex.sofkafintech.dto.ComisionesResponse;
import com.konex.sofkafintech.entities.TransaccionesEntitie;
import com.konex.sofkafintech.mapper.ComisionesMapper;
import com.konex.sofkafintech.repository.TransaccionesRepository;
import com.konex.sofkafintech.service.IComisionesService;
import com.konex.sofkafintech.util.UtilidadesService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
 * @author Julian Martinez
 * @version 1.0.0
 * Service que tiene logica para procesar el calculo de la comisión recibida
 */
@Service
@AllArgsConstructor
public class ComisionesServiceImpl implements IComisionesService {

    private final ComisionesCalculoService comisionCalculo;
    private final ComisionValidadorService comisionValidador;
    private final ComisionesMapper comisionesMapper;

    private final TransaccionesRepository transactionRepository;

    /**
     * Metodo que recibe la peticion para el flujo reactio
     * @param comisionRequest peticion recibida del controller
     * @return response con la comision calculada
     */
    @Override
    public Mono<ComisionResponse> calcularComision(ComisionRequest comisionRequest) {
        return Mono.just(comisionRequest)
                .doOnNext(comisionValidador::validar)
                .flatMap(this::guardarTransaccion)
                .map(this::crearRespuesta);
    }

    /**
     * Metodo para guardar transaccion recibida
     * @param request peticion procesada
     * @return entidad guardada
     */
    private Mono<TransaccionesEntitie> guardarTransaccion(ComisionRequest request) {
        BigDecimal comision = comisionCalculo.obtenerValorPorcentaje(request.getMonto());
        BigDecimal montoTotal = request.getMonto().add(comision);

        Mono<TransaccionesEntitie> entitieTransaccion =
                request.getId() != null
                        ? transactionRepository.findById(request.getId())
                        : Mono.just(comisionesMapper.toEntity(request));

        return entitieTransaccion
                .switchIfEmpty(Mono.error(
                        new RuntimeException("Transacción no encontrada")))
                .map(entity -> {
                    entity.setMonto(request.getMonto());
                    entity.setFecha(
                            UtilidadesService.convertirStringALocaldate(request.getFecha())
                    );
                    return entity;
                })
                .flatMap(transactionRepository::save)
                .doOnNext(e -> e.setMonto(montoTotal));
    }

    /**
     * Metodo para retornar respuesta de obtener calculo de comision
     * @param entity consulta ed la transaccion
     * @return dto de respuesta
     */
    private ComisionResponse crearRespuesta(TransaccionesEntitie entity) {
        return ComisionResponse.builder()
                .fecha(new Date())
                .monto(entity.getMonto())
                .exitoso(true)
                .descripcion("Transacción exitosa")
                .build();
    }

    /**
     * Metodo que recupera tdoas las transacciones
     * @return lista de transaccines de comisiones
     */
    @Override
    public Mono<List<ComisionesResponse>> consultarComisiones() {

        return transactionRepository.findAll()
                .map(entity ->
                        comisionesMapper.toComisionesResponse(
                                entity,
                                comisionCalculo.obtenerPorcentaje(entity.getMonto()),
                                comisionCalculo.obtenerValorPorcentaje(entity.getMonto())
                        )
                )
                .collectList();
    }

    /**
     * Metodo que recupera tdoas las transacciones que coincidan con el filtro
     * @return lista de transaccines de comisiones filtradas
     */
    @Override
    public Mono<List<ComisionesResponse>> consultarTransaccionesFiltrado(
            ComisionFiltroRequest request) {

        LocalDate inicio =
                UtilidadesService.convertirStringALocaldate(request.getFechaInicio());
        LocalDate fin =
                UtilidadesService.convertirStringALocaldate(request.getFechaFin());

        return transactionRepository.findByFechaBetween(inicio, fin)
                .map(entity ->
                        comisionesMapper.toComisionesResponse(
                                entity,
                                comisionCalculo.obtenerPorcentaje(entity.getMonto()),
                                comisionCalculo.obtenerValorPorcentaje(entity.getMonto())
                        )
                )
                .collectList();
    }
}
