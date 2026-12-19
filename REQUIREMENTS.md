# Requisitos de Prisma

## Requisitos funcionales aprobados

- Navegación principal entre Personal, Inicio y Descubrir.
- Temas Obsidiana y Cuarzo.
- Selección automática del tema según Android cuando la preferencia sea Sistema.
- Selección manual de cada tema.
- Credencial TMDB individual por usuario.
- Compatibilidad con API Read Access Token y API Key v3.
- Validación de credencial contra el endpoint de configuración de TMDB.
- Almacenamiento cifrado local de la credencial.
- Posibilidad de sustituir o eliminar la credencial.
- No almacenar credenciales en código fuente, registros ni servidores propios.

## Requisitos no funcionales

- Android nativo.
- Jetpack Compose.
- Arquitectura local-first.
- Sin cuenta de Prisma obligatoria.
- Sin backend propio obligatorio.
- Permisos mínimos.
- Comunicaciones HTTPS.
- No exponer credenciales en mensajes de error.
- Interfaz adaptable a anchuras y tamaños de pantalla diferentes.
- La navegación básica no debe depender de la disponibilidad de TMDB.

## Datos personales

- Los datos privados de cada usuario deben mantenerse separados.
- El perfil de evaluación de Espectro no debe incorporarse a valores predeterminados.
- El perfil de evaluación no debe incluirse en APK/AAB de producción.

## Configuración inicial de versión

- versionName: 0.1.0.
- versionCode: 1.
- La configuración no implica que exista todavía una entrega instalable.
