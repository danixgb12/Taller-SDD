# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `cancelar(int idReserva, String estudiante, LocalDateTime ahora)`
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): se recibe como parámetro `ahora`. No se usa `LocalDateTime.now()`.
- Qué excepción se lanza en cada criterio de rechazo (CA-07, CA-08, CA-09): `IllegalArgumentException` en los tres casos, con el mensaje exacto del criterio.
  - CA-07: si la reserva empieza en menos de 1 hora desde `ahora`, mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
  - CA-08: si `estudiante` no es quien hizo la reserva, mensaje «Solo quien hizo la reserva puede cancelar».
  - CA-09: si `idReserva` no existe, mensaje «La reserva no existe».

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`