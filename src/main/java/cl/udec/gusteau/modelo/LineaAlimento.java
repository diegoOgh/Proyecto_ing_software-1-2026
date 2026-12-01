package cl.udec.gusteau.modelo;

/**
 * «dataType» que transporta los datos de un alimento ingresado por el donatario
 * (pasos 3-4 de CU-03) hasta que la solicitud crea su ItemAlimento.
 */
public record LineaAlimento(String tipo, double cantidad, String unidad) {
}
