package com.mcc_tectijuana.sisgedu.sisgedu_backend.dto;

import lombok.Data;
import java.util.Date;
import java.math.BigDecimal;

@Data
public class ReporteDTO {
    private String nombreDeportista;
    private String email;
    private String nombreInstitucion;
    private String nombreCompetencia;
    private Integer posicion;
    private String marca;
    private Date fechaResultado;
    private BigDecimal incentivoTeorico; // Calculado según la posición

    // Constructor para facilitar la consulta JPA
    public ReporteDTO(String nombre, String paterno, String email, String institucion,
                      String competencia, Integer posicion, String marca, Date fecha) {
        // Manejo seguro de nulos en el nombre
        this.nombreDeportista = (nombre != null ? nombre : "") + " " + (paterno != null ? paterno : "");
        this.email = email;
        this.nombreInstitucion = institucion != null ? institucion : "Sin Institución"; // <--- OJO
        this.nombreCompetencia = competencia;
        this.posicion = posicion;
        this.marca = marca;
        this.fechaResultado = fecha;

        // Lógica del incentivo (igual que antes)
        if(posicion != null && posicion == 1) this.incentivoTeorico = new BigDecimal(10000);
        else if(posicion != null && posicion == 2) this.incentivoTeorico = new BigDecimal(5000);
        else if(posicion != null && posicion == 3) this.incentivoTeorico = new BigDecimal(2000);
        else this.incentivoTeorico = BigDecimal.ZERO;
    }
}