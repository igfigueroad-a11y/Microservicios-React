package cl.sonidovivo.ms_contacto.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "solicitudes_contacto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudContacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 20)
    private String ticket;

    @Column(nullable = false, length = 100)
    @NotBlank(message = "El nombre es obligatorio.")
    @Size(min = 3, message = "El nombre debe tener al menos 3 caracteres.")
    private String nombre;

    @Column(nullable = false, length = 120)
    @NotBlank(message = "El correo electrónico es obligatorio.")
    @Email(message = "El formato del correo no es válido.")
    private String email;

    @Column(nullable = false, length = 80)
    @NotBlank(message = "El motivo de consulta es obligatorio.")
    private String tipoConsulta;

    @Column(length = 120)
    private String instrumentoInteres;

    @Column(length = 30)
    private String fechaPrueba;

    @Column(nullable = false, columnDefinition = "TEXT")
    @NotBlank(message = "El mensaje es obligatorio.")
    @Size(min = 10, message = "El mensaje debe tener al menos 10 caracteres.")
    private String mensaje;

    @Column(nullable = false, length = 30)
    private String estado;

    @Column(columnDefinition = "TEXT")
    private String respuestaAdmin;

    private LocalDateTime fechaRespuesta;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion;
}