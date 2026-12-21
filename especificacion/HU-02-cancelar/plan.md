# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelarReserva(String numeroReserva, String estudiante, LocalDateTime ahora)`
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): se recibe `LocalDateTime ahora` como parámetro para que las pruebas sean deterministas.
- Qué excepción se lanza en cada criterio de rechazo (CA-07, CA-08, CA-09): `IllegalStateException` para conflictos con el estado (CA-07 y CA-08) e `IllegalArgumentException` para datos inválidos o inexistentes (CA-09).
- Se reutiliza la constante `MAX_RESERVAS_POR_ESTUDIANTE` de HU-01 para actualizar el límite al cancelar.

## Pruebas

- Archivo `src/test/java/reservas/CancelarReservaTest.java`, una prueba por criterio (CA-06 a CA-09).
