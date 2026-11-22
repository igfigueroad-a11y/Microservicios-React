package cl.sonidovivo.ms_resenas.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "resenas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Resena {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    @NotBlank(message = "El código del producto es obligatorio.")
    private String codigoProducto;

    @Column(nullable = false, length = 80)
    @NotBlank(message = "El nombre del autor es obligatorio.")
    @Size(min = 2, message = "El nombre debe tener al menos 2 caracteres.")
    private String autorNombre;

    @Column(nullable = false)
    @NotNull(message = "La calificación es obligatoria.")
    @Min(value = 1, message = "La calificación mínima es 1 estrella.")
    @Max(value = 5, message = "La calificación máxima es 5 estrellas.")
    private Integer puntuacion;

    @Column(nullable = false, columnDefinition = "TEXT")
    @NotBlank(message = "El comentario es obligatorio.")
    @Size(min = 5, max = 600, message = "El comentario debe tener entre 5 y 600 caracteres.")
    private String comentario;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion;
}