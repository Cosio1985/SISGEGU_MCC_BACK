package com.mcc_tectijuana.sisgedu.sisgedu_backend.controller;

import com.mcc_tectijuana.sisgedu.sisgedu_backend.dto.DashboardDTO;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.repository.*;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.DeportistaApoyo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired private DeportistaRepository deportistaRepo;
    @Autowired private InstitucionRepository institucionRepo;
    @Autowired private CompetenciaRepository competenciaRepo;
    @Autowired private DeportistaApoyoRepository apoyoRepo;

    @GetMapping("/resumen")
    public ResponseEntity<DashboardDTO> obtenerResumen() {
        DashboardDTO stats = new DashboardDTO();

        // 1. Contamos los registros usando los métodos count() de JPA
        stats.setTotalAtletas(deportistaRepo.count());
        stats.setTotalInstituciones(institucionRepo.count());
        stats.setTotalCompetencias(competenciaRepo.count());

        // 2. Sumamos el dinero entregado
        // (Esto es una forma manual, en SQL avanzado usaríamos SUM(),
        // pero para tu nivel actual esto funciona bien)
        List<DeportistaApoyo> apoyos = apoyoRepo.findAll();
        BigDecimal sumaTotal = BigDecimal.ZERO;

        for (DeportistaApoyo apoyo : apoyos) {
            sumaTotal = sumaTotal.add(new BigDecimal(apoyo.getMonto()));
        }
        stats.setTotalDineroIncentivos(sumaTotal);

        return ResponseEntity.ok(stats);
    }
}