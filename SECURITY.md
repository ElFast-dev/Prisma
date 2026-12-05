# Seguridad de Prisma

Prisma está diseñada para conservar la biblioteca y el perfil cinematográfico en el dispositivo. La seguridad y la privacidad forman parte de la arquitectura, no son tareas posteriores.

## Información sensible

Nunca publiques ni incluyas en commits:

- API Keys o API Read Access Tokens de TMDB.
- Contraseñas, tokens, cookies o credenciales.
- Archivos de firma Android (`*.jks`, `*.keystore`) ni sus contraseñas.
- Copias de la base de datos personal, exportaciones o diagnósticos que identifiquen al usuario.
- Comunicaciones privadas de autorización recibidas de terceros.

Las credenciales de TMDB serán introducidas por cada usuario desde Ajustes y guardadas localmente con protección criptográfica respaldada por Android Keystore. No se incluirán en BuildConfig, recursos ni parámetros del repositorio.

## Diseño de privacidad

- La base de datos local será la fuente de verdad para los datos personales.
- No se introducirá telemetría ni analítica remota sin una decisión expresa.
- Espectro procesará las señales personales en el dispositivo.
- Los registros no deberán imprimir credenciales ni datos sensibles.
- Las exportaciones deberán ser explícitas y comprensibles para el usuario.

## Reportar una vulnerabilidad

No abras un issue público con credenciales, datos personales o detalles explotables. Utiliza la función privada de reporte de vulnerabilidades de GitHub si está habilitada para el repositorio; de lo contrario, contacta al propietario mediante un canal privado.

No se ha establecido un SLA de seguridad ni un programa de recompensas.
