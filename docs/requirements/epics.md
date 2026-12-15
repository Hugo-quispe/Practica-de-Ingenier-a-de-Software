# Épicas y trazabilidad de requerimientos

| Épica | RU | Requerimientos funcionales | Requerimientos no funcionales | Historia |
|---|---|---|---|---|
| E1. Gestión de reservas | RU-001 | RF-001, RF-002, RF-003, RF-004 | RNF-001, RNF-002, RNF-003 | HU-001 |
| E2. Gestión de habitaciones | RU-002 | RF-005, RF-006, RF-007, RF-008, RF-009 | RNF-004, RNF-005, RNF-006 | HU-002 |
| E3. Estadías y pagos | RU-003 | RF-010 a RF-015 | RNF-007, RNF-008, RNF-009 | HU-003 |

## Requerimientos de usuario
- **RU-001 Gestión de reservas:** el recepcionista registra y consulta reservas indicando habitación y fechas de entrada y salida, evitando conflictos.
- **RU-002 Gestión de habitaciones:** el personal consulta habitaciones disponibles, características y tarifas para asignar la adecuada.
- **RU-003 Gestión de estadías y pagos:** el recepcionista gestiona check-in/check-out, cargos, pagos y saldo pendiente.

Flujo de trazabilidad: RU → RF/RNF → HU → INVEST → Gherkin → Backlog → Sprint → Issues/PR → Tests → CI → DoD.
