package cl.udec.gusteau.modelo;

/** Parte de una publicación (composición). No guarda referencia hacia su publicación. */
public class ItemAlimento {

    private final String tipoAlimento;
    private final double cantidad;
    private final String unidad;

    public ItemAlimento(String tipo, double cantidad, String unidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0 (flujo 3a).");
        }
        this.tipoAlimento = tipo;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }

    /** El ítem se describe a sí mismo; la solicitud no lee sus atributos (diagrama 2). */
    public String descripcion() {
        String numero = (cantidad == Math.floor(cantidad))
                ? String.valueOf((long) cantidad)
                : String.valueOf(cantidad);
        return tipoAlimento + ": " + numero + " " + unidad;
    }
}
