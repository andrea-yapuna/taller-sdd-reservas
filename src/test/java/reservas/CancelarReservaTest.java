package reservas;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class CancelarReservaTest {

    @Test
    void cancelacionATiempoLiberaLaReserva() {
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 25, 10, 0);
        Reserva r = servicio.reservar("Ana", "LAB-1", inicio, 2);

        // Cancelamos con 2 días de anticipación (CA-06)
        servicio.cancelarReserva(r.getNumero(), "Ana", inicio.minusDays(2));

        // Verificamos que se liberó: se puede volver a reservar
        assertDoesNotThrow(() -> servicio.reservar("Luis", "LAB-1", inicio, 2));
    }

    @Test
    void cancelacionTardiaSeRechaza() {
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 25, 10, 0);
        Reserva r = servicio.reservar("Ana", "LAB-1", inicio, 2);

        // Cancelamos con 1 hora de anticipación (menos de 24h) (CA-07)
        IllegalStateException ex = assertThrows(IllegalStateException.class, () ->
            servicio.cancelarReserva(r.getNumero(), "Ana", inicio.minusHours(1))
        );
        assertEquals("No se puede cancelar con menos de 24 horas de anticipación", ex.getMessage());
    }

    @Test
    void cancelarReservaDeOtroEstudianteSeRechaza() {
        ServicioReservas servicio = new ServicioReservas();
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 25, 10, 0);
        Reserva r = servicio.reservar("Ana", "LAB-1", inicio, 2);

        // "Luis" intenta cancelar la reserva de "Ana" (CA-08)
        IllegalStateException ex = assertThrows(IllegalStateException.class, () ->
            servicio.cancelarReserva(r.getNumero(), "Luis", inicio.minusDays(2))
        );
        assertEquals("No puedes cancelar una reserva de otro estudiante", ex.getMessage());
    }

    @Test
    void cancelarReservaInexistenteSeRechaza() {
        ServicioReservas servicio = new ServicioReservas();

        // Número de reserva que no existe (CA-09)
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
            servicio.cancelarReserva("NO-EXISTE", "Ana", LocalDateTime.of(2026, 12, 20, 10, 0))
        );
        assertEquals("La reserva no existe", ex.getMessage());
    }
}
