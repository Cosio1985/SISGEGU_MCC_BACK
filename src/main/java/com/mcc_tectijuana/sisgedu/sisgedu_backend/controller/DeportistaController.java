package com.mcc_tectijuana.sisgedu.sisgedu_backend.controller;


import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Deportista;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.service.DeportistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController // Le dice a Spring que esta clase es un controlador de API REST
@RequestMapping("/api/deportistas") // La URL base para todos los métodos de esta clase
public class DeportistaController {

    @Autowired
    private DeportistaService deportistaService;

    // Endpoint para GET /api/deportistas
    @GetMapping
    public List<Deportista> getAllDeportistas() {
        // Llama al Service, que llama al Repository, que obtiene de la BD
        return deportistaService.findAll();
    }

    // Endpoint para GET /api/deportistas/1 (por ejemplo)
    @GetMapping("/{id}")
    public ResponseEntity<Deportista> getDeportistaById(@PathVariable Integer id) {
        return deportistaService.findById(id)
                .map(ResponseEntity::ok) // Si lo encuentra, responde 200 OK
                .orElse(ResponseEntity.notFound().build()); // Si no, responde 404 Not Found
    }

    // Endpoint para POST /api/deportistas
    @PostMapping
    public Deportista createDeportista(@RequestBody Deportista deportista) {
        // @RequestBody convierte el JSON que envía Angular en un objeto Deportista
        return deportistaService.save(deportista);
    }

    // Endpoint para PUT /api/deportistas/1
    @PutMapping("/{id}")
    public ResponseEntity<Deportista> updateDeportista(@PathVariable Integer id, @RequestBody Deportista deportistaDetails) {
        // Aquí faltaría la lógica de validación (asegurarse que el 'id' existe)
        // Pero para un CRUD simple, 'save' funciona como "guardar o actualizar"

        // Versión simple:
        // deportistaDetails.setId(id); // Asegura que se actualiza el ID correcto
        // return ResponseEntity.ok(deportistaService.save(deportistaDetails));

        // Versión más robusta (Recomendada):
        return deportistaService.findById(id)
                .map(deportistaExistente -> {
                    deportistaExistente.setNombre(deportistaDetails.getNombre());
                    deportistaExistente.setApellidoPaterno(deportistaDetails.getApellidoPaterno());
                    deportistaExistente.setApellidoMaterno(deportistaDetails.getApellidoMaterno()); // <-- Faltaba esta línea
                    deportistaExistente.setEmail(deportistaDetails.getEmail());
                    deportistaExistente.setInstitucion(deportistaDetails.getInstitucion());
                    return ResponseEntity.ok(deportistaService.save(deportistaExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint para DELETE /api/deportistas/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDeportista(@PathVariable Integer id) {
        if (deportistaService.findById(id).isPresent()) {
            deportistaService.deleteById(id);
            return ResponseEntity.ok().build(); // Responde 200 OK
        } else {
            return ResponseEntity.notFound().build(); // Responde 404 Not Found
        }
    }
}