package com.rideLuxury.luxuryCars.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // 🔹 Spécifie les origines autorisées (React, Ngrok, etc.)
        configuration.setAllowedOrigins(List.of(
                "http://localhost:5173/" // ton app React locale
//                "https://c37d-105-74-65-13.ngrok-free.app" // ton URL publique ngrok
        ));

        // 🔹 Méthodes HTTP autorisées
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));

        // 🔹 Autoriser tous les headers
        configuration.setAllowedHeaders(List.of("*"));

        // 🔹 Exposer certains headers au frontend
        configuration.setExposedHeaders(List.of("Authorization", "Content-Type"));

        // 🔹 Autoriser les cookies / credentials
        configuration.setAllowCredentials(true);

        // 🔹 Appliquer la configuration à toutes les routes
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }
}