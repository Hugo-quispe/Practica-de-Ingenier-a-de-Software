# SIGH Sumaq – Sistema de Gestión Hotelera

Proyecto final de Ingeniería de Software (Ingeniería en Informática y Sistemas, UNJBG).
Sistema para que el recepcionista gestione **reservas**, **habitaciones** y **estadías con pagos**.

## Trazabilidad
RU → RF/RNF → Historias de usuario → INVEST → BDD/Gherkin → Product Backlog → Sprint Planning → Issues y PR → Testing automatizado → CI (GitHub Actions) → DoD.

| RU | Historia | Sprint |
|---|---|---|
| RU-001 Gestión de reservas | [HU-001](docs/user-stories/HU-001.md) | 01 |
| RU-002 Gestión de habitaciones | [HU-002](docs/user-stories/HU-002.md) | 01 |
| RU-003 Gestión de estadías y pagos | [HU-003](docs/user-stories/HU-003.md) | 02 |

---
**Equipo de Desarrollo & Roles**

| Integrante | Rol en el Proyecto |
| :--- | :--- | :--- |
| **Jhosep Rodrigo Arocutipa Mamani** | Líder Técnico / Backend Dev | 
| **Hugo Antonio Ordoño Quispe** | Scrum Master / Analista Funcional | 
| **Ronald Alexander Huaman Huanca** | Product Owner / Frontend Dev | 
| **Marco Antonio Mamani Murillo** | QA / DBA / Developer |


Detalle en [`docs/requirements/actors.md`](docs/requirements/actors.md).

## Estructura
```
.github/   plantillas de issues, PR y workflows (CI, Gherkin)
docs/      requerimientos, historias, backlog, sprints, pruebas y calidad (INVEST, DoR, DoD)
tests/     features Gherkin (español) y step definitions en Java
src/       código fuente
```

## Ejecutar pruebas
```bash
mvn test
```
Requiere Java 17 y Maven. Los escenarios con `@wip` se excluyen hasta implementarse.

## Flujo de trabajo
1. Crear Issue desde la plantilla `Historia de usuario` o `Tarea técnica`.
2. Rama `feature/HU-00X-descripcion`.
3. Pull Request con la plantilla; el workflow `CI` debe pasar.
4. Merge a `main` tras 1 aprobación, cumpliendo la [DoD](docs/quality/DOD.md).
