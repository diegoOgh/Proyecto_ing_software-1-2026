package cl.udec.gusteau.modelo;

/**
 * Organización que dona excedentes. En esta entrega aparece solo para completar la
 * generalización; sus asociaciones se agregarán al diseñar sus casos de uso.
 */
public class Donante extends Organizacion {

    private final boolean puedeTrasladar;

    public Donante(String nombre, String direccion, String comuna, String telefono,
                   boolean puedeTrasladar) {
        super(nombre, direccion, comuna, telefono);
        this.puedeTrasladar = puedeTrasladar;
    }
}
