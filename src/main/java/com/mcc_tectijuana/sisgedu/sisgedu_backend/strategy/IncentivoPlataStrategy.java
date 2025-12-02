package com.mcc_tectijuana.sisgedu.sisgedu_backend.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component("Plata")
public class IncentivoPlataStrategy implements IncentivoStrategy {
    @Override
    public BigDecimal calcularMonto() {
        return new BigDecimal("5000.00"); // $5,000 por Plata
    }
}
