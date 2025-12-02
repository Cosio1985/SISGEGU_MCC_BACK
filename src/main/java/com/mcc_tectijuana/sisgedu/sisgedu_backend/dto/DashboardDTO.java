package com.mcc_tectijuana.sisgedu.sisgedu_backend.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class DashboardDTO {
    private long totalAtletas;
    private long totalInstituciones;
    private long totalCompetencias;
    private BigDecimal totalDineroIncentivos;
}