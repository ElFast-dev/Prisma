# Contribuir a Prisma

Prisma es un proyecto personal, pero el repositorio mantiene prácticas que facilitan la revisión y la continuidad.

## Antes de cambiar código

1. Lee `README.md` y los documentos de `docs/`.
2. Comprueba si la decisión ya está registrada en `docs/DECISIONS.md`.
3. Mantén la separación entre UI, dominio, datos y Espectro.
4. Evita añadir dependencias sin una necesidad concreta.

## Estilo

- Kotlin con estilo oficial.
- UI nueva en Jetpack Compose.
- Estado de pantalla separado de la lógica de negocio.
- La UI no consulta TMDB directamente ni ejecuta SQL.
- Las operaciones personales se guardan primero en la fuente local.
- Nombres y comentarios que expliquen intención, no detalles obvios.

## Validaciones

Antes de integrar cambios, ejecutar:

```bash
gradle --no-daemon :app:lintDebug :app:testDebugUnitTest :app:assembleDebug
```

La integración continua ejecuta esas tareas en cada push a `main` y en cada pull request dirigido a `main`.

## Commits

Se recomienda Conventional Commits con mensajes breves, por ejemplo:

- `feat: add local watchlist`
- `fix: preserve rating when refreshing metadata`
- `docs: define Spectrum evaluation protocol`
- `chore: update Android dependencies`

## Dependencias y secretos

No subas archivos locales, claves TMDB, firmas, bases de datos personales ni artefactos generados. Añade las dependencias al catálogo `gradle/libs.versions.toml` y documenta cambios técnicos relevantes.
