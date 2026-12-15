package pe.edu.unjbg.sigh.reservas;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Implementación en memoria. En el Sprint 01 se reemplazará por persistencia en PostgreSQL (RNF-001). */
public class ReservaService {
    private final List<Reserva> reservas = new ArrayList<>();

    public Reserva registrar(String habitacion, LocalDate entrada, LocalDate salida) {
        if (!salida.isAfter(entrada)) {                                   // RF-003
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la fecha de entrada");
        }
        boolean conflicto = reservas.stream()                             // RF-004
                .filter(r -> r.getHabitacion().equals(habitacion))
                .filter(r -> r.getEstado().esBloqueante())
                .anyMatch(r -> r.seSuperpone(entrada, salida));
        if (conflicto) {
            throw new IllegalStateException("La habitación ya está reservada en ese periodo");
        }
        Reserva nueva = new Reserva(habitacion, entrada, salida);
        reservas.add(nueva);
        return nueva;
    }

    public List<Reserva> listar() {                                       // RF-002
        return List.copyOf(reservas);
    }
}
