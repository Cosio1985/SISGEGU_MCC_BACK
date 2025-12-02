package com.mcc_tectijuana.sisgedu.sisgedu_backend.controller;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Institucion;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.service.InstitucionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/instituciones")
public class InstitucionController {

    @Autowired
    private InstitucionService institucionService;

    @GetMapping
    public List<Institucion> getAllInstituciones() {
        return institucionService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Institucion> getInstitucionById(@PathVariable Integer id) {
        return institucionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Institucion createInstitucion(@RequestBody Institucion institucion) {
        return institucionService.save(institucion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Institucion> updateInstitucion(@PathVariable Integer id, @RequestBody Institucion institucionDetails) {
        return institucionService.findById(id)
                .map(institucionExistente -> {
                    // Actualizamos todos los campos
                    institucionExistente.setNomInstituto(institucionDetails.getNomInstituto());
                    institucionExistente.setTelefono(institucionDetails.getTelefono());
                    institucionExistente.setEmail(institucionDetails.getEmail());
                    institucionExistente.setCalle(institucionDetails.getCalle());
                    institucionExistente.setNumero(institucionDetails.getNumero());
                    institucionExistente.setColonia(institucionDetails.getColonia());
                    institucionExistente.setCp(institucionDetails.getCp());
                    institucionExistente.setCiudad(institucionDetails.getCiudad());

                    return ResponseEntity.ok(institucionService.save(institucionExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstitucion(@PathVariable Integer id) {
        if (institucionService.findById(id).isPresent()) {
            institucionService.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}