package cl.sonidovivo.ms_ventas.controller;


import cl.sonidovivo.ms_ventas.model.Orden;
import cl.sonidovivo.ms_ventas.service.OrdenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/ordenes")
@RequiredArgsConstructor
@Tag(name = "Ventas y Pedidos", description = "Registro de compras, despacho Starken/Retiro y detalle de órdenes")
public class OrdenController {

    private final OrdenService ordenService;

    @PostMapping
    @Operation(summary = "Crear nueva orden de compra", description = "Registra la venta en MySQL y descuenta el stock en ms-catalogo.")
    public ResponseEntity<Orden> crearOrden(@Valid @RequestBody Orden orden) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ordenService.registrarVenta(orden));
    }

    @GetMapping("/usuario/{usuarioNombre}")
    @Operation(summary = "Historial de pedidos por usuario", description = "Obtiene todas las compras realizadas por un cliente.")
    public ResponseEntity<List<Orden>> listarPorUsuario(@PathVariable String usuarioNombre) {
        return ResponseEntity.ok(ordenService.listarPorUsuario(usuarioNombre));
    }

    @GetMapping("/{numeroOrden}")
    @Operation(summary = "Detalle de una orden", description = "Busca una compra específica por su código SV-XXXXXX.")
    public ResponseEntity<Orden> obtenerOrden(@PathVariable String numeroOrden) {
        return ResponseEntity.ok(ordenService.obtenerPorNumero(numeroOrden));
    }

    @GetMapping
    @Operation(summary = "Listar todas las ventas", description = "Obtiene todas las órdenes registradas en la tienda.")
    public ResponseEntity<List<Orden>> listarTodas() {
        return ResponseEntity.ok(ordenService.listarTodas());
    }
}