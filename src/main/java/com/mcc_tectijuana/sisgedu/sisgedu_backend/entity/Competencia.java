package com.mcc_tectijuana.sisgedu.sisgedu_backend.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Data
@Entity
@Table(name = "COMPETENCIA")
public class Competencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Le dice a JPA que es AUTO_INCREMENT
    @Column(name = "ID_COMPETENCIA")
    private Integer id;

    @Column(name = "DESCRIP_COMP")
    private String descripcion;

    @Column(name = "TIPO_COMP")
    private String tipo;

    @Column(name = "LUGAR_COMP")
    private String lugar;

    @Temporal(TemporalType.DATE) // Importante para mapear SQL DATE a Java Date
    @Column(name = "FECHA_COMP")
    private Date fecha;
}