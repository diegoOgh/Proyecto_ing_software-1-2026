package cl.udec.gusteau.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Solicitud de alimentos publicada por un donatario (CU-03, CU-06). */
public class Solicitud extends Publicacion {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private final ModalidadEntrega modalidadEntrega;
    private final String observacion;
    private final Donatario donatario;   // extremo "donatario" de la asociación bidireccional
    private final Urgencia urgencia;     // composición 1 a 1, unidireccional

    /**
     * La urgencia nace dentro del constructor: implementa el «include» de CU-04,
     * porque no puede existir una solicitud sin urgencia.
     */
    public Solicitud(Donatario donatario, ModalidadEntrega modalidad, LocalDateTime horaLimite,
                     String observacion, LocalDateTime ahora) {
        super(ahora);
        this.donatario = donatario;
        this.modalidadEntrega = modalidad;
        this.observacion = observacion;
        this.urgencia = new Urgencia(horaLimite, ahora); // «create» Urgencia(horaLimite, ahora)
    }

    /**
     * Diagrama de secuencia 2 (CU-06). La solicitud es experta en su detalle:
     * cada objeto aporta lo que conoce y la solicitud solo arma el resultado.
     */
    public String verDetalle(LocalDateTime ahora) {
        if (!urgencia.estaVigente(ahora)) {          // estaVigente(ahora)
            marcarVencida();                         // opt [no vigente], flujo 1a
        }
        if (estado != EstadoPublicacion.DISPONIBLE) { // alt [else]
            return "Publicación no disponible (estado: " + estado + ")";
        }
        NivelUrgencia nivel = urgencia.nivelActual(ahora); // nivelActual(ahora)
        String datos = donatario.datosPublicos();          // datosPublicos(), RNF-06

        StringBuilder detalle = new StringBuilder();
        detalle.append("Solicitud de ").append(datos).append('\n');
        for (ItemAlimento i : getItems()) {                // loop [para cada ítem de s]
            detalle.append("  - ").append(i.descripcion()).append('\n');
        }
        detalle.append("  Urgencia: ").append(nivel)
               .append(" | Hora límite: ").append(urgencia.getHoraLimite().format(FORMATO)).append('\n')
               .append("  Modalidad: ").append(modalidadEntrega)
               .append(" | Estado: ").append(estado);
        if (observacion != null && !observacion.isBlank()) {
            detalle.append('\n').append("  Observación: ").append(observacion);
        }
        return detalle.toString();
    }

    private void marcarVencida() {
        if (estado == EstadoPublicacion.DISPONIBLE) {
            estado = EstadoPublicacion.VENCIDA;
        }
    }

    public Urgencia getUrgencia() {
        return urgencia;
    }
}
