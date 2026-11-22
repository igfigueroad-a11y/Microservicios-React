package cl.sonidovivo.ms_ventas.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "detalle_orden")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetalleOrden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    @NotBlank(message = "El código del producto es obligatorio.")
    private String codigoProducto;

    @Column(nullable = false, length = 60)
    @NotBlank
    private String marca;

    @Column(nullable = false, length = 100)
    @NotBlank
    private String modelo;

    @Column(length = 255)
    private String imagen;

    @Column(nullable = false)
    @NotNull
    @Min(value = 1, message = "La cantidad mínima es 1.")
    private Integer cantidad;

    @Column(nullable = false)
    @NotNull
    private Integer precioUnitario;

    @Column(nullable = false)
    @NotNull
    private Integer subtotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "orden_id", nullable = false)
    @JsonBackReference
    private Orden orden;
}