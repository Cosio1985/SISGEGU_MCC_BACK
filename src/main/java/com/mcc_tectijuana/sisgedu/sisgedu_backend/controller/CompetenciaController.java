package com.mcc_tectijuana.sisgedu.sisgedu_backend.controller;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Competencia;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.service.CompetenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/competencias")
public class CompetenciaController {

    @Autowired
    private CompetenciaService competenciaService;

    @GetMapping
    public List<Competencia> getAllCompetencias() {
        return competenciaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Competencia> getCompetenciaById(@PathVariable Integer id) {
        return competenciaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Competencia createCompetencia(@RequestBody Competencia competencia) {
        return competenciaService.save(competencia);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Competencia> updateCompetencia(@PathVariable Integer id, @RequestBody Competencia competenciaDetails) {
        return competenciaService.findById(id)
                .map(competenciaExistente -> {
                    competenciaExistente.setDescripcion(competenciaDetails.getDescripcion());
                    competenciaExistente.setTipo(competenciaDetails.getTipo());
                    competenciaExistente.setLugar(competenciaDetails.getLugar());
                    competenciaExistente.setFecha(competenciaDetails.getFecha());

                    return ResponseEntity.ok(competenciaService.save(competenciaExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompetencia(@PathVariable Integer id) {
        if (competenciaService.findById(id).isPresent()) {
            competenciaService.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}