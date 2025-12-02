package com.mcc_tectijuana.sisgedu.sisgedu_backend.strategy;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component("Oro") // El nombre es clave para seleccionarla después
public class IncentivoOroStrategy implements IncentivoStrategy {
    @Override
    public BigDecimal calcularMonto() {
        return new BigDecimal("10000.00"); // $10,000 por Oro
    }
}