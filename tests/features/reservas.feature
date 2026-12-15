# language: es
@HU-001 @RU-001
Característica: Registrar y consultar reservas
  Como recepcionista
  Quiero registrar y consultar reservas indicando las fechas de entrada y salida
  Para organizar los alojamientos y evitar conflictos de reservación

  Escenario: Registrar una reserva válida
    Dado que la habitación "101" no tiene reservas
    Cuando el recepcionista registra una reserva del "2026-12-20" al "2026-12-23" en la habitación "101"
    Entonces la reserva queda registrada con estado "CONFIRMADA"

  Escenario: Rechazar fecha de salida anterior a la de entrada
    Dado que la habitación "101" no tiene reservas
    Cuando el recepcionista registra una reserva del "2026-12-23" al "2026-12-20" en la habitación "101"
    Entonces el sistema rechaza la operación con el mensaje "La fecha de salida debe ser posterior a la fecha de entrada"

  Escenario: Rechazar una reserva superpuesta
    Dado que la habitación "101" tiene una reserva confirmada del "2026-12-20" al "2026-12-23"
    Cuando el recepcionista registra una reserva del "2026-12-22" al "2026-12-25" en la habitación "101"
    Entonces el sistema rechaza la operación con el mensaje "La habitación ya está reservada en ese periodo"

  Escenario: Permitir reservas consecutivas
    Dado que la habitación "101" tiene una reserva confirmada del "2026-12-20" al "2026-12-23"
    Cuando el recepcionista registra una reserva del "2026-12-23" al "2026-12-25" en la habitación "101"
    Entonces la reserva queda registrada con estado "CONFIRMADA"

  Escenario: Consultar las reservas registradas
    Dado que la habitación "101" tiene una reserva confirmada del "2026-12-20" al "2026-12-23"
    Cuando el recepcionista consulta las reservas de la habitación "101"
    Entonces se muestra 1 reserva
