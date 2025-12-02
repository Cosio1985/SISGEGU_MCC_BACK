package com.mcc_tectijuana.sisgedu.sisgedu_backend.controller;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Resultados;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.service.ResultadosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/resultados")
public class ResultadosController {

    @Autowired
    private ResultadosService resultadosService;

    @GetMapping
    public List<Resultados> getAllResultados() {
        return resultadosService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resultados> getResultadosById(@PathVariable Integer id) {
        return resultadosService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Resultados createResultados(@RequestBody Resultados resultados) {
        return resultadosService.save(resultados);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Resultados> updateResultados(@PathVariable Integer id, @RequestBody Resultados resultadosDetails) {
        return resultadosService.findById(id)
                .map(resultadosExistente -> {
                    resultadosExistente.setPosicion(resultadosDetails.getPosicion());
                    resultadosExistente.setMarcaRecord(resultadosDetails.getMarcaRecord());
                    resultadosExistente.setFechaResultado(resultadosDetails.getFechaResultado());
                    // Actualizamos las relaciones (FKs)
                    resultadosExistente.setDeportista(resultadosDetails.getDeportista());
                    resultadosExistente.setCompetencia(resultadosDetails.getCompetencia());

                    return ResponseEntity.ok(resultadosService.save(resultadosExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResultados(@PathVariable Integer id) {
        if (resultadosService.findById(id).isPresent()) {
            resultadosService.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}