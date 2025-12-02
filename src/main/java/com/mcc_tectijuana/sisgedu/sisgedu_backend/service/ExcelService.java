package com.mcc_tectijuana.sisgedu.sisgedu_backend.service;



import com.mcc_tectijuana.sisgedu.sisgedu_backend.dto.ReporteDTO;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ExcelService {

    public ByteArrayInputStream generarExcelReporte(List<ReporteDTO> datos) throws IOException {
        // 1. Crear el libro de trabajo (Workbook) y la hoja
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Resultados Deportivos");

            // 2. Crear estilo para el encabezado (Negrita y fondo gris)
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            // 3. Crear Fila de Encabezados
            Row headerRow = sheet.createRow(0);
            String[] columnas = {"Deportista", "Email", "Institución", "Competencia", "Posición", "Marca", "Incentivo Est."};

            for (int i = 0; i < columnas.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columnas[i]);
                cell.setCellStyle(headerStyle);
            }

            // 4. Llenar datos
            int rowIdx = 1;
            for (ReporteDTO dato : datos) {
                Row row = sheet.createRow(rowIdx++);

                row.createCell(0).setCellValue(dato.getNombreDeportista());
                row.createCell(1).setCellValue(dato.getEmail());
                row.createCell(2).setCellValue(dato.getNombreInstitucion());
                row.createCell(3).setCellValue(dato.getNombreCompetencia());
                row.createCell(4).setCellValue(dato.getPosicion()); // Números
                row.createCell(5).setCellValue(dato.getMarca());

                // Formato de moneda para el incentivo (simple)
                row.createCell(6).setCellValue(dato.getIncentivoTeorico().doubleValue());
            }

            // 5. Auto-ajustar ancho de columnas
            for (int i = 0; i < columnas.length; i++) {
                sheet.autoSizeColumn(i);
            }

            // 6. Escribir a un flujo de salida (bytes)
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        }
    }
}