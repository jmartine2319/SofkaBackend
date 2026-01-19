package com.konex.sofkafintech.service;

import com.konex.sofkafintech.dto.ComisionFiltroRequest;
import com.konex.sofkafintech.dto.ComisionRequest;
import com.konex.sofkafintech.dto.ComisionResponse;
import com.konex.sofkafintech.dto.ComisionesResponse;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IComisionesService {
    Mono<ComisionResponse> calcularComision(ComisionRequest comisionRequest);
    Mono<List<ComisionesResponse>> consultarComisiones();
    Mono<List<ComisionesResponse>> consultarTransaccionesFiltrado(ComisionFiltroRequest comisionFiltroRequest);
}
