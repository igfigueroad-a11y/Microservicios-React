package cl.sonidovivo.ms_ventas.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ordenes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Orden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 20)
    private String numeroOrden;

    @Column(nullable = false, length = 50)
    @NotBlank(message = "El usuario que compra es obligatorio.")
    private String usuarioNombre;

    @Column(nullable = false, length = 100)
    @NotBlank(message = "El nombre del cliente es obligatorio.")
    private String clienteNombre;

    @Column(nullable = false, length = 120)
    @NotBlank(message = "El correo electrónico es obligatorio.")
    private String clienteCorreo;

    // "RETIRO_TIENDA" o "ENVIO_STARKEN"
    @Column(nullable = false, length = 30)
    @NotBlank(message = "El tipo de entrega es obligatorio.")
    private String tipoEntrega;

    @Column(length = 120)
    private String sucursalRetiro;

    @Column(length = 80)
    private String regionEnvio;

    @Column(length = 80)
    private String comunaEnvio;

    @Column(length = 180)
    private String direccionEnvio;

    @Column(nullable = false, length = 60)
    private String tiempoEstimado;

    @Column(nullable = false, length = 50)
    private String cuotas;

    @Column(nullable = false)
    @NotNull
    private Integer subtotal;

    @Column(nullable = false)
    @NotNull
    private Integer costoEnvio;

    @Column(nullable = false)
    @NotNull
    private Integer total;

    @Column(nullable = false, length = 30)
    private String estado;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion;

    @OneToMany(mappedBy = "orden", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    @NotEmpty(message = "La orden debe contener al menos un producto.")
    private List<DetalleOrden> items = new ArrayList<>();
}