package cl.sonidovivo.ms_contacto.controller;

import cl.sonidovivo.ms_contacto.model.SolicitudContacto;
import cl.sonidovivo.ms_contacto.service.SolicitudContactoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/contactos")
@RequiredArgsConstructor
@Tag(name = "Contacto y Soporte", description = "Gestión de consultas, luthier y agendamiento de pruebas en sala")
public class SolicitudContactoController {

    private final SolicitudContactoService service;

    @PostMapping
    @Operation(summary = "Enviar consulta o agendar prueba en sala")
    public ResponseEntity<SolicitudContacto> crear(@Valid @RequestBody SolicitudContacto solicitud) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearSolicitud(solicitud));
    }

    @GetMapping
    @Operation(summary = "Listar solicitudes (filtrable por correo del usuario)")
    public ResponseEntity<List<SolicitudContacto>> listar(
            @RequestParam(required = false) String email
    ) {
        if (email != null && !email.isBlank()) {
            return ResponseEntity.ok(service.listarPorEmail(email.trim()));
        }
        return ResponseEntity.ok(service.listarTodas());
    }

    @PatchMapping("/{id}/responder")
    @Operation(summary = "Responder consulta y marcar como respondida")
    public ResponseEntity<SolicitudContacto> responder(
            @PathVariable Long id,
            @RequestBody Map<String, String> body
    ) {
        String respuesta = body.getOrDefault("respuesta", "");
        if (respuesta.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(service.responderSolicitud(id, respuesta));
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Aprobar o desaprobar consulta/reserva con comentario")
    public ResponseEntity<SolicitudContacto> actualizarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, String> body
    ) {
        String estado = body.getOrDefault("estado", "");
        String respuesta = body.getOrDefault("respuesta", "");
        if (estado.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(service.cambiarEstado(id, estado, respuesta));
    }
}