package proyecto.MantenimientoUrbano_Backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 🌐 Configuración global de CORS.
 *
 * Permite solicitudes desde los frontends locales y de producción
 * hacia el backend. Además, habilita envío de credenciales (cookies o tokens).
 */
@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // Aplica CORS a todos los endpoints
                        .allowedOrigins(
                                // 🔹 Frontend local
                                "http://localhost:3000",
                                "http://localhost:5173",
                                // 🔹 Frontend en producción (Render)
                                "https://mantenimiento-urbano.onrender.com"
                        )
                        // Métodos HTTP permitidos
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
                        // Headers que el frontend puede enviar
                        .allowedHeaders("*")
                        // Headers que el backend puede exponer al frontend
                        .exposedHeaders("Authorization", "Content-Type")
                        // 🔒 Permite enviar cookies o encabezados Authorization
                        .allowCredentials(true);
            }
        };
    }
}
