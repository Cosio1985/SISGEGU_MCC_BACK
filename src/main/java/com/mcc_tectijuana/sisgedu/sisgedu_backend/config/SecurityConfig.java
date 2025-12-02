package com.mcc_tectijuana.sisgedu.sisgedu_backend.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity // Activa la seguridad web de Spring
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Deshabilitar CSRF
                // Es necesario para que funcionen POST, PUT, DELETE en APIs stateless
                .csrf(csrf -> csrf.disable())

                // 2. Decirle a Spring Security que use la configuración de CORS
                // que ya definimos en nuestra clase WebConfig
                .cors(cors -> {})

                // 3. ¡LA PARTE MÁS IMPORTANTE! Definir las reglas de autorización
                .authorizeHttpRequests(authz -> authz
                        // Le decimos: "Cualquier petición que empiece con '/api/'..."
                        .requestMatchers("/api/**").permitAll() // "...permítela sin autenticación."

                        // (Más adelante, cambiaremos esta regla)

                        // Para cualquier OTRA petición, exige que esté autenticado
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}