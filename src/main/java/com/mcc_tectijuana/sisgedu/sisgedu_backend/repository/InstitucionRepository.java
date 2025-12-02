package com.mcc_tectijuana.sisgedu.sisgedu_backend.repository;

import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Deportista;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Institucion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// JpaRepository< ClaseDeLaEntidad, TipoDeDatoDelID >
@Repository
public interface InstitucionRepository extends JpaRepository<Institucion, Integer> {
    // SELECT * FROM INSTITUCION ORDER BY NOM_INSTITUTO ASC
    List<Institucion> findAllByOrderByNomInstitutoAsc();
    // ¡Listo! No necesitamos más código.
    // Spring nos da automáticamente:
    // findAll() (Obtener todos)
    // findById() (Obtener uno)
    // save() (Crear o Actualizar)
    // deleteById() (Borrar)
}