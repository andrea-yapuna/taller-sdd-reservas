# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio que hice **para** liberar el espacio si ya no lo necesito.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado que un estudiante tiene una reserva futura, cuando solicita cancelarla, entonces el sistema cancela la reserva.
  [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?]
  [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]
- **CA-07 · Cancelación tardía.** Dado que un estudiante tiene una reserva futura, cuando intenta cancelarla fuera del plazo permitido, entonces el sistema rechaza la cancelación con un mensaje.
- **CA-08 · Reserva de otra persona.** Dado que un estudiante intenta cancelar una reserva que no le pertenece, cuando solicita la cancelación, entonces el sistema rechaza la acción.
  [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]
- **CA-09 · Reserva inexistente.** Dado que un estudiante intenta cancelar una reserva que no existe, cuando solicita la cancelación, entonces el sistema rechaza la acción con un mensaje.

## Fuera de alcance

- [COMPLETAR: algo que esta historia NO incluye]
