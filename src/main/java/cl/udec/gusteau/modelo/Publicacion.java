package cl.udec.gusteau.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Publicación abstracta; generalización {disjunto, completo} de Solicitud y OfertaExcedente.
 * Compone sus ítems (1 a 1..*): solo ella los crea y los conoce (navegación unidireccional).
 */
public abstract class Publicacion {

    protected LocalDateTime fechaPublicacion;
    protected EstadoPublicacion estado;
    private final List<ItemAlimento> items = new ArrayList<>();

    protected Publicacion(LocalDateTime fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
        this.estado = EstadoPublicacion.BORRADOR;
    }

    /** Pasos 3-4 de CU-03. La parte se crea solo dentro del todo (composición). */
    public void agregarItem(String tipo, double cantidad, String unidad) {
        ItemAlimento i = new ItemAlimento(tipo, cantidad, unidad); // «create» ItemAlimento(tipo, cantidad, unidad)
        items.add(i);                                              // agregar(i)
    }

    /** Paso 11 de CU-03. Flujo 10a: no se publica sin ítems. */
    public void publicar() {
        if (items.isEmpty()) {
            throw new IllegalStateException("La publicación debe tener al menos un alimento (flujo 10a).");
        }
        estado = EstadoPublicacion.DISPONIBLE;
    }

    public EstadoPublicacion getEstado() {
        return estado;
    }

    public List<ItemAlimento> getItems() {
        return Collections.unmodifiableList(items);
    }
}
