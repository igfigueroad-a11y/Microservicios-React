package cl.sonidovivo.ms_contacto.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "API Microservicio de Contacto y Soporte - Sonido Vivo",
        version = "1.0.0",
        description = "Recepción de consultas, servicio técnico de luthier y agendamiento de pruebas en sala."
    ),
    servers = {
        @Server(url = "http://localhost:8084", description = "Servidor Directo (ms-contacto)"),
        @Server(url = "http://localhost:8080", description = "A través de API Gateway")
    }
)
public class OpenApiConfig {
}