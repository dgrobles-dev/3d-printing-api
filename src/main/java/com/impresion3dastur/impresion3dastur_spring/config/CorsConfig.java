package com.impresion3dastur.impresion3dastur_spring.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Clase de configuración para habilitar CORS (Cross-Origin Resource Sharing).
 * Esto permite que el frontend de Angular (ej. en puerto 4200) acceda a la API de Spring Boot (en puerto 8080).
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        // Aplica la configuración a TODAS las rutas de la API (por ejemplo, /api/clientes, /api/pedidos, etc.)
        registry.addMapping("/**")
                // Define la URL desde donde se permiten las peticiones.
                // Angular por defecto usa el puerto 4200.
                .allowedOrigins("http://localhost:4200")

                // Define qué métodos HTTP están permitidos para las peticiones.
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")

                // Permite todos los encabezados (headers) necesarios.
                .allowedHeaders("*")

                // Permite el envío de credenciales (necesario cuando usemos el JWT).
                .allowCredentials(true);
    }
}
