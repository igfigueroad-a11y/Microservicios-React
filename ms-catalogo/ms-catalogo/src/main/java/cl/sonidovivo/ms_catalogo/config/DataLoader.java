package cl.sonidovivo.ms_catalogo.config;

import cl.sonidovivo.ms_catalogo.model.Producto;
import cl.sonidovivo.ms_catalogo.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final ProductoRepository productoRepository;

    @Override
    public void run(String... args) {
        if (productoRepository.count() == 0) {
            List<Producto> iniciales = List.of(
                new Producto("GU001", "Guitarras Acústicas", "F310", "Yamaha", 8, 129990, "Tapa de abeto, aros y fondo de meranti. Ideal para iniciantes.", "/imagenes/yamaha-f310.webp"),
                new Producto("GU002", "Guitarras Acústicas", "CD-60S", "Fender", 5, 189990, "Tapa de abeto macizo, brazo de caoba. Sonido cálido.", "/imagenes/images.jpg"),
                new Producto("GU003", "Guitarras Acústicas", "C40", "Yamaha", 10, 89990, "Nailon, tapa de abeto. Ideal para estudio y flamenco.", "/imagenes/69963201350749-300x300.webp"),
                new Producto("GU004", "Guitarras Acústicas", "GN20CE", "Takamine", 3, 349990, "Pickup integrado, afinador incorporado.", "/imagenes/TAKAMINE-GN20CE-GUITARRA-ELECTROACUSTICA-scaled-1.webp"),
                new Producto("GE001", "Guitarras Eléctricas", "Affinity Strat", "Squier", 5, 249990, "Cuerpo de álamo, mástil de arce, pastillas SSS.", "/imagenes/squier.jpg"),
                new Producto("GE002", "Guitarras Eléctricas", "Les Paul Std", "Epiphone", 4, 329990, "Cuerpo caoba, tapa arce, pastillas humbucker.", "/imagenes/epiphone.jpg"),
                new Producto("GE003", "Guitarras Eléctricas", "SG Standard", "Epiphone", 3, 319990, "Cuerpo caoba, mástil caoba, 2 humbuckers.", "/imagenes/719.webp"),
                new Producto("BA001", "Bajos Eléctricos", "Affinity PJ", "Squier", 5, 299990, "Pickup PJ, cuerpo álamo, mástil arce.", "/imagenes/squier pj affinity.jpg"),
                new Producto("BA002", "Bajos Eléctricos", "Player Jazz", "Fender", 2, 699990, "Alder body, 2 Alnico V Jazz single-coil.", "/imagenes/playjazz.jpg"),
                new Producto("BT002", "Baterías", "TD-02KV", "Roland", 2, 799990, "Módulo TD-02, 8 pads de goma, pedal hi-hat.", "/imagenes/baterias roland.webp"),
                new Producto("TE001", "Teclados y Pianos", "PSR-E373", "Yamaha", 4, 249990, "61 teclas sensibles al tacto, 622 voces.", "/imagenes/piano yamaha.jpg"),
                new Producto("TE002", "Teclados y Pianos", "P-45", "Yamaha", 2, 499990, "88 teclas pesadas, 10 voces, pedal sustain incluido.", "/imagenes/piano digital yamaha.webp"),
                new Producto("AM001", "Amplificadores", "Frontman 15G", "Fender", 5, 99990, "15W, distorsión incorporada, entrada auxiliar.", "/imagenes/amplificador.avif"),
                new Producto("AM002", "Amplificadores", "MG40GFX", "Marshall", 3, 299990, "40W, 4 canales, efectos digitales integrados.", "/imagenes/marshal amplificador.jpg"),
                new Producto("MI001", "Micrófonos", "SM58", "Shure", 8, 149990, "Estándar industria para voz en vivo.", "/imagenes/microfono sure.jpg"),
                new Producto("MI002", "Micrófonos", "AT2020", "Audio-Technica", 4, 199990, "Cardioide, XLR, ideal para grabación en estudio.", "/imagenes/microfono condensador.jpg"),
                new Producto("PE001", "Pedales de Efectos", "DS-1", "Boss", 7, 79990, "Clásico pedal de distorsión, 3 controles.", "/imagenes/pedal distorsion.jpg"),
                new Producto("AC001", "Accesorios", "Super Slinky", "Ernie Ball", 25, 8990, "Juego 6 cuerdas, calibre ligero.", "/imagenes/cuerdas.jpg")
            );
            productoRepository.saveAll(iniciales);
            System.out.println(">>> 18 productos iniciales cargados en XAMPP (sonidovivo_catalogo)");
        }
    }
}