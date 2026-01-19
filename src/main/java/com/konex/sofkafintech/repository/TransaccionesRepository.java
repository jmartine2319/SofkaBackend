package com.konex.sofkafintech.repository;

import com.konex.sofkafintech.entities.TransaccionesEntitie;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.time.LocalDate;

/**
 * Repositorio de transacciones de las comisiones
 */
@Repository
public interface TransaccionesRepository extends ReactiveCrudRepository<TransaccionesEntitie,Long> {
    /**
     * Metodo para filtrar transacciones por fecha registrada
     * @param fechaInicio fecha inicio de busqueda
     * @param fechaFin fecha fin de busqueda
     * @return lista de transacciones filtradas
     */
    Flux<TransaccionesEntitie> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);
}
