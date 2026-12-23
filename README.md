# Prisma

Aplicación Android de código abierto y gratuita. El repositorio contiene la navegación principal y el acceso a Ajustes → Apariencia, con compilación de depuración automatizada. La revisión visual y funcional final corresponde al director en su teléfono.

## Identidad Android

- Nombre: **Prisma**
- `applicationId`: `com.jcw.prisma`
- `namespace`: `com.jcw.prisma`
- Primera versión configurada: `0.1.0-alpha.1`
- `versionCode` inicial: `1`

El identificador Android fue aprobado por el director y debe conservarse después de la primera distribución.

## Herramientas

- JDK 17
- Android SDK Platform 37.2 (Android 17 QPR2)
- Android SDK Build Tools 37.0.0
- Gradle Wrapper 9.8.1
- Android Gradle Plugin 9.4.1
- Kotlin 2.5.0
- Jetpack Compose

Las versiones se mantienen dentro de la matriz de compatibilidad publicada por Kotlin para Kotlin 2.5.0 y Android Gradle Plugin 9.4.1.

## Compilación local

Con JDK 17 y Android SDK instalados:

```sh
./gradlew :app:assembleDebug
```

El APK de depuración se genera en:

```
app/build/outputs/apk/debug/app-debug.apk
```

## Descargar el APK de depuración para probar en tu teléfono

Cada compilación correcta de GitHub Actions sube el archivo `app-debug.apk` como artefacto temporal con el nombre `Prisma-debug-<commit>`. Se conserva durante **14 días** y no es un GitHub Release.

1. Abre [GitHub Actions — Android CI](https://github.com/ElFast-dev/Prisma/actions/workflows/android-ci.yml).
2. Selecciona la ejecución más reciente que haya terminado correctamente en `main`.
3. En la sección **Artifacts**, descarga `Prisma-debug-<commit>`.
4. Descomprime el ZIP y localiza `app-debug.apk`.
5. Copia el APK al teléfono e instálalo. Android puede pedir autorización para instalar aplicaciones desde el origen que hayas utilizado para abrirlo.

Este APK utiliza la firma de depuración automática de Android. Sirve para la revisión personal del director; no es el APK oficial firmado con la clave privada de publicación y no debe tratarse como una versión distribuible.

## SDK de compilación y compatibilidad mínima

`compileSdk` usa Android 17 QPR2 (API 37.2), porque las versiones actuales de Compose seleccionadas exigen compilar contra API 37 o posterior. `targetSdk = 36` permanece en Android 16; QPR2 no añade cambios de comportamiento condicionados por target SDK, aunque sí tiene algunos cambios de ejecución que se aplican a todas las apps y deberán revisarse antes de publicar.

El `minSdk = 23` actual es **provisional** y responde al requisito de AndroidX Compose Animation 1.12.1, que declara mínimo API 23. No es todavía una decisión de soporte del producto. La versión mínima de Android y los dispositivos soportados permanecen pendientes en DEC-021 del PRD. No se debe rebajar el valor de minSdk sin cambiar antes a versiones de dependencias compatibles y verificar el resultado.

## Firma y publicaciones

La clave de publicación PKCS12 del director permanece fuera del repositorio. Esta base todavía no configura firma de release ni publica APK firmados. El workflow de CI solo compila el APK debug; no recibe secretos y no utiliza la clave privada.

La firma de release y la automatización de GitHub Releases permanecen como propuesta TEC-002, pendiente de aprobación y de su implementación posterior.

## Estado funcional

La navegación principal entre **Personal**, **Inicio** y **Buscar** está implementada y fue validada manualmente por el director en su teléfono. Los tres destinos siguen mostrando contenido provisional; la biblioteca, los carruseles, el campo de búsqueda, los filtros y las fichas no están implementados.

En **Buscar**, el icono de engranaje de la zona superior abre **Ajustes**. La pantalla principal de Ajustes muestra únicamente la entrada **Apariencia**; al abrirla se accede a su propia pantalla, con tres opciones excluyentes: Automático (sigue el tema de Android), Obsidiana (oscuro) y Cuarzo (claro). Automático es el valor inicial; la preferencia se guarda localmente con Preferences DataStore. La pantalla de inicio de Android se mantiene visible hasta cargar esa preferencia, para que la primera interfaz ya aparezca con el tema guardado. El director confirmó el 2026-12-22 que instaló y validó esta versión en su teléfono, incluida la ausencia del destello negro al iniciar con Cuarzo. La paleta cromática **Océano** está integrada: Cuarzo conserva su esquema claro y Obsidiana utiliza ahora una escala neutral de grises con fondo `#121212`, superficies desde `#1A1A1A` hasta `#303030` y texto claro. Los acentos azul océano, cian y coral se mantienen en los componentes. Los esquemas Material 3 y los tokens semánticos están centralizados en `PrismaColors.kt` y seleccionados por `PrismaTheme.kt`. La nueva revisión de Obsidiana se compiló correctamente en CI #30 y su APK debug está disponible como artefacto; la validación visual y funcional final de ambas apariencias corresponde al director en su teléfono. Tipografía, formas, iconografía y estilo de componentes siguen pendientes de definición.

## Validación funcional

La validación visual y funcional la realiza el director del producto en su propio dispositivo Android. El agente no inicia emuladores ni instala la app para probar su interfaz.

Comprobaciones de navegación y Apariencia realizadas y confirmadas por el director:
1. Se verificó que una instalación nueva abre en **Inicio** y conserva la píldora inferior con **Personal**, **Inicio** y **Buscar**.
2. Se comprobó que el engranaje aparece en la zona superior de **Buscar**.
3. El engranaje abre la pantalla principal de **Ajustes**, con la entrada **Apariencia**.
4. Al abrir **Apariencia**, aparecen Automático, Obsidiana y Cuarzo dentro de su propia pantalla.
5. Las tres opciones aplican el modo correspondiente y la selección se conserva al reiniciar.
6. Con Cuarzo seleccionado, Prisma vuelve a abrir directamente en tema claro, sin destello negro.
7. Automático sigue los cambios del tema claro/oscuro de Android.
8. Atrás desde Apariencia regresa a Ajustes y Atrás desde Ajustes regresa a Buscar.

Comprobaciones pendientes de la paleta Océano, a realizar por el director:
1. Probar Automático con Android en claro y oscuro.
2. Probar Obsidiana con Android en claro y oscuro; Prisma debe permanecer oscuro.
3. Probar Cuarzo con Android en claro y oscuro; Prisma debe permanecer claro.
4. Revisar los colores de la píldora de navegación, las barras del sistema, fondos, superficies, texto y controles existentes.
5. Comprobar que las imágenes y carátulas no reciben tintes ni filtros de la paleta.
6. Confirmar que no aparecen colores dinámicos de Android ni tonalidades ajenas a Océano.
7. Revisar que el contraste y la legibilidad se mantienen en ambas apariencias.


El CI valida el Gradle Wrapper, compila el APK debug con `./gradlew :app:assembleDebug` y lo sube como artefacto descargable por 14 días; no arranca emuladores ni ejecuta pruebas instrumentadas.

La firma de release y la publicación siguen fuera del alcance de este incremento.
