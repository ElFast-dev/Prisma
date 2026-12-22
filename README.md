# Prisma

Aplicación Android de código abierto y gratuita. El producto se encuentra en fase de definición; este repositorio incluye ahora una base técnica mínima para poder compilar y probar la aplicación.

## Identidad Android

- Nombre: **Prisma**
- `applicationId`: `com.jcw.prisma`
- `namespace`: `com.jcw.prisma`
- Primera versión configurada: `0.1.0-alpha.1`
- `versionCode` inicial: `1`

El identificador Android fue aprobado por el director y debe conservarse después de la primera distribución.

## Herramientas

- JDK 17
- Android SDK Platform 37 Preview (solo para compileSdk)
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

## SDK de compilación y compatibilidad mínima

`compileSdk = 37` se utiliza provisionalmente porque las versiones actuales de Compose seleccionadas exigen compilar contra API 37 o posterior. `targetSdk = 36` permanece en Android 16 estable para no activar todavía los cambios de comportamiento de Android 17. La vista previa de API 37 se utiliza solo en tiempo de compilación; se revisará cuando Android 17 tenga un SDK estable.



El valor actual de `minSdk = 21` es **provisional**, utilizado únicamente para levantar y compilar el esqueleto de Compose. La decisión definitiva de versiones mínimas de Android y dispositivos soportados permanece pendiente en DEC-021 del PRD. No debe interpretarse como política de soporte del producto.

## Firma y publicaciones

La clave de publicación PKCS12 del director permanece fuera del repositorio. Esta base todavía no configura firma de release ni publica APK firmados. El workflow de CI solo compila el APK debug; no recibe secretos y no utiliza la clave privada.

La firma de release y la automatización de GitHub Releases permanecen como propuesta TEC-002, pendiente de aprobación y de su implementación posterior.

## Estado funcional

La pantalla actual solo muestra el nombre Prisma como comprobación técnica de inicio. No implementa las pantallas, interacciones ni funciones de producto descritas como IDEA en el PRD. La identidad visual definitiva también permanece pendiente de definición.
