package cl.udec.gusteau.modelo;

import java.time.LocalDateTime;

/**
 * Excedente publicado por un donante. En esta entrega aparece solo para completar la
 * generalización de Publicacion; sus asociaciones se agregarán al diseñar sus casos de uso.
 */
public class OfertaExcedente extends Publicacion {

    private final LocalDateTime tiempoLimite;

    public OfertaExcedente(LocalDateTime tiempoLimite) {
        super(LocalDateTime.now());
        this.tiempoLimite = tiempoLimite;
    }
}
