package com.mcc_tectijuana.sisgedu.sisgedu_backend.controller;

import com.mcc_tectijuana.sisgedu.sisgedu_backend.dto.ReporteDTO;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.repository.VisorResultRepository;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.service.ExcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@CrossOrigin(originPatterns = "*") // Para evitar bloqueo de CORS
public class ReporteController {

    @Autowired
    private VisorResultRepository resultadosRepository;
    @Autowired private ExcelService excelService; // <--- INYECTAR SERVICIO

    // GET /api/reportes/general?nombre=Juan&posicion=1
    @GetMapping("/general")
    public List<ReporteDTO> obtenerReporteGeneral(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) Integer posicion
    ) {
        return resultadosRepository.buscarReporteGeneral(nombre, posicion);
    }

    // --- NUEVO ENDPOINT PARA DESCARGAR EXCEL ---
    @GetMapping("/general/exportar")
    public ResponseEntity<InputStreamResource> exportarExcel(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) Integer posicion
    ) throws IOException {

        // 1. Buscamos los mismos datos que ve el usuario
        List<ReporteDTO> datos = resultadosRepository.buscarReporteGeneral(nombre, posicion);

        // 2. Generamos el archivo
        ByteArrayInputStream in = excelService.generarExcelReporte(datos);

        // 3. Preparamos la respuesta HTTP para descarga
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=Reporte_Resultados.xlsx");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(in));
    }
}