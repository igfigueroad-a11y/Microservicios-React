package cl.sonidovivo.ms_resenas.controller;

import cl.sonidovivo.ms_resenas.model.Resena;
import cl.sonidovivo.ms_resenas.service.ResenaService;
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
@RequestMapping("/api/resenas")
@RequiredArgsConstructor
@Tag(name = "Reseñas de Instrumentos", description = "Calificaciones de 1 a 5 estrellas y comentarios por producto")
public class ResenaController {

    private final ResenaService resenaService;

    @PostMapping
    @Operation(summary = "Publicar reseña para un instrumento")
    public ResponseEntity<Resena> crear(@Valid @RequestBody Resena resena) {
        return ResponseEntity.status(HttpStatus.CREATED).body(resenaService.crearResena(resena));
    }

    @GetMapping("/producto/{codigoProducto}")
    @Operation(summary = "Listar reseñas de un instrumento")
    public ResponseEntity<List<Resena>> listarPorProducto(@PathVariable String codigoProducto) {
        return ResponseEntity.ok(resenaService.listarPorProducto(codigoProducto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar reseña por ID")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        resenaService.eliminarResena(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping
    @Operation(summary = "Listar todas las reseñas de la tienda (Admin)")
    public ResponseEntity<List<Resena>> listarTodas() {
        return ResponseEntity.ok(resenaService.listarTodas());
    }
}