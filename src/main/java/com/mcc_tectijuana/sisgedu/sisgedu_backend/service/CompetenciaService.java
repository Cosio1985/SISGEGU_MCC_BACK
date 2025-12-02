package com.mcc_tectijuana.sisgedu.sisgedu_backend.service;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Competencia;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.repository.CompetenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompetenciaService {

    @Autowired
    private CompetenciaRepository competenciaRepository;

    public List<Competencia> findAll() {
        return competenciaRepository.findAllByOrderByFechaDesc();
    }

    public Optional<Competencia> findById(Integer id) {
        return competenciaRepository.findById(id);
    }

    public Competencia save(Competencia competencia) {
        return competenciaRepository.save(competencia);
    }

    public void deleteById(Integer id) {
        competenciaRepository.deleteById(id);
    }
}