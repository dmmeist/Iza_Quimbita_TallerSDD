
package reservas;

import static org.junit.Assert.*;

import java.time.LocalDateTime;

import org.junit.Test;

public class CancelarTest {

    private final ServicioReservas servicio = new ServicioReservas();

    private final LocalDateTime inicio =
            LocalDateTime.of(2026, 12, 28, 10, 0);

    @Test
    public void cancelarReservaConUnaHoraDeAnticipacion() {
        // Verifica: CA-06

        Reserva reserva = servicio.reservar(
                "ana", "LAB-1", inicio, 2);

        servicio.reservar(
                "ana", "LAB-2", inicio.plusHours(3), 1);

        LocalDateTime ahora = inicio.minusHours(1);

        servicio.cancelar(reserva.getId(), "ana", ahora);

        // La reserva fue eliminada.
        assertNull(servicio.buscar(reserva.getId()));

        // El laboratorio quedó libre.
        assertTrue(servicio.estaLibre(
                "LAB-1",
                inicio,
                inicio.plusHours(2)));

        // La reserva cancelada ya no cuenta para el límite.
        assertEquals(1, servicio.reservasDe("ana").size());

        // El estudiante puede registrar una nueva reserva.
        servicio.reservar(
                "ana", "LAB-3", inicio.plusHours(5), 1);

        assertEquals(2, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelarConMenosDeUnaHoraSeRechaza() {
        // Verifica: CA-07

        Reserva reserva = servicio.reservar(
                "ana", "LAB-1", inicio, 2);

        LocalDateTime ahora = inicio.minusMinutes(59);

        try {
            servicio.cancelar(
                    reserva.getId(), "ana", ahora);

            fail("Debió rechazarse la cancelación tardía.");

        } catch (IllegalArgumentException e) {
            assertEquals(
                    "Solo se puede cancelar con al menos 1 hora de anticipación",
                    e.getMessage());
        }

        // La reserva debe continuar registrada.
        assertNotNull(servicio.buscar(reserva.getId()));
    }

    @Test
    public void cancelarReservaDeOtroEstudianteSeRechaza() {
        // Verifica: CA-08

        Reserva reserva = servicio.reservar(
                "ana", "LAB-1", inicio, 2);

        LocalDateTime ahora = inicio.minusHours(1);

        try {
            servicio.cancelar(
                    reserva.getId(), "luis", ahora);

            fail("Debió rechazarse la cancelación de otra persona.");

        } catch (IllegalStateException e) {
            assertEquals(
                    "Solo quien hizo la reserva puede cancelarla",
                    e.getMessage());
        }

        // La reserva debe seguir perteneciendo a Ana.
        assertEquals(
                "ana",
                servicio.buscar(reserva.getId()).getEstudiante());
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09

        LocalDateTime ahora =
                LocalDateTime.of(2026, 12, 28, 9, 0);

        try {
            servicio.cancelar(999, "ana", ahora);

            fail("Debió rechazarse la reserva inexistente.");

        } catch (IllegalArgumentException e) {
            assertEquals(
                    "La reserva no existe",
                    e.getMessage());
        }
    }
}
