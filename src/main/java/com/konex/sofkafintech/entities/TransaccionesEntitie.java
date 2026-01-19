package com.konex.sofkafintech.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Table("TRANSACCIONES")
@Data
public class TransaccionesEntitie {
    @Id
    private Long id;

    @Column("MONTO")
    private BigDecimal monto;

    @Column("FECHA")
    private LocalDate fecha;
}
