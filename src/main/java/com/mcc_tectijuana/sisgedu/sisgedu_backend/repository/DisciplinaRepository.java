package com.mcc_tectijuana.sisgedu.sisgedu_backend.repository;

import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Deportista;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// JpaRepository< ClaseDeLaEntidad, TipoDeDatoDelID >
@Repository
public interface DisciplinaRepository extends JpaRepository<Disciplina, Integer> {
    // ¡Listo! No necesitamos más código.
    // Spring nos da automáticamente:
    // findAll() (Obtener todos)
    // findById() (Obtener uno)
    // save() (Crear o Actualizar)
    // deleteById() (Borrar)
}