package com.mcc_tectijuana.sisgedu.sisgedu_backend.repository;

import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // Método mágico para buscar por nombre de usuario
    Optional<Usuario> findByUsername(String username);
}