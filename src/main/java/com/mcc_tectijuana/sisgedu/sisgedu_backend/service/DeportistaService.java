package com.mcc_tectijuana.sisgedu.sisgedu_backend.service;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Deportista;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.repository.DeportistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // <-- ¡PATRÓN SINGLETON! Spring gestiona esta clase como un Singleton.
public class DeportistaService {

    @Autowired // <-- Inyección de dependencias
    private DeportistaRepository deportistaRepository;

    public List<Deportista> findAll() {
        return deportistaRepository.findAllByOrderByApellidoPaternoAsc();
    }

    public Optional<Deportista> findById(Integer id) {
        return deportistaRepository.findById(id);
    }

    public Deportista save(Deportista deportista) {
        return deportistaRepository.save(deportista);
    }

    public void deleteById(Integer id) {
        deportistaRepository.deleteById(id);
    }

    // Aquí puedes añadir lógica más compleja
    // ej. public Deportista update(Integer id, Deportista deportistaDetails) { ... }
}