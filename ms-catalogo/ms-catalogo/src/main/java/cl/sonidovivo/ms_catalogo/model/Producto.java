package cl.sonidovivo.ms_catalogo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Modelo de instrumento o accesorio musical en el catálogo")
public class Producto {

    @Id
    @Column(length = 20, nullable = false, unique = true)
    @NotBlank(message = "El código del producto es obligatorio.")
    @Size(max = 20, message = "El código no puede superar los 20 caracteres.")
    @Schema(description = "Código único del producto", example = "GU005")
    private String codigo;

    @Column(nullable = false, length = 60)
    @NotBlank(message = "La categoría es obligatoria.")
    @Schema(description = "Categoría del instrumento", example = "Guitarras Acústicas")
    private String categoria;

    @Column(nullable = false, length = 100)
    @NotBlank(message = "El modelo es obligatorio.")
    @Schema(description = "Nombre del modelo", example = "FG800")
    private String modelo;

    @Column(nullable = false, length = 60)
    @NotBlank(message = "La marca es obligatoria.")
    @Schema(description = "Fabricante o marca", example = "Yamaha")
    private String marca;

    @Column(nullable = false)
    @NotNull(message = "El stock es obligatorio.")
    @Min(value = 0, message = "El stock no puede ser negativo.")
    @Schema(description = "Unidades disponibles en inventario", example = "6")
    private Integer stock;

    @Column(nullable = false)
    @NotNull(message = "El precio es obligatorio.")
    @Min(value = 0, message = "El precio no puede ser negativo.")
    @Schema(description = "Precio en pesos chilenos (CLP)", example = "219990")
    private Integer precio;

    @Column(nullable = false, length = 500)
    @NotBlank(message = "La descripción es obligatoria.")
    @Schema(description = "Especificaciones principales", example = "Tapa maciza de abeto Sitka, aros y fondo de nato.")
    private String descripcion;

    @Column(length = 255)
    @Schema(description = "Ruta o URL de la imagen", example = "/imagenes/yamaha-f310.webp")
    private String imagen;
}