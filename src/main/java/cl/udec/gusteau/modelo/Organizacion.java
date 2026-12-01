package cl.udec.gusteau.modelo;

/** Organización registrada en el sistema; generalización {disjunto, completo} de Donante y Donatario. */
public abstract class Organizacion {

    private final String nombre;
    private final String direccion;
    private final String comuna;
    private final String telefono;

    protected Organizacion(String nombre, String direccion, String comuna, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.comuna = comuna;
        this.telefono = telefono;
    }

    /**
     * Datos visibles para cualquier usuario. Por RNF-06 no incluye el teléfono ni la
     * dirección exacta, que solo ve la contraparte de una entrega confirmada.
     */
    public String datosPublicos() {
        return nombre + " (" + comuna + ")";
    }

    public String getComuna() {
        return comuna;
    }
}
