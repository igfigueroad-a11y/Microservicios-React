package cl.sonidovivo.ms_catalogo.controller;

import cl.sonidovivo.ms_catalogo.model.Producto;
import cl.sonidovivo.ms_catalogo.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@Tag(name = "Catálogo e Inventario", description = "Gestión de instrumentos musicales, precios y stock")
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    @Operation(summary = "Listar todos los productos", description = "Obtiene el catálogo completo desde MySQL.")
    @ApiResponse(responseCode = "200", description = "Catálogo obtenido correctamente")
    public ResponseEntity<List<Producto>> listarProductos() {
        return ResponseEntity.ok(productoService.listarTodos());
    }

    @GetMapping("/{codigo}")
    @Operation(summary = "Buscar producto por código", description = "Retorna el detalle de un instrumento específico.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Producto encontrado"),
        @ApiResponse(responseCode = "404", description = "Código de producto no existe")
    })
    public ResponseEntity<Producto> obtenerProducto(
            @Parameter(description = "Código del instrumento", example = "GU001") @PathVariable String codigo) {
        return ResponseEntity.ok(productoService.obtenerPorCodigo(codigo));
    }

    @PostMapping
    @Operation(summary = "Crear nuevo producto", description = "Agrega un instrumento al catálogo (Panel Admin).")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Producto creado correctamente"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos o código duplicado")
    })
    public ResponseEntity<Producto> crearProducto(@Valid @RequestBody Producto producto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.crear(producto));
    }

    @PutMapping("/{codigo}")
    @Operation(summary = "Actualizar producto existente", description = "Modifica datos, precio o stock de un producto.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Producto actualizado"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<Producto> actualizarProducto(
            @Parameter(description = "Código del producto a editar", example = "GU001") @PathVariable String codigo,
            @Valid @RequestBody Producto producto) {
        return ResponseEntity.ok(productoService.actualizar(codigo, producto));
    }

    @DeleteMapping("/{codigo}")
    @Operation(summary = "Eliminar producto", description = "Elimina un instrumento del catálogo por su código.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Producto eliminado"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<Void> eliminarProducto(
            @Parameter(description = "Código del producto a eliminar", example = "AC001") @PathVariable String codigo) {
        productoService.eliminar(codigo);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{codigo}/descontar-stock")
    @Operation(summary = "Descontar stock tras una venta", description = "Resta unidades disponibles cuando se confirma una compra.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Stock actualizado"),
        @ApiResponse(responseCode = "400", description = "Stock insuficiente o cantidad inválida"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public ResponseEntity<Producto> descontarStock(
            @Parameter(description = "Código del producto", example = "GU001") @PathVariable String codigo,
            @Parameter(description = "Cantidad comprada", example = "1") @RequestParam int cantidad) {
        return ResponseEntity.ok(productoService.descontarStock(codigo, cantidad));
    }
}