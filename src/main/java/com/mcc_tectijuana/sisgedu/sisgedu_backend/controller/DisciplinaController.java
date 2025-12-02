package com.mcc_tectijuana.sisgedu.sisgedu_backend.controller;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Disciplina;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.service.DisciplinaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/disciplinas")
public class DisciplinaController {

    @Autowired
    private DisciplinaService disciplinaService;

    @GetMapping
    public List<Disciplina> getAllDisciplinas() {
        return disciplinaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Disciplina> getDisciplinaById(@PathVariable Integer id) {
        return disciplinaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Disciplina createDisciplina(@RequestBody Disciplina disciplina) {
        return disciplinaService.save(disciplina);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Disciplina> updateDisciplina(@PathVariable Integer id, @RequestBody Disciplina disciplinaDetails) {
        return disciplinaService.findById(id)
                .map(disciplinaExistente -> {
                    disciplinaExistente.setNombre(disciplinaDetails.getNombre());
                    disciplinaExistente.setCategoria(disciplinaDetails.getCategoria());
                    disciplinaExistente.setRama(disciplinaDetails.getRama());

                    return ResponseEntity.ok(disciplinaService.save(disciplinaExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDisciplina(@PathVariable Integer id) {
        if (disciplinaService.findById(id).isPresent()) {
            disciplinaService.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}