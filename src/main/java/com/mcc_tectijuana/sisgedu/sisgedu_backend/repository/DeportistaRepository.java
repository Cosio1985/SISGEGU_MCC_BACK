package com.mcc_tectijuana.sisgedu.sisgedu_backend.repository;

import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Deportista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// JpaRepository< ClaseDeLaEntidad, TipoDeDatoDelID >
@Repository
public interface DeportistaRepository extends JpaRepository<Deportista, Integer> {
    // ¡Listo! No necesitamos más código.
    // Spring nos da automáticamente:
    // findAll() (Obtener todos)
    // findById() (Obtener uno)
    // save() (Crear o Actualizar)
    // deleteById() (Borrar)

    // SELECT * FROM DEPORTISTA ORDER BY APELLIDO_PATERNO ASC
    List<Deportista> findAllByOrderByApellidoPaternoAsc();
}