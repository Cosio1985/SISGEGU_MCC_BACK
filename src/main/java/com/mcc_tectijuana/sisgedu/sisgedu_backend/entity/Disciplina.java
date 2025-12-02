package com.mcc_tectijuana.sisgedu.sisgedu_backend.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.Set;

@Data
@Entity
@Table(name = "DISCIPLINA")
public class Disciplina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_DISCIPLINA")
    private Integer id;

    @Column(name = "NOMBRE_DISC")
    private String nombre;

    @Column(name = "CATEGORIA")
    private String categoria;

    @Column(name = "RAMA")
    private String rama;

    // Esta es la otra parte de la relación N-N
    // "mappedBy" le dice a JPA que la configuración ya está en la clase Deportista
    @ManyToMany(mappedBy = "disciplinas")
    private Set<Deportista> deportistas;
}