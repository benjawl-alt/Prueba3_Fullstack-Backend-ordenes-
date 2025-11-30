package com.example.miapp; // Asegúrate de que el paquete coincida

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // Indica que esta clase contiene configuración
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // Permite la comunicación desde tu frontend (puerto 5173) a cualquier endpoint (/**)
        registry.addMapping("/**") 
                .allowedOrigins("http://localhost:5173", "http://127.0.0.1:5173") // Orígenes permitidos
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Métodos HTTP permitidos
                .allowedHeaders("*") // Permite todas las cabeceras
                .allowCredentials(true); // Permite credenciales (si usas autenticación)
    }
}