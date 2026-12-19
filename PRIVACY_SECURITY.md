# Privacidad y seguridad de Prisma

## Modelo de datos

Prisma se diseña como aplicación local-first. La biblioteca, las valoraciones, el historial y el perfil de preferencias son datos personales del usuario y permanecen en el dispositivo.

## Credenciales TMDB

- Cada persona proporciona su propia credencial.
- La credencial se valida directamente con TMDB.
- Solo se almacena después de una validación satisfactoria.
- Se cifra con AES-GCM.
- La clave criptográfica se genera y conserva en Android Keystore.
- No se registra en logs.
- No se incluye en el código fuente ni en el repositorio.
- No se envía a un backend de Prisma.

## Transporte y permisos

Las solicitudes a TMDB utilizan HTTPS. El manifiesto deshabilita tráfico HTTP en claro. La primera versión solicita únicamente acceso a Internet para validar la credencial y comunicarse con el catálogo.

## Perfil de evaluación de Espectro

El archivo `tools/espectro/evaluation-profile.json` contiene información cinematográfica personal real. El propietario autorizó expresamente su inclusión en este repositorio público para desarrollar y evaluar Prisma.

Al ser público el repositorio, el archivo es visible y descargable por cualquiera. No se trata como secreto de GitHub, pero debe mantenerse separado de los recursos de producción y no debe empaquetarse en APK/AAB.

Las pruebas generales deben utilizar perfiles sintéticos. El perfil real solo sirve para evaluación individual autorizada.

## Copias de seguridad

La copia automática Android está deshabilitada en el manifiesto para evitar restaurar una credencial cifrada sin su clave Keystore. La portabilidad de biblioteca se diseñará mediante exportación/importación local.

## Distribución

Antes de una publicación habrá que revisar la política de privacidad, las declaraciones de datos de Google Play y las condiciones de TMDB vigentes. No se declara cumplimiento legal ni aprobación de Google Play.
