# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio que hice **para** liberar el espacio si ya no lo necesito.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado que el estudiante tiene una reserva futura, cuando cancela con al menos 24 horas de anticipación, entonces el sistema cancela la reserva, libera el laboratorio en ese horario y descuenta la reserva del límite del estudiante.
- **CA-07 · Cancelación tardía.** Dado que el estudiante tiene una reserva futura, cuando intenta cancelar con menos de 24 horas de anticipación, entonces el sistema rechaza la cancelación con el mensaje «No se puede cancelar con menos de 24 horas de anticipación».
- **CA-08 · Reserva de otra persona.** Dado que un estudiante intenta cancelar una reserva que pertenece a otro estudiante, cuando ejecuta la cancelación, entonces el sistema rechaza la acción con el mensaje «No puedes cancelar una reserva de otro estudiante».
- **CA-09 · Reserva inexistente.** Dado que el estudiante intenta cancelar una reserva con un identificador que no existe, cuando ejecuta la cancelación, entonces el sistema rechaza la acción con el mensaje «La reserva no existe».

## Fuera de alcance

- Modificar la fecha u hora de una reserva (reprogramación).
- Cancelar reservas ya pasadas o finalizadas.
