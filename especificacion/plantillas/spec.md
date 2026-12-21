# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio que hice **para** liberar el espacio si ya no lo necesito.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado que el estudiante tiene una reserva futura, cuando solicita cancelarla con al menos 1 hora de anticipación al inicio de la reserva, entonces el sistema cancela la reserva, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante. Exactamente 1 hora antes sí se puede cancelar.
- **CA-07 · Cancelación tardía.** Dado que el estudiante tiene una reserva futura, cuando intenta cancelarla con menos de 1 hora de anticipación al inicio de la reserva, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dado que un estudiante intenta cancelar una reserva que pertenece a otro estudiante, cuando solicita la cancelación, entonces el sistema rechaza la acción con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado que el estudiante intenta cancelar una reserva que no existe, cuando solicita la cancelación, entonces el sistema rechaza la acción con el mensaje «La reserva no existe».

## Fuera de alcance

- Reprogramar la fecha u hora de una reserva existente.
