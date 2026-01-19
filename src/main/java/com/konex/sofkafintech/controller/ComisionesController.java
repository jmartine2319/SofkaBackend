package com.konex.sofkafintech.controller;

import com.konex.sofkafintech.dto.*;
import com.konex.sofkafintech.service.IComisionesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

/**
 * @author Julian Martinez
 * @version 1.0.0
 * Controller que recibe la petición para la comision
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/comision")
public class ComisionesController {

    private final IComisionesService comisionesService;

    /**
     * Metodo para tester
     * @return texto informativo
     */
    @GetMapping("/test")
    public String test(){
        return "Servicio desplegado :)";
    }

    /**
     * Metodo que permite calcular la comsision
     * @param comisionDto peticion recibida
     * @return response con la comision calculada
     */
    @PostMapping
    @CrossOrigin
    public Mono<ComisionResponse> calcularComision(@RequestBody ComisionRequest comisionDto){
        return comisionesService.calcularComision(comisionDto);
    }

    /**
     * Metodo para consultar todas las transacciones
     * @return lista total de transaccciones
     */
    @GetMapping("/listar")
    @CrossOrigin
    public Mono<List<ComisionesResponse>>  consultarTransacciones(){
        return comisionesService.consultarComisiones();
    }

    /**
     * Metodo para consultar transacciones filrtando por fecha
     * @param comisionFiltroRequest filtros por fecha inicio y fin
     * @return resultado de busqueda de transaccines
     */
    @PostMapping("filtrar")
    @CrossOrigin
    public Mono<List<ComisionesResponse>>  consultarTransacciones(@RequestBody ComisionFiltroRequest comisionFiltroRequest){
        return comisionesService.consultarTransaccionesFiltrado(comisionFiltroRequest);
    }
}
