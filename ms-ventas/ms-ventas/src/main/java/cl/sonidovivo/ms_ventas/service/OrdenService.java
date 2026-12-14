package cl.sonidovivo.ms_ventas.service;

import cl.sonidovivo.ms_ventas.model.DetalleOrden;
import cl.sonidovivo.ms_ventas.model.Orden;
import cl.sonidovivo.ms_ventas.repository.OrdenRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class OrdenService {

    private final OrdenRepository ordenRepository;
    private final RestTemplate restTemplate = new RestTemplate(new JdkClientHttpRequestFactory());

    @Value("${CATALOGO_URL:http://localhost:8082/api/productos}")
    private String catalogoUrl;

    @Transactional
    public Orden registrarVenta(Orden orden) {
        for (DetalleOrden item : orden.getItems()) {
            try {
                String url = catalogoUrl + "/" + item.getCodigoProducto()
                        + "/descontar-stock?cantidad=" + item.getCantidad();
                restTemplate.patchForObject(url, null, Object.class);
            } catch (HttpClientErrorException e) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Stock insuficiente o producto no disponible: " + item.getMarca() + " " + item.getModelo()
                );
            } catch (Exception e) {
                System.err.println("Error comunicando con ms-catalogo: " + e.getMessage());
                throw new ResponseStatusException(
                        HttpStatus.SERVICE_UNAVAILABLE,
                        "No se pudo verificar el stock con ms-catalogo (puerto 8082)."
                );
            }

            item.setOrden(orden);
            item.setSubtotal(item.getPrecioUnitario() * item.getCantidad());
        }

        int randomNum = ThreadLocalRandom.current().nextInt(100000, 999999);
        orden.setNumeroOrden("SV-" + randomNum);
        orden.setFechaCreacion(LocalDateTime.now());
        orden.setEstado("PAGADO");

        return ordenRepository.save(orden);
    }

    public List<Orden> listarPorUsuario(String usuarioNombre) {
        return ordenRepository.findByUsuarioNombreOrderByFechaCreacionDesc(usuarioNombre);
    }

    public Orden obtenerPorNumero(String numeroOrden) {
        return ordenRepository.findByNumeroOrden(numeroOrden)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Orden no encontrada: " + numeroOrden
                ));
    }

    public List<Orden> listarTodas() {
        return ordenRepository.findAllByOrderByFechaCreacionDesc();
    }
}