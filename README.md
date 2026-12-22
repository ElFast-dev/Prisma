# Prisma

Aplicación Android de código abierto y gratuita. El repositorio contiene una base técnica y el primer bloque funcional aprobado de navegación, con compilación de depuración automatizada.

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

La navegación principal entre **Personal**, **Inicio** y **Buscar** está implementada y fue validada manualmente por el director en su teléfono. Los tres destinos muestran todavía un título provisional; la biblioteca, los carruseles, la búsqueda y las fichas no están implementados.

Está aprobada, pero aún pendiente de implementación, la subsección **Ajustes → Apariencia** con tres opciones: Automático (sigue el tema de Android), Obsidiana (oscuro) y Cuarzo (claro). Automático será el valor inicial y la selección se guardará localmente. Las paletas, tipografía y detalles visuales de los temas siguen pendientes de definición.

## Validación funcional

La validación visual y funcional la realiza el director del producto en su propio dispositivo Android. El agente no inicia emuladores ni instala la app para probar su interfaz.

Para revisar la navegación aprobada:
1. Comprueba que una instalación nueva abre en **Inicio**.
2. Comprueba que la píldora inferior muestra **Personal**, **Inicio** y **Buscar**, en ese orden.
3. Selecciona los tres destinos y verifica que cambia el título provisional y que la píldora permanece visible.

El CI valida el Gradle Wrapper, compila el APK debug con `./gradlew :app:assembleDebug` y lo sube como artefacto descargable por 14 días; no arranca emuladores ni ejecuta pruebas instrumentadas.

La firma de release y la publicación siguen fuera del alcance de este incremento.
