# Sistema Gusteau: Red Solidaria de Redistribución de Alimentos

Proyecto semestral de **Ingeniería de Software I (503354-1), Sección 1, Equipo 5**: Universidad de Concepción, 2026.

Integrantes: Gabriel Huerta Torres, Ignacio Barría Concha y Diego Oyarzo Navia.

Este repositorio contiene la implementación de referencia de la Entrega 2. Es un prototipo por terminal en Java, sin base de datos ni interfaz gráfica, que implementa el diagrama de clases de diseño y los dos diagramas de secuencia del informe:

1. `publicarSolicitud`: creación de una solicitud con sus ítems y su urgencia (CU-03 con CU-04).
2. `verDetalle(ahora)`: consulta del detalle de una solicitud, recalculando su urgencia (CU-06).

## Estructura

```
src/main/java/cl/udec/gusteau/
├── modelo/          Una clase por cada clase del diagrama de clases
│   ├── Organizacion.java      (abstracta)
│   ├── Donante.java
│   ├── Donatario.java
│   ├── Publicacion.java       (abstracta)
│   ├── Solicitud.java
│   ├── OfertaExcedente.java
│   ├── ItemAlimento.java
│   ├── Urgencia.java
│   ├── LineaAlimento.java     (record, «dataType»)
│   ├── NivelUrgencia.java     (enum)
│   ├── ModalidadEntrega.java  (enum)
│   └── EstadoPublicacion.java (enum)
└── demo/
    └── Main.java    Ejecuta los dos escenarios y las validaciones
modelos/             Fuentes draw.io de todos los diagramas
modelos-jpg/         Imágenes JPG exportadas de cada diagrama
```

## Cómo compilar y ejecutar

Requiere Java 17 o superior. Desde la raíz del repositorio:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out cl.udec.gusteau.demo.Main
```

En Windows (PowerShell):

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out cl.udec.gusteau.demo.Main
```

## Salida esperada

```
=== Escenario 1: publicar una solicitud (CU-03 + CU-04) ===
Publicada con estado DISPONIBLE y urgencia MEDIA (hora límite en 5 h)
Solicitudes del donatario: 1

=== Escenario 2: ver detalle con recálculo de urgencia (CU-06) ===
[Consulta 3 h después]
Solicitud de Olla Común Villa Esperanza (Concepción)
  - Pan: 30 unidades
  - Verduras: 5 kg
  Urgencia: ALTA | Hora límite: 04-12-2026 15:00
  Modalidad: RECOLECTOR | Estado: DISPONIBLE
  Observación: Sin gluten para 3 personas
[Consulta 6 h después, pasada la hora límite]
Publicación no disponible (estado: VENCIDA)

=== Validaciones de los flujos alternativos ===
Hora límite a 30 min (flujo 8a) -> rechazada: La hora límite debe ser al menos 1 hora posterior al momento actual (flujo 8a).
Cantidad 0 (flujo 3a) -> rechazada: La cantidad debe ser mayor que 0 (flujo 3a).
Solicitud sin alimentos (flujo 10a) -> rechazada: La publicación debe tener al menos un alimento (flujo 10a).
Solicitudes del donatario: 1
```

## Correspondencia con el diseño

- **Navegabilidad:** `Donatario` ↔ `Solicitud` es bidireccional (`List<Solicitud> solicitudes` y `Donatario donatario`). `Publicacion → ItemAlimento` y `Solicitud → Urgencia` son unidireccionales, así que las partes no guardan referencias hacia el todo.
- **Composición:** las partes se crean solo dentro del todo: `new Urgencia(...)` en el constructor de `Solicitud` y `new ItemAlimento(...)` en `agregarItem`. Las listas se exponen como no modificables.
- **Mensajes como llamadas:** el cuerpo de `Donatario.publicarSolicitud` y de `Solicitud.verDetalle` sigue el orden de su diagrama de secuencia.
- **Reglas de negocio:** RN-01 (nivel de urgencia) y los flujos alternativos 3a, 8a y 10a de CU-03 y 1a de CU-06.
