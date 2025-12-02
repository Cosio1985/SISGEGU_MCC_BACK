package com.mcc_tectijuana.sisgedu.sisgedu_backend.service;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Resultados;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.repository.ResultadosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResultadosService {

    @Autowired
    private ResultadosRepository resultadosRepository;

    public List<Resultados> findAll() {
        return resultadosRepository.findAll();
    }

    public Optional<Resultados> findById(Integer id) {
        return resultadosRepository.findById(id);
    }

    public Resultados save(Resultados resultados) {
        return resultadosRepository.save(resultados);
    }

    public void deleteById(Integer id) {
        resultadosRepository.deleteById(id);
    }

    // --- Métodos de Lógica de Negocio (¡Importante!) ---
    // Más adelante, aquí agregaremos lógica específica.
    // Por ejemplo, un método para buscar todos los resultados de UN solo atleta.

    /*
    public List<Resultados> findByDeportistaId(Integer deportistaId) {
        // Esto requiere crear un método personalizado en el ResultadosRepository
        // Por ahora lo dejamos pendiente, pero aquí iría esa lógica.
        return resultadosRepository.findByDeportistaId(deportistaId);
    }
    */
}