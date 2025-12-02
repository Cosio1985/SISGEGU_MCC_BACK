package com.mcc_tectijuana.sisgedu.sisgedu_backend.entity;
import jakarta.persistence.*;
        import lombok.Data; // Importa Lombok

@Data // Lombok: crea getters, setters, toString, etc. automáticamente
@Entity // Le dice a JPA que esta clase es una tabla
@Table(name = "INSTITUCION") // El nombre exacto de la tabla en MySQL
public class Institucion {

    @Id // Marca esto como la llave primaria (PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incremental
    @Column(name = "ID_INSTITUCION")
    private Integer id_institucion;

    @Column(name = "NOM_INSTITUTO")
    private String nomInstituto;

    @Column(name = "TELEFONO_INST")
    private String telefono;

    @Column(name = "EMAIL_INST")
    private String email;

    @Column(name = "CALLE_INST")
    private String calle;

    @Column(name = "NUM_INST")
    private Integer numero;

    @Column(name = "COLONIA_INST")
    private String colonia;

    @Column(name = "CP_INST")
    private Integer cp;

    @Column(name = "CIUDAD_INST")
    private String ciudad;
}