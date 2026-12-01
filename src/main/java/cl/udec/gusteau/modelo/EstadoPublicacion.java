package cl.udec.gusteau.modelo;

/** Estados de una publicación (RF-08). BORRADOR corresponde a la solicitud en elaboración. */
public enum EstadoPublicacion {
    BORRADOR,
    DISPONIBLE,
    EN_COORDINACION,
    CONFIRMADA,
    ENTREGADA,
    CANCELADA,
    VENCIDA
}
