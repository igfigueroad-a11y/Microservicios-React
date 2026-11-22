package cl.sonidovivo.ms_resenas.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "API Microservicio de Reseñas - Sonido Vivo",
        version = "1.0.0",
        description = "Calificaciones y opiniones de músicos sobre los instrumentos de Sonido Vivo."
    ),
    servers = {
        @Server(url = "http://localhost:8085", description = "Servidor Directo (ms-resenas)"),
        @Server(url = "http://localhost:8080", description = "A través de API Gateway")
    }
)
public class OpenApiConfig {
}