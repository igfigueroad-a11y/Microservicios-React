package cl.sonidovivo.ms_contacto.service;

import cl.sonidovivo.ms_contacto.model.SolicitudContacto;
import cl.sonidovivo.ms_contacto.repository.SolicitudContactoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class SolicitudContactoService {

    private final SolicitudContactoRepository repository;

    public SolicitudContacto crearSolicitud(SolicitudContacto solicitud) {
        int randomNum = ThreadLocalRandom.current().nextInt(10000, 99999);
        solicitud.setTicket("TK-" + randomNum);
        solicitud.setEstado("PENDIENTE");
        solicitud.setFechaCreacion(LocalDateTime.now());
        return repository.save(solicitud);
    }

    public List<SolicitudContacto> listarTodas() {
        return repository.findAllByOrderByFechaCreacionDesc();
    }

    public List<SolicitudContacto> listarPorEmail(String email) {
        return repository.findByEmailOrderByFechaCreacionDesc(email);
    }

    public SolicitudContacto responderSolicitud(Long id, String respuestaAdmin) {
        SolicitudContacto existente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket no encontrado"));
        existente.setRespuestaAdmin(respuestaAdmin.trim());
        existente.setEstado("RESPONDIDA");
        existente.setFechaRespuesta(LocalDateTime.now());
        return repository.save(existente);
    }

    public SolicitudContacto cambiarEstado(Long id, String estado, String respuestaAdmin) {
        SolicitudContacto existente = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket no encontrado"));

        String estadoNormalizado = estado.trim().toUpperCase();
        if (!estadoNormalizado.equals("APROBADA") && !estadoNormalizado.equals("DESAPROBADA") && !estadoNormalizado.equals("RESPONDIDA")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Estado inválido. Use APROBADA o DESAPROBADA.");
        }

        existente.setEstado(estadoNormalizado);
        if (respuestaAdmin != null && !respuestaAdmin.isBlank()) {
            existente.setRespuestaAdmin(respuestaAdmin.trim());
        }
        existente.setFechaRespuesta(LocalDateTime.now());
        return repository.save(existente);
    }
}