package pe.edu.unjbg.sigh.reservas;

public enum EstadoReserva {
    CONFIRMADA, CHECK_IN, CHECK_OUT, CANCELADA;

    /** Estados que bloquean la habitación (RF-004). */
    public boolean esBloqueante() {
        return this == CONFIRMADA || this == CHECK_IN;
    }
}
