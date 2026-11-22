package cl.sonidovivo.ms_resenas.service;

import cl.sonidovivo.ms_resenas.model.Resena;
import cl.sonidovivo.ms_resenas.repository.ResenaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResenaService {

    private final ResenaRepository resenaRepository;

    public Resena crearResena(Resena resena) {
        resena.setCodigoProducto(resena.getCodigoProducto().trim().toUpperCase());
        resena.setFechaCreacion(LocalDateTime.now());
        return resenaRepository.save(resena);
    }

    public List<Resena> listarPorProducto(String codigoProducto) {
        return resenaRepository.findByCodigoProductoOrderByFechaCreacionDesc(
                codigoProducto.trim().toUpperCase()
        );
    }

    public void eliminarResena(Long id) {
        if (!resenaRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Reseña no encontrada");
        }
        resenaRepository.deleteById(id);
    }
    public List<Resena> listarTodas() {
        return resenaRepository.findAllByOrderByFechaCreacionDesc();
    }
}