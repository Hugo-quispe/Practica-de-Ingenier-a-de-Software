# language: es
@HU-002 @RU-002 @wip
Característica: Consultar habitaciones disponibles
  Como recepcionista
  Quiero consultar las habitaciones disponibles según las fechas
  Para asignar una habitación adecuada al huésped

  Escenario: Mostrar habitaciones disponibles con tipo y tarifa
    Dado que existen las habitaciones "101" y "102" en estado "DISPONIBLE"
    Y la habitación "101" es de tipo "Simple" con tarifa 120.00 por noche
    Cuando el recepcionista consulta disponibilidad del "2026-12-20" al "2026-12-23"
    Entonces se muestran las habitaciones "101" y "102" con su tipo y tarifa

  Escenario: Excluir habitaciones en mantenimiento
    Dado que la habitación "103" está en estado "MANTENIMIENTO"
    Cuando el recepcionista consulta disponibilidad del "2026-12-20" al "2026-12-23"
    Entonces la habitación "103" no aparece en los resultados

  Escenario: Excluir habitaciones con reserva bloqueante
    Dado que la habitación "101" tiene una reserva confirmada del "2026-12-21" al "2026-12-22"
    Cuando el recepcionista consulta disponibilidad del "2026-12-20" al "2026-12-23"
    Entonces la habitación "101" no aparece en los resultados
