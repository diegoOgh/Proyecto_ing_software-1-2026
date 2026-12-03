package cl.udec.gusteau.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Organización receptora. Extremo "donatario" (1) de la asociación bidireccional "realiza" con Solicitud (0..*). */
public class Donatario extends Organizacion {

    private final int beneficiarios;
    private final List<Solicitud> solicitudes = new ArrayList<>();

    public Donatario(String nombre, String direccion, String comuna, String telefono,
                     int beneficiarios) {
        super(nombre, direccion, comuna, telefono);
        this.beneficiarios = beneficiarios;
    }

    /**
     * Diagrama de secuencia 1 (CU-03 con CU-04). El donatario es el Creador de la
     * solicitud: la crea, le pide agregar cada ítem, la publica y la agrega a su colección.
     */
    public Solicitud publicarSolicitud(List<LineaAlimento> alimentos, ModalidadEntrega modalidad,
                                       LocalDateTime horaLimite, String observacion,
                                       LocalDateTime ahora) {
        Solicitud s = new Solicitud(this, modalidad, horaLimite, observacion, ahora); // «create» Solicitud(d, ...)
        for (LineaAlimento l : alimentos) {                                            // loop
            s.agregarItem(l.tipo(), l.cantidad(), l.unidad());
        }
        s.publicar();
        solicitudes.add(s);                                                            // agregar(s)
        return s;
    }

    public List<Solicitud> getSolicitudes() {
        return Collections.unmodifiableList(solicitudes);
    }
}
