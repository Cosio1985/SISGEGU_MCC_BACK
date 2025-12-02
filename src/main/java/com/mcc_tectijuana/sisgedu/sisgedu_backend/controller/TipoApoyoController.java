package com.mcc_tectijuana.sisgedu.sisgedu_backend.controller;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.TipoApoyo;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.service.TipoApoyoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/tipos-apoyo") // Una URL más limpia para "Tipos de Apoyo"
public class TipoApoyoController {

    @Autowired
    private TipoApoyoService tipoApoyoService;

    @GetMapping
    public List<TipoApoyo> getAllTiposApoyo() {
        return tipoApoyoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoApoyo> getTipoApoyoById(@PathVariable Integer id) {
        return tipoApoyoService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public TipoApoyo createTipoApoyo(@RequestBody TipoApoyo tipoApoyo) {
        return tipoApoyoService.save(tipoApoyo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoApoyo> updateTipoApoyo(@PathVariable Integer id, @RequestBody TipoApoyo tipoApoyoDetails) {
        return tipoApoyoService.findById(id)
                .map(tipoApoyoExistente -> {
                    tipoApoyoExistente.setNombre(tipoApoyoDetails.getNombre());
                    tipoApoyoExistente.setDescripcion(tipoApoyoDetails.getDescripcion());
                    // Actualizamos las relaciones (FKs)
                    tipoApoyoExistente.setDeportista(tipoApoyoDetails.getDeportista());
                    tipoApoyoExistente.setDeportistaApoyo(tipoApoyoDetails.getDeportistaApoyo());

                    return ResponseEntity.ok(tipoApoyoService.save(tipoApoyoExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTipoApoyo(@PathVariable Integer id) {
        if (tipoApoyoService.findById(id).isPresent()) {
            tipoApoyoService.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}