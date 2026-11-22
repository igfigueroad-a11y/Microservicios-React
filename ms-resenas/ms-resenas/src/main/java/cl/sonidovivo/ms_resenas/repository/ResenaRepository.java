package cl.sonidovivo.ms_resenas.repository;

import cl.sonidovivo.ms_resenas.model.Resena;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResenaRepository extends JpaRepository<Resena, Long> {
    List<Resena> findByCodigoProductoOrderByFechaCreacionDesc(String codigoProducto);
    List<Resena> findAllByOrderByFechaCreacionDesc();
}