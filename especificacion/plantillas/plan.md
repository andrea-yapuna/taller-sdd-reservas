# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelarReserva(String numeroReserva, String estudiante, LocalDateTime ahora)`
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): se recibe `LocalDateTime ahora` como parámetro para que las pruebas sean deterministas.
- Qué excepción se lanza en cada criterio de rechazo (CA-07, CA-08, CA-09): `IllegalStateException` para CA-07 y CA-08, e `IllegalArgumentException` para CA-09.

## Pruebas

- Archivo `src/test/java/reservas/CancelarReservaTest.java`, una prueba por criterio (CA-06 a CA-09).
