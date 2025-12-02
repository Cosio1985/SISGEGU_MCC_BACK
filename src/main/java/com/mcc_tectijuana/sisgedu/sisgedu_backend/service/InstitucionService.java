package com.mcc_tectijuana.sisgedu.sisgedu_backend.service;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Institucion;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.repository.InstitucionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstitucionService {

    @Autowired
    private InstitucionRepository institucionRepository;

    public List<Institucion> findAll() {
        return institucionRepository.findAllByOrderByNomInstitutoAsc();
    }

    public Optional<Institucion> findById(Integer id) {
        return institucionRepository.findById(id);
    }

    public Institucion save(Institucion institucion) {
        return institucionRepository.save(institucion);
    }

    public void deleteById(Integer id) {
        institucionRepository.deleteById(id);
    }
}
