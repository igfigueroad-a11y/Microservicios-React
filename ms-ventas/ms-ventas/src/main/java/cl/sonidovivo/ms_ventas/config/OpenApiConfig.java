package cl.sonidovivo.ms_ventas.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "API Microservicio de Ventas - Sonido Vivo",
        version = "1.0.0",
        description = "Procesamiento de órdenes de compra, cálculo de despacho y consulta de pedidos."
    ),
    servers = {
        @Server(url = "http://localhost:8083", description = "Servidor Directo (ms-ventas)"),
        @Server(url = "http://localhost:8080", description = "A través de API Gateway")
    }
)
public class OpenApiConfig {
}