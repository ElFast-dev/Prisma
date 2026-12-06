# Prisma — visión y requisitos del producto

**Estado:** borrador inicial basado en los requisitos comunicados por la dirección del proyecto.  
**Producto:** aplicación audiovisual nativa para Android, de uso exclusivamente personal y no comercial.  
**Dispositivos:** teléfonos y tablets Android.  
**Lenguaje y UI:** Kotlin y Jetpack Compose.  
**Motor diferencial:** Espectro.

## 1. Visión

Prisma debe convertirse en un espacio audiovisual personal que comprenda progresivamente los gustos de su usuario. No es solo un catálogo ni un clon de una base de datos cinematográfica: el valor principal está en conectar el catálogo con el historial, las preferencias y el descubrimiento personalizado.

## 2. Principios del producto

1. **Uso personal y no comercial:** Prisma se construye para el uso privado de su propietario. No es un producto comercial ni una plataforma multiusuario; no añadir funciones de monetización, cuentas de terceros o administración comercial.
2. **Local-First:** la biblioteca, listas, calificaciones, visionados, preferencias y aprendizaje personal deben residir localmente.
3. **Aprendizaje pasivo:** Espectro mejora mientras el usuario utiliza Prisma. No debe exigir trabajo específico de entrenamiento.
4. **Privacidad por defecto:** el historial audiovisual y el perfil de gustos son información personal.
5. **Resiliencia:** la indisponibilidad de TMDB no debe impedir consultar ni gestionar los datos ya guardados.
6. **Diseño coherente:** la interfaz tendrá un sistema visual propio, consistente entre pantallas.

## 3. Plataforma y alcance

- Prisma será una aplicación **Android nativa**, desarrollada en Kotlin.
- El alcance de dispositivos incluye **teléfonos y tablets Android**.
- No se desarrollarán versiones para iOS, escritorio ni web como parte del alcance acordado.
- La experiencia deberá ser adaptable: no basta con ampliar una interfaz de teléfono; las distribuciones deben aprovechar adecuadamente el espacio de una tablet.
- El uso previsto es exclusivamente personal y no comercial. Prisma no se diseñará como producto para terceros ni como servicio multiusuario; la visibilidad pública del código fuente en GitHub es independiente de ese uso personal. Cualquier distribución operativa a otras personas requeriría una decisión expresa.
- El repositorio de código puede servir como espacio de desarrollo y documentación, pero no debe contener datos personales, historial, claves ni información privada del propietario.

## 4. Espectro

### Objetivo

Aprender las preferencias personales para:
- seleccionar y ordenar recomendaciones;
- descubrir afinidades no evidentes;
- estimar una calificación probable de 1 a 10 estrellas;
- mejorar sus predicciones conforme se acumula actividad útil.

### Señales de aprendizaje

**Explícitas:** calificaciones y otras preferencias que el usuario decida expresar.  
**Implícitas:** visionados, repeticiones, contenido pendiente, navegación y otras interacciones disponibles dentro de Prisma.

La interpretación de las señales debe ser prudente. Por ejemplo, abrir una ficha no demuestra por sí solo que una película guste. El modelo debe distinguir interés, intención de ver y satisfacción observada.

### Requisitos de diseño algorítmico

- El aprendizaje no debe bloquear la experiencia ni exigir cuestionarios.
- Las señales y el perfil personal permanecerán localmente en la primera arquitectura.
- Debe distinguirse entre datos observados, inferencias y predicciones.
- Las predicciones deben poder evaluarse frente a futuras calificaciones reales.
- El algoritmo debe tolerar historial escaso, gustos cambiantes y datos incompletos.
- La arquitectura debe permitir sustituir o combinar estrategias de recomendación sin rehacer la aplicación.

El algoritmo concreto, sus pesos, su estrategia de evaluación y el modelo de datos todavía no están definidos.

## 5. Pantalla principal — Feed

### Requisitos confirmados

- La píldora de navegación o selección debe flotar visualmente, sin un cuadrado o contenedor visible debajo.
- No mostrar el encabezado «Películas populares».
- No mostrar un botón de recarga en el feed.
- No mostrar botones fijos «Películas» y «Series» en el feed; estos controles se trasladan a los filtros.
- Búsqueda, filtros y ajustes deben formar una única barra integrada: campo de búsqueda seguido de los controles de filtros y ajustes.
- El feed debe priorizar el descubrimiento y las recomendaciones.

### Pendiente de definición

- Diseño exacto de la tarjeta de contenido.
- Comportamiento de desplazamiento y paginación.
- Criterios de ordenación y diversidad de Espectro.
- Estados de carga, error, vacío y modo sin conexión.
- Filtros disponibles y combinables.

## 6. Ficha de película o serie

### Cabecera visual

- Imagen horizontal a todo el ancho, en la parte superior.
- Flecha de regreso semitransparente, superpuesta arriba a la izquierda.
- Menú de tres puntos verticales arriba a la derecha.
- El menú ofrece:
  - **Listas:** añadir directamente a una lista personal existente.
  - **Colecciones:** consultar películas relacionadas de una saga o colección.
