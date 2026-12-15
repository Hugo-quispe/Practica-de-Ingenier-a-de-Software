# Plan de pruebas

| Nivel | Herramienta | Ubicación | Alcance |
|---|---|---|---|
| Aceptación (BDD) | Cucumber + Gherkin (español) | `tests/features/` | Criterios de aceptación de HU-001..003 |
| Pasos / automatización | Java 17 + JUnit 5 | `tests/java/` | Step definitions |
| Integración continua | GitHub Actions | `.github/workflows/` | `ci.yml` y `gherkin-tests.yml` en cada push y PR |

- Los escenarios marcados `@wip` aún no tienen implementación y se excluyen de la ejecución.
- Ejecución local: `mvn test`
- Reportes: `target/surefire-reports` y `target/cucumber-report.html`.
