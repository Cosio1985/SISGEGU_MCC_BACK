package com.mcc_tectijuana.sisgedu.sisgedu_backend.controller;

import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Usuario;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // DTO (Data Transfer Object) para recibir los datos del login
    // Lo definimos aquí mismo como clase estática para rápido
    public static class LoginRequest {
        public String username;
        public String password;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        // 1. Buscar usuario en BD
        Optional<Usuario> usuarioOpt = usuarioRepository.findByUsername(loginRequest.username);

        // 2. Validar si existe y si la contraseña coincide
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            if (usuario.getPassword().equals(loginRequest.password)) {

                // 3. ¡Éxito! Preparamos la respuesta
                Map<String, String> response = new HashMap<>();
                response.put("mensaje", "Login exitoso");
                response.put("rol", usuario.getRol());
                response.put("username", usuario.getUsername());
                // En un sistema real, aquí devolverías un JWT Token

                return ResponseEntity.ok(response);
            }
        }

        // 4. Fallo
        return ResponseEntity.status(401).body("Credenciales incorrectas");
    }
}