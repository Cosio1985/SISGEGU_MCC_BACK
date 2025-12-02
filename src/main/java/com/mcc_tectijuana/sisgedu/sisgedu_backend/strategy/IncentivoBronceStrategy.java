package com.mcc_tectijuana.sisgedu.sisgedu_backend.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component("Bronce")
public class IncentivoBronceStrategy implements IncentivoStrategy {
    @Override
    public BigDecimal calcularMonto() {
        return new BigDecimal("2000.00"); // $2,000 por Bronce
    }
}