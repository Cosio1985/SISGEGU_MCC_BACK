package com.mcc_tectijuana.sisgedu.sisgedu_backend.repository;


import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Resultados;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.dto.ReporteDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VisorResultRepository extends JpaRepository<Resultados, Integer> {

    // Esta consulta construye el objeto ReporteDTO directamente
    // COALESCE(:nombre, '') sirve para que si el filtro es nulo, traiga todo
    @Query("SELECT new com.mcc_tectijuana.sisgedu.sisgedu_backend.dto.ReporteDTO(" +
            "d.nombre, d.apellidoPaterno, d.email, i.nomInstituto, " +
            "c.descripcion, r.posicion, r.marcaRecord, r.fechaResultado) " +
            "FROM Resultados r " +
            "LEFT JOIN r.deportista d " +   // <--- CAMBIO AQUÍ (LEFT)
            "LEFT JOIN d.institucion i " +  // <--- CAMBIO AQUÍ (LEFT)
            "LEFT JOIN r.competencia c " +  // <--- CAMBIO AQUÍ (LEFT)
            "WHERE (:nombre IS NULL OR d.nombre LIKE %:nombre% OR d.apellidoPaterno LIKE %:nombre%) " +
            "AND (:posicion IS NULL OR r.posicion = :posicion)")
    List<ReporteDTO> buscarReporteGeneral(@Param("nombre") String nombre,
                                          @Param("posicion") Integer posicion);
}