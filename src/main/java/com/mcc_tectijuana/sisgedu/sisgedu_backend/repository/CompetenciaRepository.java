package com.mcc_tectijuana.sisgedu.sisgedu_backend.repository;

import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Competencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// JpaRepository< ClaseDeLaEntidad, TipoDeDatoDelID >
@Repository
public interface CompetenciaRepository extends JpaRepository<Competencia, Integer> {
    // ¡Listo! No necesitamos más código.
    // Spring nos da automáticamente:
    // findAll() (Obtener todos)
    // findById() (Obtener uno)
    // save() (Crear o Actualizar)
    // deleteById() (Borrar)
    // SELECT * FROM COMPETENCIA ORDER BY FECHA DESC
    List<Competencia> findAllByOrderByFechaDesc();
}