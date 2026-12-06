# Prisma — estándar obligatorio para propuestas visuales

**Estado:** instrucción de diseño confirmada por el propietario.  
**Aplicación:** todos los conceptos visuales, pantallas, componentes y revisiones de UX/UI de Prisma.

## 1. Regla principal

Los diseños conceptuales se presentan como maquetas visuales renderizadas directamente en el chat.

No entregar como diseño conceptual:
- diagramas ASCII;
- cajas y bordes hechos con caracteres Unicode;
- bloques de código que simulen pantallas;
- tablas que intenten representar una distribución visual;
- párrafos que solo describan cómo se vería la pantalla.

La documentación textual puede especificar comportamiento, contenido, estados y criterios de aceptación, pero no sustituye la maqueta visual.

## 2. Qué debe poder evaluarse visualmente

Cada maqueta debe permitir valorar:
- composición y distribución real;
- jerarquía visual;
- paleta y contraste;
- tipografía y escala;
- espaciado, radios y superficies;
- iconos y controles;
- estados seleccionado, inactivo, deshabilitado, vacío y error cuando correspondan;
- comportamiento a diferentes tamaños de teléfono;
- relación con el sistema visual Cine nocturno editorial.

## 3. Método de iteración

1. Presentar la maqueta visual, no una explicación previa de cómo podría verse.
2. Explicar brevemente qué decisiones visuales se están probando.
3. Recibir la evaluación del propietario.
4. Modificar el diseño conservando los elementos aprobados.
5. Volver a mostrar la maqueta actualizada.
6. Solo después de la aprobación, convertirla en especificación visual y código de Compose.

## 4. Separación entre maqueta y producción

Una maqueta renderizada en el chat sirve para evaluar la dirección visual y la organización. No equivale a una pantalla implementada en Compose ni demuestra que las interacciones estén conectadas.

La implementación deberá reproducir el diseño aprobado en Jetpack Compose y someterse a pruebas en teléfonos Android.

## 6. Restricciones de contenido y navegación

- No agregar títulos de pantalla redundantes «Inicio» o «Descubrir»; la selección de la navegación principal ya indica el destino.
- No añadir una cabecera de marca encima de la barra de búsqueda en esas pantallas.
- Prisma no es un reproductor: no presentar CTA «Ver película», «Ver serie», «Reproducir» ni equivalentes.
- Las maquetas de la ficha deben conservar literalmente el orden y la disposición indicados por el propietario. No mover acciones, no convertir filas en cuadrículas y no insertar preguntas o textos explicativos sin necesidad.
- El diálogo Clasificar no lleva la frase «¿Cuánto te ha gustado esta película?» ni otras preguntas introductorias.

## 5. Identidad

- Fondo base: `#121212`.
- Acento: azul, con tonos secundarios definidos en el sistema visual final.
- Dirección: Cine nocturno editorial.
- Evitar apariencia de dashboard administrativo genérico.
- La navegación de tres destinos debe conservar su píldora flotante sin placa rectangular.
- Los destinos secundarios no muestran la píldora.
