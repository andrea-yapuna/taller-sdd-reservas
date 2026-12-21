# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): se recibe `LocalDateTime ahora` como parámetro para que las pruebas sean deterministas.
- Excepciones por rechazo: `IllegalStateException` para CA-07 (cancelación tardía) y CA-08 (reserva de otra persona); `IllegalArgumentException` para CA-09 (reserva inexistente).
- Al cancelar con éxito (CA-06), se libera el laboratorio en ese horario y la reserva deja de contar para el límite del estudiante.

## Pruebas

- Archivo `src/test/java/reservas/CancelarReservaTest.java`, una prueba por criterio (CA-06 a CA-09).
