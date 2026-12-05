# GitHub Actions

El workflow `android-ci.yml` ejecuta lint, pruebas unitarias y empaquetado debug en cada push a main y en cada pull request dirigido a main.

La integración provisiona JDK 17 y Gradle 9.5.0. Se utiliza AGP 9.3.1, que requiere Gradle 9.5.0 y soporta Android API 37. KSP y Compose están versionados en el catálogo central.

El Gradle Wrapper aún no forma parte de esta primera base. Se incorporará una vez generado desde una distribución oficial y verificado mediante el checksum publicado por Gradle.

Las Releases no se publican automáticamente desde cada push. La publicación se añadirá cuando exista un build release firmado y un proceso de versionado aprobado.
