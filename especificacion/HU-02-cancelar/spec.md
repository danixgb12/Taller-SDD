# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio existente **para** liberar el espacio cuando ya no lo necesite y recuperar mi cupo disponible.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado una reserva que empieza en al menos 1 hora, cuando el estudiante que la hizo la cancela, entonces el laboratorio queda libre y la reserva deja de contar para el límite de reservas del estudiante.
- **CA-07 · Cancelación tardía.** Dado una reserva que empieza en menos de 1 hora, cuando el estudiante que la hizo intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dado una reserva hecha por otro estudiante, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelar».
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Reprogramar o modificar el horario de una reserva existente (debe cancelarse y crearse una nueva).


