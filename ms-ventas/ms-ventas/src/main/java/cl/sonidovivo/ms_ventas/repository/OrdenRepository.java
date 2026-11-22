package cl.sonidovivo.ms_ventas.repository;
import cl.sonidovivo.ms_ventas.model.Orden;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrdenRepository extends JpaRepository<Orden, Long> {
    Optional<Orden> findByNumeroOrden(String numeroOrden);
    List<Orden> findByUsuarioNombreOrderByFechaCreacionDesc(String usuarioNombre);
    List<Orden> findAllByOrderByFechaCreacionDesc();
}