- El título principal aparece abajo a la izquierda sobre la imagen, en el idioma seleccionado en Ajustes.
- Debajo aparece el título original en menor tamaño.

### Información

Debajo de la imagen, mostrar en una línea:
- fecha de estreno;
- país de origen mediante código ISO 3166-1 alfa-2 entre paréntesis;
- duración o duración del episodio cuando corresponda;
- géneros.

En una segunda línea, con menor jerarquía, mostrar el estado del contenido (estrenada, en postproducción, planificada, etc.).

### Acciones de biblioteca y visionado

En una sola línea:
- **Añadir a vistas**
- **Pendientes**

**Pendientes:** agrega el título a la lista Pendientes.

**Añadir a vistas:** abre tres opciones:
1. **Ahora:** registrar como visto en la fecha actual del dispositivo.
2. **Día de estreno:** registrar con la fecha de estreno original, sin limitar la elección a una región.
3. **Seleccionar fecha:** permitir elegir manualmente una fecha.

La ventana incluye un botón **Cancelar**, que no modifica datos.

Después de registrar un visionado:
- desaparece el botón Pendientes;
- «Añadir a vistas» cambia a «Añadido a vistas»;
- se muestra debajo la fecha del último visionado.

El modelo de datos deberá conservar el historial de visionados, no solo una fecha única, para permitir repeticiones y estadísticas futuras.

### Sinopsis y acciones

- La sinopsis aparece debajo de las acciones de biblioteca.
- Si es extensa, se muestra inicialmente contraída y se expande al pulsarla.
- Acciones principales: **Clasificar**, **Dónde ver**, **Tráiler** y **Visionados**, además de otras acciones que se definan posteriormente.

### Reparto y equipo

- Sección titulada **Reparto y equipo**.
- Carrusel de personas con imágenes.
- Acciones para abrir las listas de **Dirección**, **Escritores** y **Música**.
- Cada persona debe disponer de una ficha propia.

### Descubrimiento relacionado

Al final de la ficha, sección **También podría gustarte**:
- si la ficha es una película, recomendar películas;
- si la ficha es una serie, recomendar series.

## 7. Funciones personales previstas

- Biblioteca de visionados con historial y fechas.
- Lista Pendientes.
- Listas personalizadas.
- Colecciones y sagas.
- Clasificaciones personales.
- Fichas de películas, series y profesionales.
- Búsqueda y filtros.
- Disponibilidad de streaming.
- Tráilers.
- Recomendaciones de Espectro.

La organización de navegación general y las pantallas de biblioteca, listas, filtros y ajustes quedan pendientes de diseño.

## 8. TMDB

- TMDB será la fuente externa de metadatos audiovisuales, imágenes y datos de disponibilidad.
- Cada instalación debe permitir introducir su propia clave API personal desde Ajustes.
- La clave de TMDB no se incluirá en el código ni en el repositorio público.
- La aplicación debe conservar localmente los metadatos e imágenes ya obtenidos, de acuerdo con las condiciones de autorización comunicadas para este proyecto.
- Debe gestionar errores, límites de consultas y caídas temporales sin perder datos personales ni bloquear la biblioteca local.

**Condiciones de uso comunicadas por la dirección del proyecto:** se ha confirmado una autorización específica de TMDB que permite la distribución pública gratuita prevista, la caché de metadatos e imágenes y las condiciones de atribución descritas por el propietario del proyecto. La documentación privada de esa autorización no debe publicarse en este repositorio.

## 9. Identidad visual conocida

- Fondo principal: `#121212`.
- Color de identidad: azul.
- La paleta completa todavía debe diseñarse y aprobarse.
- La identidad debe ser cinematográfica, cuidada y coherente, no una plantilla genérica.

## 10. Requisitos no funcionales

- Funcionamiento local de las funciones esenciales.
- Conservación segura de los datos personales.
- Integridad del historial y de las listas.
- Tolerancia a pérdida de conexión y errores de TMDB.
- Carga eficiente de imágenes y contenido.
- Interfaz clara, consistente y adaptable específicamente a teléfonos y tablets Android.
- Ausencia de telemetría o seguimiento innecesario.
- Migraciones de base de datos controladas y copias de seguridad consideradas desde el diseño.

## 11. Decisiones pendientes antes del desarrollo

1. Concepto visual definitivo del Feed, navegación y ficha.
2. Paleta azul completa y sistema tipográfico.
3. Estructura de navegación y adaptación entre teléfonos y tablets.
4. Modelo local de películas, series, listas, visionados, personas y señales de Espectro.
5. Alcance y comportamiento de clasificación.
6. Diseño de filtros y ajustes.
7. Versión inicial de Espectro y método para medir su calidad.
8. Detalles de la organización y licencia del repositorio, sin convertir la aplicación en un producto comercial.
