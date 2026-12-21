# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelarReserva(...)` [NECESITA ACLARACIÓN: parámetros exactos según CA-06]
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): se recibe como parámetro `LocalDateTime ahora` para pruebas deterministas.
- Qué excepción se lanza en cada criterio de rechazo (CA-07, CA-08, CA-09): por definir cuando se aclaren los mensajes.

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarReservaTest.java`
