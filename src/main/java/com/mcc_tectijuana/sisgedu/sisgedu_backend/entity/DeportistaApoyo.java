package com.mcc_tectijuana.sisgedu.sisgedu_backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Data
@Entity
@Table(name = "DEPORTISTA_APOYO")
public class DeportistaApoyo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_APOYO_OTORGADO")
    private Integer id;

    @Column(name = "MONTO_APOTO") // OJO: Hay un typo en tu SQL (APOTO), lo respeto
    private Integer monto;

    @Temporal(TemporalType.DATE)
    @Column(name = "FECHA_OTORGAMIENTO")
    private Date fechaOtorgamiento;
}