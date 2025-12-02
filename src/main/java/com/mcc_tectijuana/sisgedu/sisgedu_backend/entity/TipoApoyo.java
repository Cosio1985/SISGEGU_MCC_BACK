package com.mcc_tectijuana.sisgedu.sisgedu_backend.entity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "TIPO_APOYO")
public class TipoApoyo {

    @Id
    @Column(name = "ID_TIPOAPOYO")
    private Integer id; // No es auto-increment

    @Column(name = "NOMBRE_APOYO")
    private String nombre;

    @Column(name = "DESCRIP_APOYO")
    private String descripcion;

    // --- Relación con Deportista ---
    @ManyToOne
    @JoinColumn(name = "DEPORTISTA_ID_ALUMNO", nullable = false)
    private Deportista deportista;

    // --- Relación con el Apoyo Otorgado ---
    @ManyToOne
    @JoinColumn(name = "DEPORTISTA_APOYO_ID_APOYO_OTORGADO", nullable = false)
    private DeportistaApoyo deportistaApoyo;
}
