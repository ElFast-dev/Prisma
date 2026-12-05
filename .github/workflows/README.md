# GitHub Actions

El workflow `android-ci.yml` ejecuta lint, pruebas unitarias y empaquetado debug en cada push a main y en cada pull request hacia main.

La integración provisiona Gradle 8.13 mediante `gradle/actions/setup-gradle`. El Gradle Wrapper aún no forma parte de esta primera base; se incorporará una vez generado desde una distribución oficial y verificado mediante el checksum publicado por Gradle.

Las Releases no se publican automáticamente desde cada push. La publicación se añadirá cuando exista un build release firmado y un proceso de versionado aprobado.
