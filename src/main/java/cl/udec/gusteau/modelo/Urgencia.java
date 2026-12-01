package cl.udec.gusteau.modelo;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Urgencia de una solicitud (CU-04). Experta en el nivel: conoce la hora límite y aplica RN-01.
 * Parte de Solicitud (composición 1 a 1); no guarda referencia hacia ella.
 */
public class Urgencia {

    private static final Duration PLAZO_MINIMO = Duration.ofHours(1);

    private NivelUrgencia nivel;
    private final LocalDateTime horaLimite;

    /** Flujo 8a de CU-03: la hora límite debe ser al menos 1 hora posterior al momento actual. */
    public Urgencia(LocalDateTime horaLimite, LocalDateTime ahora) {
        if (Duration.between(ahora, horaLimite).compareTo(PLAZO_MINIMO) < 0) {
            throw new IllegalArgumentException(
                    "La hora límite debe ser al menos 1 hora posterior al momento actual (flujo 8a).");
        }
        this.horaLimite = horaLimite;
        this.nivel = calcularNivel(ahora);
    }

    /** La solicitud sigue vigente mientras no se alcance la hora límite. */
    public boolean estaVigente(LocalDateTime ahora) {
        return ahora.isBefore(horaLimite);
    }

    /** Recalcula el nivel con la hora actual (CU-06): la urgencia sube al acercarse la hora límite. */
    public NivelUrgencia nivelActual(LocalDateTime ahora) {
        nivel = calcularNivel(ahora);
        return nivel;
    }

    /**
     * RN-01: alta si t < 3 h; media si 3 h <= t <= 12 h; baja si t > 12 h.
     * Al publicar se garantiza t >= 1 h; si al consultar quedan menos de 1 h, la urgencia
     * sigue siendo alta.
     */
    private NivelUrgencia calcularNivel(LocalDateTime ahora) {
        long minutos = Duration.between(ahora, horaLimite).toMinutes();
        if (minutos < 3 * 60) {
            return NivelUrgencia.ALTA;
        }
        if (minutos <= 12 * 60) {
            return NivelUrgencia.MEDIA;
        }
        return NivelUrgencia.BAJA;
    }

    public NivelUrgencia getNivel() {
        return nivel;
    }

    public LocalDateTime getHoraLimite() {
        return horaLimite;
    }
}
