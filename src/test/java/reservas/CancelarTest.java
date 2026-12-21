package reservas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.time.LocalDateTime;
import org.junit.Test;

public class CancelarTest {

    @Test
    public void cancelarATiempoLiberaLaboratorioYCupo() {
        // Verifica: CA-06
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 22, 10, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 12, 22, 12, 0);
        Reserva reserva = servicio.reservar("Ana", "Lab-Redes", inicio, 2);

        LocalDateTime ahora = LocalDateTime.of(2026, 12, 22, 9, 0);
        servicio.cancelar(reserva.getId(), "Ana", ahora);

        assertTrue(servicio.estaLibre("Lab-Redes", inicio, fin));
        assertEquals(0, servicio.reservasDe("Ana").size());
        assertNull(servicio.buscar(reserva.getId()));
    }

    @Test
    public void cancelarConMenosDeUnaHoraDeAnticipacionRechaza() {
        // Verifica: CA-07
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 22, 10, 0);
        Reserva reserva = servicio.reservar("Ana", "Lab-Redes", inicio, 1);

        LocalDateTime ahora = LocalDateTime.of(2026, 12, 22, 9, 1);

        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> servicio.cancelar(reserva.getId(), "Ana", ahora));
        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación", ex.getMessage());
    }

    @Test
    public void cancelarReservaDeOtroEstudianteRechaza() {
        // Verifica: CA-08
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 22, 10, 0);
        Reserva reserva = servicio.reservar("Ana", "Lab-Redes", inicio, 1);

        LocalDateTime ahora = LocalDateTime.of(2026, 12, 22, 8, 0);

        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                () -> servicio.cancelar(reserva.getId(), "Luis", ahora));
        assertEquals("Solo quien hizo la reserva puede cancelar", ex.getMessage());
    }

    @Test
    public void cancelarReservaInexistenteRechaza() {
        // Verifica: CA-09
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime ahora = LocalDateTime.of(2026, 12, 22, 8, 0);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> servicio.cancelar(999, "Ana", ahora));
        assertEquals("La reserva no existe", ex.getMessage());
    }
}
