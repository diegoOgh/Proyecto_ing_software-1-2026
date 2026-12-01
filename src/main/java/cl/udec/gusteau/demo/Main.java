package cl.udec.gusteau.demo;

import cl.udec.gusteau.modelo.Donatario;
import cl.udec.gusteau.modelo.LineaAlimento;
import cl.udec.gusteau.modelo.ModalidadEntrega;
import cl.udec.gusteau.modelo.Solicitud;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Prototipo por terminal que ejecuta los dos escenarios diseñados:
 * 1) publicarSolicitud (diagrama de secuencia 1) y 2) verDetalle(ahora) (diagrama de secuencia 2),
 * además de las validaciones de los flujos alternativos de CU-03.
 * Se usa una hora fija para que la salida sea reproducible.
 */
public class Main {

    public static void main(String[] args) {
        LocalDateTime ahora = LocalDateTime.of(2026, 12, 4, 10, 0);

        Donatario olla = new Donatario("Olla Común Villa Esperanza", "Los Aromos 123",
                "Concepción", "+56 9 1234 5678", 40);

        System.out.println("=== Escenario 1: publicar una solicitud (CU-03 + CU-04) ===");
        List<LineaAlimento> alimentos = List.of(
                new LineaAlimento("Pan", 30, "unidades"),
                new LineaAlimento("Verduras", 5, "kg"));
        Solicitud s = olla.publicarSolicitud(alimentos, ModalidadEntrega.RECOLECTOR,
                ahora.plusHours(5), "Sin gluten para 3 personas", ahora);
        System.out.println("Publicada con estado " + s.getEstado()
                + " y urgencia " + s.getUrgencia().getNivel() + " (hora límite en 5 h)");
        System.out.println("Solicitudes del donatario: " + olla.getSolicitudes().size());

        System.out.println();
        System.out.println("=== Escenario 2: ver detalle con recálculo de urgencia (CU-06) ===");
        System.out.println("[Consulta 3 h después]");
        System.out.println(s.verDetalle(ahora.plusHours(3)));
        System.out.println("[Consulta 6 h después, pasada la hora límite]");
        System.out.println(s.verDetalle(ahora.plusHours(6)));

        System.out.println();
        System.out.println("=== Validaciones de los flujos alternativos ===");
        intentar("Hora límite a 30 min (flujo 8a)", () -> olla.publicarSolicitud(alimentos,
                ModalidadEntrega.RETIRO_PROPIO, ahora.plusMinutes(30), null, ahora));
        intentar("Cantidad 0 (flujo 3a)", () -> olla.publicarSolicitud(
                List.of(new LineaAlimento("Leche", 0, "litros")),
                ModalidadEntrega.RETIRO_PROPIO, ahora.plusHours(4), null, ahora));
        intentar("Solicitud sin alimentos (flujo 10a)", () -> olla.publicarSolicitud(List.of(),
                ModalidadEntrega.RETIRO_PROPIO, ahora.plusHours(4), null, ahora));
        System.out.println("Solicitudes del donatario: " + olla.getSolicitudes().size());
    }

    private static void intentar(String caso, Runnable accion) {
        try {
            accion.run();
            System.out.println(caso + " -> aceptada");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(caso + " -> rechazada: " + e.getMessage());
        }
    }
}
