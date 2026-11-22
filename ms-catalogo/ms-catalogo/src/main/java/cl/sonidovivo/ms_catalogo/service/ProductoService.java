package cl.sonidovivo.ms_catalogo.service;

import cl.sonidovivo.ms_catalogo.model.Producto;
import cl.sonidovivo.ms_catalogo.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto obtenerPorCodigo(String codigo) {
        return productoRepository.findById(codigo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado: " + codigo));
    }

    public Producto crear(Producto producto) {
        String codigoLimpio = producto.getCodigo().trim().toUpperCase();
        if (productoRepository.existsById(codigoLimpio)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ya existe un producto con el código " + codigoLimpio);
        }
        producto.setCodigo(codigoLimpio);
        if (producto.getImagen() == null) {
            producto.setImagen("");
        }
        return productoRepository.save(producto);
    }

    public Producto actualizar(String codigo, Producto datos) {
        Producto existente = obtenerPorCodigo(codigo);
        existente.setCategoria(datos.getCategoria());
        existente.setModelo(datos.getModelo());
        existente.setMarca(datos.getMarca());
        existente.setStock(datos.getStock());
        existente.setPrecio(datos.getPrecio());
        existente.setDescripcion(datos.getDescripcion());
        existente.setImagen(datos.getImagen() != null ? datos.getImagen() : "");
        return productoRepository.save(existente);
    }

    public void eliminar(String codigo) {
        Producto existente = obtenerPorCodigo(codigo);
        productoRepository.delete(existente);
    }

    public Producto descontarStock(String codigo, int cantidad) {
        if (cantidad <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad a descontar debe ser mayor a 0.");
        }
        Producto producto = obtenerPorCodigo(codigo);
        if (producto.getStock() < cantidad) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Stock insuficiente para " + producto.getMarca() + " " + producto.getModelo());
        }
        producto.setStock(producto.getStock() - cantidad);
        return productoRepository.save(producto);
    }
}