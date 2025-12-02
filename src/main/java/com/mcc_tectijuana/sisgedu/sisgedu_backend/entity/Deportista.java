package com.mcc_tectijuana.sisgedu.sisgedu_backend.entity;
import jakarta.persistence.*;
        import lombok.Data;
import java.util.Date;
import java.util.Set; // Importante para la relación N-N

@Data
@Entity
@Table(name = "DEPORTISTA")
public class Deportista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ALUMNO")
    private Integer id;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "APELLIDOP")
    private String apellidoPaterno;

    @Column(name = "APELLIDOM")
    private String apellidoMaterno;

    @Temporal(TemporalType.DATE)
    @Column(name = "FECHA_NAC")
    private Date fechaNacimiento;

    @Column(name = "NUM_CONTROL")
    private Integer numControl;

    @Column(name = "TELEFONO")
    private String telefono;

    @Column(name = "CARRERA")
    private String carrera;

    @Column(name = "SEMESTRE")
    private Integer semestre;

    @Column(name = "EMAIL")
    private String email;

    // --- RELACIÓN 1: @ManyToOne (Muchos deportistas a Una institucion) ---
    @ManyToOne
    @JoinColumn(name = "INSTITUCION_ID_INSTITUCION", nullable = false) // Mapea la FK
    private Institucion institucion;

    // --- RELACIÓN 2: @ManyToMany (Muchos deportistas a Muchas disciplinas) ---
    @ManyToMany(fetch = FetchType.LAZY) // LAZY = solo carga las disciplinas cuando se pidan
    @JoinTable(
            name = "DEPORTISTA_has_DISCIPLINA", // Nombre de la tabla intermedia
            joinColumns = @JoinColumn(name = "DEPORTISTA_ID_ALUMNO"), // Mi ID en la tabla intermedia
            inverseJoinColumns = @JoinColumn(name = "DISCIPLINA_ID_DISCIPLINA") // El ID de la otra tabla
    )
    private Set<Disciplina> disciplinas;
}