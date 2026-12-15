# language: es
@HU-003 @RU-003 @wip
Característica: Gestionar estadías y pagos
  Como recepcionista
  Quiero registrar el ingreso, los cargos y pagos, y el check-out
  Para controlar correctamente la estadía del huésped

  Escenario: Check-in de una reserva confirmada
    Dado una reserva confirmada para la habitación "101"
    Cuando el recepcionista realiza el check-in
    Entonces la estadía queda activa

  Escenario: Calcular el saldo pendiente
    Dado una estadía activa con cargos por 300.00
    Cuando el recepcionista registra un pago de 100.00
    Entonces el saldo pendiente es 200.00

  Escenario: Impedir el check-out con deuda
    Dado una estadía activa con saldo pendiente de 200.00
    Cuando el recepcionista intenta realizar el check-out
    Entonces el sistema rechaza el check-out por saldo pendiente

  Escenario: Check-out con saldo cero genera tarea de limpieza
    Dado una estadía activa con saldo pendiente de 0.00
    Cuando el recepcionista realiza el check-out
    Entonces se genera una tarea de limpieza para la habitación "101"
