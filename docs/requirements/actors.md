# Actores y equipo del proyecto

## Actores del sistema

| Actor | Descripción | Requerimientos |
|---|---|---|
| Recepcionista | Registra reservas, consulta habitaciones, gestiona check-in/check-out, cargos y pagos | RU-001, RU-002, RU-003 |
| Administrador | Gestiona tipos de habitación, tarifas y usuarios (RNF-008) | RU-002 |
| Personal de limpieza | Recibe la tarea de limpieza generada tras el check-out (RF-015) | RU-003 |
| Huésped | Persona alojada; no opera el sistema directamente | RU-001, RU-003 |

## Equipo y roles en el repositorio GitHub

| # | Integrante | Rol Scrum | Permiso en GitHub | Responsabilidad en el repositorio |
|---|---|---|---|---|
| 1 | Jhosep Rodrigo Arocutipa Mamani |Scrum Master / Líder técnico | **Admin** | Configura ramas protegidas, workflows y colaboradores |
| 2 | Hugo Antonio Ordoño Quispe |  Product Owner | **Maintain** | Prioriza el backlog, acepta o rechaza historias, aprueba PR de documentación |
| 3 | Ronald Alexander Huaman Huanca | Developer (Backend) | **Write** | Implementa código en `src/`, crea ramas y Pull Requests |
| 4 | Marco Antonio Mamani Murillo| QA / Developer | **Write** | Mantiene `tests/`, escenarios Gherkin y reporta bugs |
| 5 | Silvana Beatriz Cabana Yupanqui | Project Reviewer | View / Read |Revisa el proyecto |

> Reemplaza `@usuario-N` y los nombres por los de tu equipo. Pasos: *Settings → Collaborators and teams → Add people* y elegir el rol indicado.

### Reglas de la rama `main`
- Protegida: requiere Pull Request con 1 aprobación como mínimo.
- Requiere que el check `CI` pase antes de hacer merge.
- No se permite push directo.
