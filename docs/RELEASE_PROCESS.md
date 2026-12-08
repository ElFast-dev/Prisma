# Prisma — proceso profesional de versiones con GitHub Releases

**Estado:** estrategia de distribución establecida; CI de APK debug ya funciona. La clave estable y el flujo de GitHub Releases siguen pendientes.  
**Repositorio:** `ElFast-dev/Prisma`.  
**Destino:** APK Android para teléfonos.

## 1. Objetivo

GitHub Releases será el canal de versiones de Prisma. Cada versión debe ser reproducible, estar asociada a un punto concreto del historial del repositorio y ofrecer:
- número de versión claro;
- changelog legible;
- APK firmado;
- suma de comprobación SHA-256;
- información de compatibilidad e instalación;
- vínculo al código fuente exacto de la versión.

No se publicarán builds sin pruebas ni versiones sin notas.

## 2. Convención de versiones

Se propone Semantic Versioning:
- `MAJOR`: cambios incompatibles de datos, configuración o comportamiento.
- `MINOR`: nuevas funciones compatibles.
- `PATCH`: correcciones y mejoras compatibles.

Etiquetas Git: `vMAJOR.MINOR.PATCH`. Durante las pruebas iniciales se pueden usar etiquetas como `v0.1.0-alpha.1` o `v0.1.0-beta.1`, marcadas como pre-release.

Android mantiene dos valores separados:
- `versionName`: nombre visible, que coincide con la versión publicada (por ejemplo `0.4.0`).
- `versionCode`: entero que aumenta en cada APK publicado y que Android utiliza para ordenar actualizaciones.

El `versionCode` nunca se reinicia ni disminuye. No se debe asumir que es igual al componente numérico de la etiqueta.

## 3. Proceso de construcción

### Verificaciones antes del lanzamiento
- Compilar la variante Release.
- Ejecutar pruebas unitarias y de integración que existan.
- Ejecutar pruebas de persistencia y migración de Room.
- Ejecutar comprobaciones de calidad y análisis estático.
- Verificar que el APK se instala y actualiza sobre la versión anterior.
- Verificar la firma del APK con `apksigner verify`.
- Generar SHA-256 del artefacto final.

### Automatización prevista
Para versiones Release estables, cuando la clave de firma esté configurada:
1. Las ramas de trabajo y Pull Requests ejecutarán compilación y pruebas sin secretos de firma.
2. La creación de una etiqueta `v*` iniciará el flujo de lanzamiento.
3. GitHub Actions construirá el APK Release desde el commit etiquetado.
4. El trabajo de Release firmará el APK, comprobará la firma y generará `SHA256SUMS.txt`.
5. Preparará un GitHub Release en borrador con changelog y archivos adjuntos.
6. El propietario revisará el borrador y solo entonces publicará la versión.

El flujo debe ejecutarse desde un tag revisado y permitir que un Release fallido se detenga sin publicar un APK.

## 4. Archivos adjuntos de cada versión

Como canal directo para instalar en un teléfono Android, la entrega principal será un APK firmado. El Android App Bundle no sustituye al APK instalable directamente fuera de una tienda.

Activos propuestos:
- `Prisma-vX.Y.Z.apk`: APK firmado.
- `SHA256SUMS.txt`: checksum del APK.
- `CHANGELOG.md` o notas equivalentes dentro de la descripción del Release.
- Opcional: `release-info.txt` con etiqueta, commit, versionCode, versionName, minSdk y fecha de construcción.

No adjuntar keystores, claves API, tokens, bases de datos personales ni archivos de perfil.

## 5. Firma y protección de la clave

Android exige que los APK estén firmados digitalmente y que la firma coincida para instalar una actualización sobre una instalación existente.

- Crear una clave de firma Release específica de Prisma.
- Mantener una copia de respaldo cifrada fuera de GitHub.
- No incluir el archivo `.jks` o `.keystore` en el repositorio.
- Guardar el keystore codificado y sus contraseñas solo en GitHub Actions Secrets o en un Environment protegido, una vez configurados.
- No exponer secretos a ejecuciones de Pull Request procedentes de forks.
- Limitar los permisos del trabajo de publicación al mínimo necesario.
- Verificar cada APK firmado antes de adjuntarlo.

Perder la clave de firma puede impedir actualizar instalaciones existentes con el mismo identificador de aplicación. Su respaldo es una responsabilidad crítica.

## 6. Changelog

Mantener un `CHANGELOG.md` en el repositorio, con secciones:
- Added.
- Changed.
- Fixed.
- Security.
- Removed.

Las notas de GitHub Releases deben ser más útiles que un listado de commits:
- describir el cambio desde la perspectiva del usuario;
- indicar correcciones importantes;
- identificar cambios de datos o migraciones;
- documentar problemas conocidos;
- incluir pasos de actualización o recuperación cuando sean necesarios.

Se combinarán notas generadas automáticamente por GitHub con revisión humana. La configuración de categorías se mantiene en `.github/release.yml`.

## 7. Calidad y trazabilidad

Cada Release debe poder relacionarse con:
- una etiqueta Git inmutable para ese lanzamiento;
- el commit fuente;
- la ejecución de GitHub Actions;
- el APK firmado;
- el checksum;
- los resultados de pruebas.

No reemplazar silenciosamente los activos de una versión publicada. Si un APK necesita corrección, crear una versión nueva con `versionCode` superior y changelog que explique el problema.

## 8. Visibilidad pública

El repositorio Prisma es público. Por ello, las notas de los Releases y los archivos adjuntos de un GitHub Release también podrán ser vistos y descargados por cualquier persona con acceso de lectura al repositorio. La descarga de APKs de evaluación mediante artefactos de Actions está solicitada por el propietario. La publicación del primer GitHub Release público de distribución sigue requiriendo aprobación expresa.

Prisma seguirá siendo una aplicación de uso personal y no comercial; la existencia de un canal público de Releases no debe llevar a añadir monetización ni funciones multiusuario.

## 9. Estado actual

- Existe el proyecto Android en `feature/android-prototype-v0.1`.
- GitHub Actions ejecuta `testDebugUnitTest`, `lintDebug` y `assembleDebug`; se ha generado un APK debug como artefacto temporal descargable.
- El APK debug sirve para evaluar el prototipo desde el teléfono; no es un Release estable ni tiene firma de distribución propia.
- No existe aún un GitHub Release ni una clave de firma Release estable.
- La automatización de publicación Release queda pendiente hasta definir y proteger la clave estable, validar persistencia/migraciones y cumplir los criterios del PRD.
- La descarga e instalación móvil se describe en `GITHUB_MOBILE_WORKFLOW.md`.

## 10. Referencias oficiales

- GitHub Releases: https://docs.github.com/en/repositories/releasing-projects-on-github/about-releases
- Crear y administrar Releases: https://docs.github.com/en/repositories/releasing-projects-on-github/managing-releases-in-a-repository
- Notas de lanzamiento automáticas y `.github/release.yml`: https://docs.github.com/en/repositories/releasing-projects-on-github/automatically-generated-release-notes
- Eventos de GitHub Actions: https://docs.github.com/en/actions/reference/workflows-and-actions/events-that-trigger-workflows
- Secrets de GitHub Actions: https://docs.github.com/en/actions/how-tos/write-workflows/choose-what-workflows-do/use-secrets
- Firma de Android: https://developer.android.com/studio/publish/app-signing
- Verificación de APK: https://developer.android.com/tools/apksigner
- Versionado Android: https://developer.android.com/studio/publish/versioning
