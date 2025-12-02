package com.mcc_tectijuana.sisgedu.sisgedu_backend.service;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.TipoApoyo;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.repository.TipoApoyoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TipoApoyoService {

    @Autowired
    private TipoApoyoRepository tipoApoyoRepository;

    public List<TipoApoyo> findAll() {
        return tipoApoyoRepository.findAll();
    }

    public Optional<TipoApoyo> findById(Integer id) {
        return tipoApoyoRepository.findById(id);
    }

    public TipoApoyo save(TipoApoyo tipoApoyo) {
        return tipoApoyoRepository.save(tipoApoyo);
    }

    public void deleteById(Integer id) {
        tipoApoyoRepository.deleteById(id);
    }
}