package cl.sonidovivo.ms_catalogo.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "API Microservicio de Catálogo - Sonido Vivo",
        version = "1.0.0",
        description = "Administración de inventario, precios y categorías de instrumentos musicales."
    ),
    servers = {
        @Server(url = "http://localhost:8082", description = "Servidor Directo (ms-catalogo)"),
        @Server(url = "http://localhost:8080", description = "A través de API Gateway")
    }
)
public class OpenApiConfig {
}