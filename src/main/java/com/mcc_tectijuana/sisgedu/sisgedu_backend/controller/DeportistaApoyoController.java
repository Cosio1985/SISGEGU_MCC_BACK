package com.mcc_tectijuana.sisgedu.sisgedu_backend.controller;

import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.DeportistaApoyo;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.service.DeportistaApoyoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping; // Asegúrate de importar esto

import java.util.List;

@RestController
@RequestMapping("/api/apoyos-otorgados") // URL para el "apoyo" en sí (monto y fecha)
public class DeportistaApoyoController {

    @Autowired
    private DeportistaApoyoService deportistaApoyoService;

    @GetMapping
    public List<DeportistaApoyo> getAllDeportistaApoyos() {
        return deportistaApoyoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeportistaApoyo> getDeportistaApoyoById(@PathVariable Integer id) {
        return deportistaApoyoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public DeportistaApoyo createDeportistaApoyo(@RequestBody DeportistaApoyo deportistaApoyo) {
        return deportistaApoyoService.save(deportistaApoyo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeportistaApoyo> updateDeportistaApoyo(@PathVariable Integer id, @RequestBody DeportistaApoyo deportistaApoyoDetails) {
        return deportistaApoyoService.findById(id)
                .map(apoyoExistente -> {
                    apoyoExistente.setMonto(deportistaApoyoDetails.getMonto());
                    apoyoExistente.setFechaOtorgamiento(deportistaApoyoDetails.getFechaOtorgamiento());

                    return ResponseEntity.ok(deportistaApoyoService.save(apoyoExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDeportistaApoyo(@PathVariable Integer id) {
        if (deportistaApoyoService.findById(id).isPresent()) {
            deportistaApoyoService.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Endpoint especial para calcular incentivos
    // POST /api/apoyos-otorgados/calcular/5 (donde 5 es el ID del resultado)
    @PostMapping("/calcular/{resultadoId}")
    public ResponseEntity<DeportistaApoyo> calcularIncentivo(@PathVariable Integer resultadoId) {
        try {
            DeportistaApoyo nuevoApoyo = deportistaApoyoService.otorgarIncentivoAutomatico(resultadoId);
            return ResponseEntity.ok(nuevoApoyo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build(); // 400 Si no es 1, 2 o 3 lugar
        }
    }

}