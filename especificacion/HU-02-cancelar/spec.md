# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio **para** liberar el horario que ya no necesito utilizar.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado un estudiante con una reserva registrada a su nombre, cuando solicita cancelarla con al menos 1 hora de anticipación respecto al inicio de la reserva, entonces el sistema cancela la reserva, libera el laboratorio en ese horario y deja de contabilizarla dentro del límite de reservas del estudiante.

- **CA-07 · Cancelación tardía.** Dado un estudiante con una reserva registrada a su nombre, cuando solicita cancelarla con menos de 1 hora de anticipación respecto al inicio de la reserva, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».

- **CA-08 · Reserva de otra persona.** Dado una reserva registrada a nombre de otro estudiante, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la operación con el mensaje «Solo quien hizo la reserva puede cancelarla».

- **CA-09 · Reserva inexistente.** Dado un número de reserva que no corresponde a ninguna reserva registrada, cuando un estudiante solicita cancelarla, entonces el sistema rechaza la operación con el mensaje «La reserva no existe».

## Fuera de alcance

- Modificar una reserva existente.
- Crear reservas recurrentes.
- Reservar laboratorios para docentes.
