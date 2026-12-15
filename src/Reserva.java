package pe.edu.unjbg.sigh.reservas;

import java.time.LocalDate;

public class Reserva {
    private final String habitacion;
    private final LocalDate entrada;
    private final LocalDate salida;
    private EstadoReserva estado;

    public Reserva(String habitacion, LocalDate entrada, LocalDate salida) {
        this.habitacion = habitacion;
        this.entrada = entrada;
        this.salida = salida;
        this.estado = EstadoReserva.CONFIRMADA;
    }

    public String getHabitacion() { return habitacion; }
    public LocalDate getEntrada() { return entrada; }
    public LocalDate getSalida() { return salida; }
    public EstadoReserva getEstado() { return estado; }

    /** Hay superposición si los rangos [entrada, salida) se cruzan. */
    public boolean seSuperpone(LocalDate otraEntrada, LocalDate otraSalida) {
        return entrada.isBefore(otraSalida) && otraEntrada.isBefore(salida);
    }
}
