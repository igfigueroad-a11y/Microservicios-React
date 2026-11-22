package cl.sonidovivo.ms_contacto.repository;


import cl.sonidovivo.ms_contacto.model.SolicitudContacto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitudContactoRepository extends JpaRepository<SolicitudContacto, Long> {
    List<SolicitudContacto> findAllByOrderByFechaCreacionDesc();
    List<SolicitudContacto> findByEmailOrderByFechaCreacionDesc(String email);
}