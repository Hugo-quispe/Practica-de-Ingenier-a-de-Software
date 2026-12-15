package pe.edu.unjbg.sigh.steps;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import pe.edu.unjbg.sigh.reservas.Reserva;
import pe.edu.unjbg.sigh.reservas.ReservaService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ReservaSteps {

    private final ReservaService service = new ReservaService();
    private Reserva ultimaReserva;
    private String mensajeError;

    @Dado("que la habitación {string} no tiene reservas")
    public void habitacionSinReservas(String habitacion) {
        // El servicio inicia vacío.
    }

    @Dado("que la habitación {string} tiene una reserva confirmada del {string} al {string}")
    public void habitacionConReserva(String habitacion, String entrada, String salida) {
        service.registrar(habitacion, LocalDate.parse(entrada), LocalDate.parse(salida));
    }

    @Cuando("el recepcionista registra una reserva del {string} al {string} en la habitación {string}")
    public void registrarReserva(String entrada, String salida, String habitacion) {
        try {
            ultimaReserva = service.registrar(habitacion, LocalDate.parse(entrada), LocalDate.parse(salida));
        } catch (IllegalArgumentException | IllegalStateException e) {
            mensajeError = e.getMessage();
        }
    }

    @Cuando("el recepcionista consulta las reservas de la habitación {string}")
    public void consultarReservas(String habitacion) {
        // La consulta se verifica en el paso Entonces.
    }

    @Entonces("la reserva queda registrada con estado {string}")
    public void reservaRegistrada(String estado) {
        assertNotNull(ultimaReserva, "Se esperaba una reserva registrada. Error: " + mensajeError);
        assertEquals(estado, ultimaReserva.getEstado().name());
    }

    @Entonces("el sistema rechaza la operación con el mensaje {string}")
    public void operacionRechazada(String mensaje) {
        assertEquals(mensaje, mensajeError);
    }

    @Entonces("se muestra {int} reserva")
    public void seMuestraReservas(int cantidad) {
        assertEquals(cantidad, service.listar().size());
    }
}
