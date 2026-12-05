# GitHub Actions

El workflow `android-ci.yml` ejecuta lint, pruebas unitarias y empaquetado debug en cada push a main y en cada pull request dirigido a main.

La integración provisiona JDK 17 y Android SDK Platform 37.1. El Gradle Wrapper fija Gradle 9.5.0 y verifica el SHA-256 de su distribución. `gradle/actions/setup-gradle` valida el Wrapper, configura caché y evita depender de una instalación global de Gradle.

La CI no publica Releases automáticamente. La publicación se añadirá cuando exista un build release firmado y un proceso de versionado aprobado.
