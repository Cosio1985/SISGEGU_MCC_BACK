package com.mcc_tectijuana.sisgedu.sisgedu_backend.entity;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Data
@Entity
@Table(name = "RESULTADOS")
public class Resultados {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_RESULTADO")
    private Integer id;

    @Column(name = "POSICION")
    private Integer posicion;

    @Column(name = "MARCA_RECORD")
    private String marcaRecord;

    @Temporal(TemporalType.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "America/Mexico_City") // <--- AGREGA ESTO SI FALTA
    @Column(name = "FECHA_RESULTADO")
    private Date fechaResultado;

    // --- Relación con Deportista ---
    @ManyToOne
    @JoinColumn(name = "DEPORTISTA_ID_ALUMNO", nullable = false)
    private Deportista deportista;

    // --- Relación con Competencia ---
    @ManyToOne
    @JoinColumn(name = "COMPETENCIA_ID_COMPETENCIA", nullable = false)
    private Competencia competencia;
}