# Prisma — Product Requirements Document (PRD)

**Documento central del producto · v0.6**  
**Estado:** base consolidada y documento vivo  
**Última actualización:** 8 de diciembre de 2026  
**Propietario y decisión final:** propietario de Prisma  
**Plataforma:** Android nativo, teléfonos exclusivamente  
**Repositorio:** https://github.com/ElFast-dev/Prisma

> Este documento define qué es Prisma, para quién se construye, qué debe hacer y cómo se acepta cada entrega. Es obligatorio consultarlo antes de diseñar, programar o cambiar comportamiento, datos, alcance o prioridades. Las especificaciones visuales y técnicas lo desarrollan; no lo sustituyen.

## 0. Gobierno del PRD

### 0.1 Fuente de verdad

1. Este PRD es la autoridad principal de alcance y requisitos.
2. Solo los requisitos marcados **Confirmado** expresan decisiones del propietario.
3. Las propuestas y exploraciones no se convierten automáticamente en requisitos.
4. PRODUCT_DISCOVERY_REGISTER.md clasifica lo claro, lo que hay que explorar y lo que conviene decidir más adelante.
5. DECISIONS_AND_OPEN_ITEMS.md mantiene el detalle de decisiones y preguntas abiertas.
6. Las especificaciones especializadas explican cómo se ve o cómo se construye una función. Si contradicen este PRD, no se implementa el cambio hasta reconciliar los documentos.
7. La documentación técnica no puede cambiar por sí sola el producto.

### 0.2 Dos estados independientes

**Certeza del requisito**
- **Confirmado:** definido por el propietario.
- **Propuesta:** solución sugerida, pendiente de revisión cuando cambie la experiencia.
- **Exploración:** alternativas por investigar o comparar visualmente.
- **Por decidir:** requiere elección explícita antes de cerrar el comportamiento.
- **Pospuesto:** fuera de la iteración actual, pero no necesariamente descartado.

**Estado de implementación**
- **No iniciado:** no hay código funcional.
- **Prototipo:** demostración, datos simulados o estado temporal.
- **Parcial:** parte funciona, pero no cumple todavía todo el requisito.
- **Implementado:** funciona con datos y servicios previstos.
- **Verificado en teléfono:** además, el propietario ha probado el flujo en un teléfono Android.

Una decisión confirmada no significa que esté implementada. Una pantalla de demostración tampoco convierte su comportamiento provisional en una decisión.

### 0.3 Regla antes de cualquier tarea

1. Consultar este PRD e identificar los requisitos afectados.
2. Revisar el registro de descubrimiento y la especificación relacionada.
3. Comprobar si la tarea está suficientemente definida.
4. Si falta una decisión importante, investigar y presentar alternativas concretas; no inventarla. Las tareas independientes pueden avanzar.
5. Actualizar el PRD cuando cambien alcance, aceptación o comportamiento.
6. Desarrollar y entregar desde GitHub. GitHub Actions compila; el propietario no necesita ordenador.
7. Generar un APK descargable para cada hito funcional que merezca evaluación.
8. Recibir feedback en este chat y registrar los cambios aceptados.

Las correcciones técnicas pequeñas que respetan requisitos confirmados no necesitan una aprobación independiente de producto.

## 1. Visión del producto

Prisma es una aplicación audiovisual privada para descubrir, organizar, clasificar y registrar películas y series. Su elemento diferencial es **Espectro**, un sistema personal que aprende de la actividad normal, mantiene perfiles separados para películas y series, recomienda títulos y estima qué calificación personal podría asignar el propietario.

Prisma no es un servicio de streaming ni un reproductor. No reproduce películas o episodios. Ayuda a descubrir, decidir qué ver, mantener una biblioteca, recordar visionados, organizar pendientes, planificar y comprender la evolución de los gustos.

La experiencia debe sentirse como una biblioteca cinematográfica personal, visual y cuidada; no como un catálogo genérico ni una red social.

## 2. Problema que resuelve

El propietario necesita un espacio único y privado para:
- descubrir películas y series sin mezclar sus perfiles;
- registrar qué ha visto, cuándo y cuántas veces;
- distinguir Vistas, Pendientes y listas personalizadas;
- organizar estrenos y planes de visionado;
- consultar fichas, profesionales y colecciones;
- descubrir afinidades y comprender sus patrones;
- conservar los datos localmente y utilizar las funciones personales sin conexión.

El valor de Prisma no es acumular fichas de catálogo. La biblioteca, el historial, las preferencias y Espectro deben trabajar con datos coherentes, sin confundir consumo, intención y satisfacción.

## 3. Usuario y contexto

### Usuario principal

Una persona propietaria. Prisma es privada y de uso personal. No requiere cuentas de terceros, perfiles sociales ni infraestructura multiusuario.

### Restricciones operativas confirmadas

- El propietario solo dispone de un teléfono para el flujo de trabajo y la prueba de la app.
- Todo el código, documentación, cambios, historial, revisiones y entregas se gestiona en el repositorio público de GitHub.
- No se debe exigir Android Studio, PC, Gradle local, Java, ADB ni compilación local.
- GitHub Actions compila el APK. El propietario lo descarga e instala directamente en su teléfono Android.
- La revisión del producto y el feedback se realizan en este chat.
- Prisma se desarrolla exclusivamente para teléfonos Android; no se crean versiones para tablets, iOS, web o escritorio.

### Uso y visibilidad

- Prisma es personal y no comercial.
- El repositorio de código es público.
- Código público no significa que claves, credenciales, bases de datos o datos personales deban ser públicos.
- La licencia de reutilización del código continúa pendiente.
- Los archivos publicados en GitHub Releases son públicos; se debe respetar el proceso de aprobación de publicaciones.

## 4. Principios no negociables

1. **Local-First:** datos personales y funciones esenciales locales.
2. **Privacidad:** no enviar historial, ratings, listas ni perfil de gustos a servidores remotos.
3. **Aprendizaje pasivo:** Espectro aprende del uso normal, sin cuestionarios ni tareas de entrenamiento.
4. **Separación:** películas y series tienen bibliotecas, perfiles y recomendaciones diferenciados; una secuencia mixta solo se contempla cuando el propietario la elige y existe orden verificado.
5. **Honestidad:** una predicción no es una nota real; un visionado no prueba satisfacción; abrir una ficha no demuestra gusto; ausencia de interacción no equivale a rechazo.
6. **Resiliencia:** la app sigue permitiendo gestionar datos locales aunque TMDB o Internet fallen.
7. **Fidelidad:** no cambiar arbitrariamente pantallas, orden, textos o acciones confirmadas.
8. **Calidad móvil:** probar flujos reales en teléfonos Android, no solo maquetas.
9. **Entrega frecuente:** trabajar en incrementos útiles y APKs evaluables; evitar ciclos interminables de documentación o pruebas.
10. **Simplicidad:** no añadir funciones sociales, comerciales, multiusuario o sincronización remota sin necesidad y aprobación.

## 5. Alcance y exclusiones

### Dentro del producto

Inicio, Descubrir, búsqueda, Filtros, fichas audiovisuales, Biblioteca, visionados, repeticiones, ratings personales, Listas, Calendario, planes de sagas, Perfil, logros privados, Espectro, TMDB, Ajustes y disponibilidad regional.

### Fuera del alcance confirmado

- Reproducir películas o episodios.
- Reemplazar plataformas de streaming.
- Cuentas públicas, seguidores, comentarios, reseñas sociales o rankings entre usuarios.
- Monetización, suscripciones de Prisma o publicidad propia.
- Servicio multiusuario o sincronización remota de datos personales.
- Aplicaciones para iOS, web, escritorio o tablets.
- Telemetría remota de comportamiento personal.

## 6. Navegación y experiencia global

### NAV-01 — Tres destinos raíz
**Certeza:** Confirmado · **Implementación:** Prototipo

Personal, Inicio (solo icono de casa) y Descubrir. Se muestran en una píldora flotante inferior sin placa rectangular externa. Solo aparece en estas raíces y se oculta al abrir una ficha o subsección. La app abre en Inicio.

### NAV-02 — Sin encabezados redundantes
**Certeza:** Confirmado · **Implementación:** Prototipo

Inicio y Descubrir no muestran títulos de pantalla redundantes ni cabecera de marca PRISMA encima de la barra. La navegación ya indica dónde está el usuario.

### NAV-03 — Barra integrada y búsqueda expandida
**Certeza:** Confirmado · **Implementación:** Prototipo

Inicio y Descubrir comparten una sola superficie horizontal de 48 dp con el orden:

[Buscar... (lupa)(Filtros)(Ajustes)]

Al tocar la barra, la búsqueda entra en modo activo: el cursor y el teclado quedan disponibles, la lupa situada a la izquierda del campo se convierte en X y debajo aparece «¿Qué estás buscando?» centrado, solo cuando no hay búsquedas recientes. Si existe historial, se muestra directamente el bloque de búsquedas recientes. Se pueden eliminar búsquedas por separado o borrar todo el historial.

Al escribir, los resultados incluyen películas y series, sin quedar limitados por el selector de tipo de la sección desde la que se abrió la búsqueda. Cada fila muestra, a la izquierda, un icono que distingue película/serie, el año, el título y un fragmento breve de sinopsis; la carátula queda a la derecha. Tocar una fila abre la ficha; no reproduce contenido. Al cerrar con X se vacía la consulta y se sale del modo de búsqueda.

La barra se oculta al desplazar el contenido hacia abajo y reaparece al desplazarlo hacia arriba.

### NAV-04 — Selectores locales flotantes
**Certeza:** Confirmado · **Implementación:** Prototipo

Biblioteca, Calendario y Perfil muestran una píldora flotante inferior con dos segmentos: «Películas» y «Series». No existe un tercer segmento ni un botón «+». La selección de cada destino es independiente y se conserva al salir y regresar. La píldora se oculta al desplazar hacia abajo y reaparece al desplazar hacia arriba.

Inicio y Descubrir mantienen sus filtros propios, independientes entre sí y de las secciones personales.

### NAV-05 — Elementos flotantes sensibles al desplazamiento
**Certeza:** Confirmado · **Implementación:** Prototipo

La barra de búsqueda y las píldoras flotantes desaparecen al desplazarse hacia abajo para despejar el contenido y vuelven a aparecer al desplazarse hacia arriba. El área de contenido conserva espacio inferior para que las últimas filas no queden detrás de la píldora.

## 6.1 Recorridos principales que el producto debe resolver

Estos recorridos describen resultados que el propietario debe poder completar. No fijan por sí mismos cada detalle de presentación no confirmado.

1. **Descubrir y guardar:** desde Inicio o Descubrir, elegir Películas o Series, buscar/filtrar, abrir una ficha y añadir el título a Pendientes. El título aparece en el tipo y estado correctos de Biblioteca.
2. **Registrar un visionado:** abrir la ficha, elegir Añadir a vistas y seleccionar Ahora, Día de estreno o fecha manual. Biblioteca refleja el estado correcto y muestra el último visionado.
3. **Repetir un visionado:** registrar otra visualización del mismo título. Biblioteca sigue mostrando un solo título; Visionados conserva cada evento y su fecha individual.
4. **Clasificar:** asignar una nota personal de 1 a 10 desde Clasificar. La nota permanece separada del voto TMDB y de la estimación de Espectro.
5. **Organizar una lista:** crear una lista, añadir uno o varios títulos existentes y poder abrir la lista para ver su contenido. El cambio no altera Vistas ni Pendientes.
6. **Planificar:** seleccionar una película, serie o saga, definir una secuencia y fechas. Calendario muestra el plan como plan; solo marcarlo como visto completa el flujo normal de visionado.
7. **Usar sin conexión:** abrir Prisma sin Internet y seguir consultando y gestionando la información personal ya guardada.
8. **Aprendizaje pasivo:** usar Prisma normalmente. Espectro mejora sus perfiles y recomendaciones sin pedir ejercicios de entrenamiento ni presentar inferencias débiles como certezas.

## 7. Requisitos funcionales

Prioridad: **P0** esencial para la primera versión útil; **P1** completa la experiencia; **P2** evolución posterior. Es una propuesta inicial de planificación de este PRD, no una nueva decisión del propietario. La prioridad no sustituye las dependencias ni la certeza.

### 7.1 Inicio y Descubrir

| ID | Requisito | Prioridad | Certeza | Implementación |
|---|---|---:|---|---|
| HOME-01 | Feed personalizado con una recomendación protagonista y carruseles; no un catálogo genérico de popularidad. | P0 | Confirmado | Prototipo |
| HOME-02 | Pulsar una recomendación abre su ficha. No existen «Ver película», «Ver serie», «Reproducir» ni acciones equivalentes. | P0 | Confirmado | Prototipo |
| HOME-03 | Si Prisma explica por qué recomienda un título, la explicación debe apoyarse en evidencia real y expresarse en lenguaje cotidiano; nunca se nombra ni se muestra el algoritmo. Con historial insuficiente se identifica una selección editorial, sin fingir personalización. | P0 | Confirmado | Parcial |
| HOME-04 | Número, orden y propósito de carruseles secundarios. | P1 | Exploración | No iniciado |
| DISC-01 | Cuadrícula vertical de carátulas sin títulos, años, notas ni descripciones debajo. | P0 | Confirmado | Prototipo |
| DISC-02 | Tres pósteres por fila como referencia; columnas adaptables al ancho y legibilidad del teléfono. | P0 | Confirmado | Prototipo |
| DISC-03 | Pulsar una carátula abre la ficha; Atrás restaura tipo, búsqueda, filtros y desplazamiento. | P0 | Confirmado | Parcial |
| DISC-04 | Ordenación y política de reaparición de vistos/pendientes. | P1 | Por decidir | No iniciado |
| HOME-05 | En Inicio, los pósteres se muestran sin título, fecha, nota ni metadatos dentro o debajo. Toda la información del título se consulta al abrir su ficha. | P0 | Confirmado | Parcial |

### 7.2 Búsqueda y Filtros

| ID | Requisito | Prioridad | Certeza | Implementación |
|---|---|---:|---|---|
| FIL-01 | Películas y Series son tipos distintos, de selección única en Filtros; no se mezclan por defecto. | P0 | Confirmado | Prototipo |
| FIL-02 | Los filtros se adaptan al tipo y usan catálogos de géneros separados. | P0 | Confirmado | Parcial |
| FIL-03 | Géneros, año/periodo, país de producción/origen e idioma original como conjunto inicial propuesto. | P1 | Propuesta | Parcial |
| FIL-04 | Editar filtros como borrador y aplicarlos explícitamente; cerrar descarta el borrador. | P1 | Propuesta | Parcial |
| FIL-05 | La combinación de valores de un campo y de distintos campos debe ser coherente entre UI y consulta. | P1 | Propuesta | No iniciado |
| FIL-06 | Cada destino conserva su propio tipo de contenido: Inicio, Descubrir, Biblioteca, Calendario y Perfil no comparten la selección. Cambiar uno no altera los demás. | P0 | Confirmado | Prototipo |
| FIL-07 | La búsqueda permite encontrar ambos tipos y muestra resultados en filas con tipo, año, título y fragmento de sinopsis a la izquierda y carátula a la derecha; conserva búsquedas recientes con controles para eliminarlas. | P0 | Confirmado | Prototipo |

### 7.3 Ficha audiovisual

La ficha conserva el orden definido por el propietario. No se reordena ni sustituye por conveniencia.

| ID | Requisito | Prioridad | Certeza | Implementación |
|---|---|---:|---|---|
| DET-01 | Cabecera panorámica horizontal a todo el ancho; flecha semitransparente arriba izquierda y menú de tres puntos arriba derecha. | P0 | Confirmado | Prototipo |
| DET-02 | Título localizado abajo a la izquierda; debajo, título original en menor jerarquía. | P0 | Confirmado | Prototipo |
| DET-03 | Fecha, código país ISO, duración y géneros en una sola línea; estado en letra pequeña debajo. | P0 | Confirmado | Prototipo |
| DET-04 | Debajo: «Añadir a vistas» y «Pendientes» juntos, en ese orden. | P0 | Confirmado | Prototipo |
| DET-05 | Pendientes añade el estado Pendiente a Biblioteca; no crea una lista personalizada. | P0 | Confirmado | Prototipo |
| DET-06 | Añadir a vistas (o Agregar visionado) ofrece Ahora, Día de estreno, Seleccionar fecha y Cancelar. Ahora usa fecha local; estreno usa fecha original; Cancelar no modifica datos. | P0 | Confirmado | Prototipo |
| DET-07 | Sin visionados muestra «AÑADIR A VISTAS» y «PENDIENTES»/«EN PENDIENTES»; Pendientes se puede quitar desde el mismo botón. Con al menos un visionado muestra «AGREGAR VISIONADO (N)» y debajo, centrado y pequeño, «Último visionado: fecha». Los rótulos de acción/estado están en mayúsculas. | P0 | Confirmado | Prototipo |
| DET-08 | Sinopsis debajo de las acciones de Biblioteca, expandible si es larga. | P0 | Confirmado | Prototipo |
| DET-09 | Después de sinopsis, una fila con Clasificar, Dónde ver, Tráiler y Visionados, en ese orden. Si no cabe, desplazar horizontalmente; nunca dividir en filas. | P0 | Confirmado | Prototipo |
| DET-10 | Menú contextual: Listas añade a listas existentes; Colecciones abre la saga si hay asociación válida. No mostrar acciones vacías. | P1 | Confirmado | Parcial |
| DET-11 | Reparto y equipo después de las acciones, carrusel de personas y accesos Dirección, Escritores y Música. | P1 | Confirmado | Prototipo |
| DET-12 | También podría gustarte al final; películas recomiendan películas y series recomiendan series. | P1 | Confirmado | Prototipo |
| DET-13 | Clasificar usa nota personal 1–10; muestra todas las diez estrellas en una única línea visible, con valor numérico centrado encima. Sin desplazamiento horizontal ni preguntas introductorias. | P0 | Confirmado | Parcial |
| DET-19 | La nota global de un título es independiente del historial; clasificar no crea visionados ni cambia Biblioteca. | P0 | Confirmado | Parcial |
| DET-20 | Cada WatchEvent puede tener su propia clasificación opcional 1–10; un evento sin nota es válido y su nota no afecta a otros eventos ni a la nota global. | P0 | Confirmado | No iniciado |
| DET-14 | Visionados abre el historial completo del título, ordenado del más reciente al más antiguo, con fecha y clasificación opcional de cada evento. | P0 | Confirmado | Prototipo |
| DET-15 | Cada repetición crea un WatchEvent nuevo; nunca sobrescribe los anteriores. | P0 | Confirmado | Prototipo |
| DET-16 | Con al menos un visionado, la acción principal muestra «AGREGAR VISIONADO (N)»; al tocarla abre las mismas cuatro opciones de registro, incluido Cancelar. | P0 | Confirmado | Prototipo |
| DET-17 | Desde Visionados se puede añadir o editar la clasificación opcional de cada evento, quitar esa nota y eliminar el evento seleccionado sin afectar otros eventos ni la nota global. | P0 | Confirmado | Prototipo |
| DET-18 | La clasificación global también se puede eliminar desde Clasificar sin borrar visionados. | P0 | Confirmado | Prototipo |
| DET-21 | La navegación entre fichas mantiene una pila; Atrás vuelve a la ficha anterior y solo después al contexto de origen. | P0 | Confirmado | Prototipo |
| DET-22 | La fila Clasificar, Dónde ver, Tráiler y Visionados se centra horizontalmente cuando cabe; si desborda, mantiene una única fila desplazable. | P0 | Confirmado | Prototipo |

### 7.4 Personal, Biblioteca, Listas y Perfil

| ID | Requisito | Prioridad | Certeza | Implementación |
|---|---|---:|---|---|
| PER-01 | Personal agrupa Biblioteca, Calendario, Listas y Perfil; las subsecciones ocultan la píldora raíz. | P0 | Confirmado | Prototipo |
| LIB-01 | Biblioteca separa Películas y Series; dentro de cada tipo muestra Todo, Vistas y Pendientes. | P0 | Confirmado | Prototipo |
| LIB-02 | Un título aparece una vez; sus visionados se guardan como eventos individuales. | P0 | Confirmado | Parcial |
| LIB-03 | Pendientes es un estado de Biblioteca, no una lista personalizada. | P0 | Confirmado | Prototipo |
| LIB-04 | Al registrar el primer visionado, el título deja Pendientes y pasa a Vistas. | P0 | Confirmado | Prototipo |
| LIB-05 | Qué ocurre si se elimina el último WatchEvent: salir de Biblioteca, volver a Pendientes o pedir elegir. | P1 | Por decidir | No iniciado |
| LIB-06 | Biblioteca dispone de modo cuadrícula (solo carátulas) y modo lista compacto. La cuadrícula no muestra título ni estado debajo; la lista propuesta muestra miniatura y título al lado, sin estado redundante. | P1 | Necesidad confirmada; detalle visual propuesto | Parcial |
| LIST-01 | Listas contiene colecciones personalizadas, separadas de Vistas y Pendientes. | P1 | Confirmado | Parcial |
| LIST-02 | Añadir títulos a listas existentes y consultar el contenido de cada lista. | P1 | Confirmado | Parcial |
| LIST-03 | Añadir o quitar un título de una lista modifica únicamente la relación con esa lista; nunca crea un WatchEvent, no marca Vistas/Pendientes y no crea ni cambia clasificaciones. | P0 | Confirmado | Parcial |
| CAL-01 | Calendario distingue Visionados reales, Estrenos y Planes de visionado. | P1 | Confirmado | Prototipo |
| CAL-02 | Próximos estrenos inicialmente para películas Pendientes, según la región configurada. | P1 | Confirmado | No iniciado |
| CAL-03 | Un plan no es un visionado. Completarlo registra un WatchEvent; no se asume que se vio por llegar la fecha. | P1 | Confirmado | Prototipo |
| CAL-04 | Sagas: orden de estreno, cronológico verificado, recomendado con procedencia o personalizado. No inventar cronologías. | P1 | Confirmado | No iniciado |
| PROF-01 | Perfil privado con actividad, logros y conocimiento del perfil cinematográfico. | P1 | Confirmado | Prototipo |
| PROF-02 | El Perfil muestra cobertura de exploración cinematográfica por dimensiones comprensibles (por ejemplo, géneros, décadas, países o idiomas), con denominador explícito y sugerencias optativas. No muestra el estado interno ni el progreso del algoritmo. No sumar las dimensiones en un porcentaje global sin una definición validada. | P1 | Confirmado como objetivo; diseño en exploración | Parcial |
| PROF-03 | No explorado no significa negativo; más visto no significa favorito. | P0 | Confirmado | Parcial |
| PROF-04 | La interfaz del Perfil no muestra el nombre, marca, insignias ni explicación del algoritmo. Presenta únicamente datos, tendencias y sugerencias útiles en lenguaje humano. | P0 | Confirmado | Parcial |

### 7.5 Espectro

| ID | Requisito | Prioridad | Certeza | Implementación |
|---|---|---:|---|---|
| ESP-01 | Aprendizaje pasivo; no cuestionarios ni entrenamiento obligatorio. | P0 | Confirmado | No iniciado |
| ESP-02 | Perfiles independientes de películas y series. | P0 | Confirmado | No iniciado |
| ESP-03 | Recomendaciones personalizadas, diversidad y descubrimientos fuera de afinidades obvias. | P1 | Objetivo confirmado | No iniciado |
| ESP-04 | Predicción posible de nota personal 1–10 solo con evidencia suficiente y claramente distinguida de una nota real. | P1 | Objetivo confirmado | No iniciado |
| ESP-05 | Ratings, visionados, repeticiones, Pendientes y aperturas tienen significados distintos; no interacción no equivale a rechazo. | P0 | Confirmado | No iniciado |
| ESP-06 | Evaluar por separado predicción de rating y calidad del ranking. | P1 | Propuesta técnica | No iniciado |
| ESP-07 | No mostrar predicciones numéricas con muestras insuficientes ni afirmar mejora sin medición. | P0 | Confirmado | No iniciado |

### 7.6 Catálogo e integración

| ID | Requisito | Prioridad | Certeza | Implementación |
|---|---|---:|---|---|
| TMDB-01 | TMDB aporta metadatos, imágenes, reparto, equipo, colecciones y disponibilidad. | P0 | Confirmado | No iniciado |
| TMDB-02 | El propietario introduce su clave en Ajustes; nunca se versiona ni se registra en logs. | P0 | Confirmado | No iniciado |
| TMDB-03 | Idioma, región, caché y frescura explícitos; disponibilidad regional y cambiante. | P1 | Necesidad confirmada | No iniciado |
| TMDB-04 | Fallos de red no impiden consultar ni gestionar los datos guardados. | P0 | Confirmado | No iniciado |
| TMDB-05 | Metadatos TMDB separados de ratings, eventos y preferencias personales. | P0 | Confirmado | Parcial |
| UI-ESP-01 | «Espectro» es el nombre interno del algoritmo: no aparece como etiqueta, logotipo, sección, encabezado, CTA ni explicación técnica en ninguna pantalla de Prisma. | P0 | Confirmado | Parcial |
| UI-SEARCH-01 | La barra integrada de Inicio y Descubrir ocupa todo el ancho disponible con márgenes laterales normales; su reducción es vertical, no horizontal. Altura de referencia: 48 dp; conserva Búsqueda, Filtros y Ajustes en una sola superficie. | P0 | Confirmado | Parcial |
| UI-TYPE-01 | Explorar una píldora de tres segmentos Películas / + / Series. La función candidata del «+» es activar la vista combinada «Ambos tipos», solo en superficies que admitan mezclar contenido. No aplicarlo en Biblioteca ni Perfil mientras sus tipos deban mantenerse separados. | P1 | Por decidir | No iniciado |
| UI-ICON-01 | Píldoras y superficies redondeadas deben mostrar interacción pulsada/foco con la misma forma; no debe aparecer un contorno rectangular al mantener pulsado. El foco de teclado debe seguir siendo visible. | P0 | Confirmado | Parcial |
| UI-VIS-01 | Iconos, paleta, geometría, espaciado y estados deben seguir un sistema visual común documentado; no se asignan colores ni estilos distintos de forma arbitraria por pantalla. | P0 | Confirmado | Parcial |
| CAL-UX-01 | Rediseñar Calendario para separar visual y funcionalmente Visionados, Estrenos y Planes y permitir vistas Mes y Agenda. No mostrar acontecimientos ficticios. | P1 | Confirmado como necesidad; solución propuesta | Parcial |
| PROF-UX-01 | Rediseñar Perfil para mostrar recorrido, actividad, tendencias, cobertura de exploración y logros reales; ocultar el algoritmo y evitar métricas ficticias o porcentajes sin denominador válido. | P1 | Confirmado como necesidad; solución propuesta | Parcial |
| CAL-UX-02 | La vista Mes permite cambiar de mes, saltar a Hoy, seleccionar un día y consultar su agenda. | P1 | Propuesta | Parcial |
| CAL-UX-03 | La vista Agenda presenta acontecimientos cronológicos y permite distinguir Visionados, Estrenos y Planes por icono y etiqueta, no solo color. | P1 | Propuesta | No iniciado |
| CAL-UX-04 | Calendario mantiene separados el filtro de clase de acontecimiento y el tipo Películas/Series; no inventa horas ni fechas, y no convierte planes en visionados por sí solo. | P0 | Confirmado + propuesta de UI | Parcial |
| CAL-UX-05 | En teléfono, Calendario prioriza una franja semanal compacta y la agenda de la fecha elegida; el mes completo se abre como selector modal, no permanece ocupando gran parte de la pantalla. | P1 | Propuesta por validar | Parcial |
| PROF-UX-02 | El Perfil muestra cobertura de exploración por dimensiones con numerador, denominador y barras explícitas; no calcula una puntuación global arbitraria. | P1 | Confirmado como objetivo; fórmula en exploración | No iniciado |
| PROF-UX-03 | El Perfil diferencia títulos únicos vistos, eventos de visionado, pendientes y clasificaciones personales; frecuencia y satisfacción no se confunden. | P0 | Confirmado | Parcial |
| PROF-UX-04 | Las tendencias por frecuencia se separan de las tendencias de valoraciones personales y solo aparecen cuando hay datos suficientes. | P1 | Propuesta | No iniciado |

## 8. Reglas de integridad de datos

- Película y serie son identidades distintas aunque coincida un ID remoto.
- Un título aparece una vez en Biblioteca.
- Cada visionado es un evento separado con su propia fecha y una nota opcional independiente.
- La nota global del título no es la nota de un visionado específico.
- Clasificar un título no implica haberlo visto; registrarlo como visto no obliga a clasificarlo.
- Añadir o quitar un título de una lista solo cambia la relación con esa lista; nunca crea o modifica visionados, Pendientes o clasificaciones.
- Rating personal, voto TMDB y predicción interna son datos distintos.
- Pendientes, Vistas y listas personales son conceptos separados.
- Planes y estrenos no son visionados.
- Las fechas elegidas por el propietario son fechas locales de calendario; no deben desplazarse por conversión UTC.
- Actualizar metadatos o imágenes nunca debe borrar información personal.
- Perfil y estadísticas deben poder reconstruirse desde los datos locales.
- Migraciones futuras deben preservar los datos; no se admite borrar la base para resolver un error de migración.

## 9. Requisitos no funcionales

### NFR-01 — Local-First y offline
La biblioteca, listas, ratings, visionados, planes y preferencias se pueden consultar/gestionar sin conexión. Los repositorios leen de la fuente local; TMDB actualiza la caché, no reemplaza datos personales.

### NFR-02 — Privacidad
No telemetría remota de historial o perfil. No claves API, tokens, keystores ni bases personales en Git. Proteger la clave de TMDB localmente con criptografía respaldada por Android Keystore. No activar nube o sincronización sin aprobación.

### NFR-03 — Adaptación y accesibilidad
Teléfonos Android de distintos tamaños y orientaciones; respetar insets; soportar texto ampliado y lectores de pantalla; áreas táctiles accesibles; filas que no quepan se desplazan sin alterar el orden aprobado.

### NFR-04 — Rendimiento
Cuadrículas perezosas y paginación; imágenes dimensionadas al área de presentación; no bloquear la interfaz con red o cálculos; operaciones personales locales inmediatas.

### NFR-05 — Fiabilidad
Probar reglas que puedan duplicar o perder datos, migraciones y fallos de red. Cada APK entregado debe identificarse con el commit fuente.

## 10. Criterios de éxito

No se inventan metas numéricas sin una línea base. La primera versión útil debe demostrar:

| Resultado | Criterio de aceptación |
|---|---|
| Instalación | Propietario descarga APK desde GitHub en su teléfono e instala/abre sin PC, Android Studio ni ADB. |
| Persistencia | Cerrar y abrir conserva Biblioteca, Listas, ratings y visionados. |
| Repeticiones | Dos visionados del mismo título crean dos eventos y un solo título de Biblioteca. |
| Separación | Películas y Series no se mezclan por accidente en Biblioteca, búsqueda o recomendaciones. |
| Offline | Operaciones personales principales funcionan sin Internet. |
| Fidelidad | Pantallas respetan requisitos confirmados y especificaciones. |
| Entrega | Cada hito funcional evaluable tiene APK, commit fuente y resultado CI. |
| Calidad proporcional | CI compila, ejecuta unit tests y lint; manual en teléfono cubre los flujos afectados. |

Cuando exista suficiente historial, evaluar predicción de rating por separado del ranking: MAE/RMSE para notas; Precision/Recall/NDCG@k, diversidad, cobertura y novedad para recomendaciones. No fijar umbrales sin datos ni línea base.

## 11. Desarrollo y entrega desde GitHub

### 11.1 Entorno
GitHub es el centro de código, documentación, historial, revisiones y artefactos. GitHub Actions compila. No se exige un ordenador al propietario.

### 11.2 Ciclo
1. Consultar PRD y requisitos afectados.
2. Elegir un incremento pequeño con mejora visible o funcional.
3. Actualizar el PRD si cambia comportamiento o alcance.
4. Implementar en rama del repositorio.
5. GitHub Actions ejecuta compilación, unit tests y lint.
6. Si es un hito funcional que merece evaluación, producir APK descargable.
7. Compartir en este chat ejecución, commit, APK y qué probar.
8. Recibir feedback del propietario y registrar los cambios aceptados.

### 11.3 Pruebas sin estancamiento
- Compilación, unit tests y lint son comprobaciones automáticas básicas.
- Probar en proporción al riesgo del cambio.
- Cambios de datos requieren pruebas de reglas y persistencia.
- Cambios visuales o de interacción se prueban en teléfono cuando afectan al flujo.
- Una ronda manual se cierra cuando el flujo afectado funciona y no hay regresión relevante.
- No repetir baterías completas sin motivo ni retrasar entregas por mejoras marginales.
- Las pruebas nunca sustituyen la entrega: un hito funcional debe terminar con un APK para evaluar.

### 11.4 Definición de terminado
Commit identificable; checks proporcionales correctos; criterios de aceptación cumplidos; limitaciones documentadas; APK e instrucciones disponibles cuando cambia la app; nota breve de qué probar en teléfono.

## 12. Versiones

- GitHub Actions produce APKs debug de evaluación.
- Artefactos de Actions son temporales; retenerlos hasta el máximo permitido por GitHub y acompañarlos de checksum e instrucciones.
- GitHub Releases es para versiones de distribución; sus adjuntos son públicos.
- Antes de actualizaciones persistentes sin desinstalar, configurar una clave de firma estable y protegida.
- Releases: SemVer, changelog, APK firmado, SHA-256 y revisión.
- La primera publicación de distribución requiere aprobación expresa del propietario.
- Nunca publicar claves API ni claves de firma.

## 13. Riesgos y mitigaciones

| Riesgo | Mitigación |
|---|---|
| La UI parece real pero usa datos de muestra | Identificar prototipo y no declarar función terminada hasta conectar datos reales. |
| Pérdida/duplicación de historial | WatchEvent independiente y pruebas de repetición/migración. |
| Exposición de secretos | No versionar; proteger localmente o con secretos de Actions. |
| Dependencia de TMDB | Caché local, estados de error y offline. |
| Artefactos temporales caducan | Enlazar ejecución exacta; Release cuando corresponda. |
| Firma cambia entre builds | Firma estable antes de actualizaciones que deban conservar datos. |
| Sobreinvestigación estanca el producto | Incrementos pequeños, aceptación clara, pruebas proporcionales y APK entregable. |
| Alcance se expande sin aprobación | IDs, prioridades y estados de certeza. |

## 14. Estado actual

**Fase:** prototipo Android navegable 0.1.0; todavía no es una versión útil con datos reales.

- Repositorio público: existe.
- Rama Android: feature/android-prototype-v0.1.
- GitHub Actions: compilación debug, pruebas unitarias y lint completados correctamente en ejecuciones registradas.
- APK debug: existe como artefacto temporal de Actions.
- UI: navegable con catálogo e imágenes abstractas de demostración.
- TMDB: no conectado.
- Room/DataStore: no implementados.
- Persistencia real: no implementada.
- Espectro real: no implementado.
- Prueba del propietario en teléfono: pendiente de feedback.
- GitHub Release firmado: no existe.

Prioridad funcional inmediata: persistencia local para Biblioteca, WatchEvent, Rating y Listas. Después, conectar TMDB y sustituir los datos e imágenes de demostración.

## 15. Documentación relacionada

- PRODUCT_DISCOVERY_REGISTER.md — lo claro, exploraciones y decisiones posteriores.
- DECISIONS_AND_OPEN_ITEMS.md — registro detallado de decisiones.
- PROJECT_CONTEXT.md — contexto maestro.
- CORE_DISCOVERY_AND_DETAIL_UX.md — Inicio, Descubrir y ficha.
- VISUAL_EXPLORATION.md y VISUAL_MOCKUP_STANDARD.md — visual y maquetas.
- PERSONAL_SECTION_DESIGN.md — Personal y Biblioteca.
- CALENDAR_PROFILE_DESIGN.md y FRANCHISE_WATCH_PLANS.md — Calendario, Perfil y sagas.
- FILTERS_LIBRARY_PROFILE_DESIGN.md — filtros, tipo y Biblioteca.
- DATA_MODEL_PROPOSAL.md — modelo de datos y migraciones.
- ARCHITECTURE_PROPOSAL.md — arquitectura técnica.
- SPECTRE_V1_DESIGN.md — señales y evaluación de Espectro.
- GITHUB_MOBILE_WORKFLOW.md — desarrollo, APK y pruebas desde el teléfono.
- VISUAL_DESIGN_SYSTEM.md — sistema visual de color, iconografía e interacciones.
- CALENDAR_PROFILE_REDESIGN.md — nueva arquitectura UX de Calendario y Perfil.
- UX_FEEDBACK_LOG.md — feedback observado en el teléfono y resolución.
- RELEASE_PROCESS.md — distribución.

## 16. Historial

| Versión | Fecha | Cambio |
|---|---|---|
| 0.1 | 7 dic 2026 | Primera consolidación: visión, alcance, requisitos, certeza, aceptación y ciclo móvil GitHub. |
| 0.2 | 7 dic 2026 | Primer ciclo de feedback: algoritmo invisible, carátulas limpias, reparto superpuesto, interacción por forma y rediseño inicial de Calendario/Perfil. |
| 0.3 | 7 dic 2026 | Segundo ciclo: calendario semanal compacto, Biblioteca con lista/cuadrícula, clasificación horizontal sin scroll y reglas independientes para listas, visionados y ratings. |
| 0.4 | 7 dic 2026 | Selectores de tipo independientes por destino y flotantes; ocultación/reaparición por desplazamiento; búsqueda expandida, recientes y resultados de películas/series. |
| 0.5 | 8 dic 2026 | Búsqueda corregida con X a la izquierda y orientación centrada; resultados con texto a la izquierda de la carátula; pila de fichas; historial de visionados y notas por evento administrables; eliminación de visionados, notas y Pendientes. |

## 17. Referencias de investigación y fundamentos

Este PRD incorpora patrones de documentación y criterios técnicos consultados para Prisma. Las fuentes no sustituyen las decisiones del propietario.

### Cómo estructurar el PRD
- Atlassian, guía sobre PRD: objetivos, antecedentes, supuestos, historias de usuario, diseño, preguntas y exclusiones. https://www.atlassian.com/agile/product-management/requirements
- Figma, guía para PRD: alcance funcional, requisitos no funcionales, métricas de éxito, dependencias, riesgos y criterios de evaluación. https://www.figma.com/resource-library/product-requirements-document/

### Arquitectura Android y Local-First
- Android Developers, arquitectura offline-first: la fuente local debe ser la fuente canónica de lectura; repositorios combinan datos locales y remotos y actualizan el almacenamiento local. https://developer.android.com/topic/architecture/data-layer/offline-first
- Android Developers, capa de datos: repositorios y fuentes de verdad. https://developer.android.com/topic/architecture/data-layer
- Android Developers, migraciones de Room: conservar y migrar los datos entre versiones. https://developer.android.com/training/data-storage/room/migrating-db-versions

### Entrega e instalación
- GitHub Docs, workflow artifacts: artefactos para guardar y compartir salidas de compilación. https://docs.github.com/en/actions/concepts/workflows-and-actions/workflow-artifacts
- GitHub Docs, retención de artefactos: repositorios públicos permiten configurar retención de 1 a 90 días. https://docs.github.com/en/repositories/managing-your-repositorys-settings-and-features/enabling-features-for-your-repository/managing-github-actions-settings-for-a-repository
- Android Developers, compilar APK debug: un APK debug puede firmarse con clave de depuración e instalarse en un dispositivo. https://developer.android.com/build/building-cmdline
- Android Developers, firma de aplicaciones: las actualizaciones deben mantener la misma clave de firma para instalarse sobre la versión existente. https://developer.android.com/studio/publish/app-signing



## 10. Catálogo vacío, listas funcionales y entorno de pruebas aislado

### SEARCH-04 — Búsquedas recientes y estado vacío
- La invitación «¿Qué estás buscando?» solo aparece si el campo está vacío y no hay búsquedas recientes.
- En cuanto exista al menos una búsqueda reciente, la invitación desaparece y la lista reciente ocupa ese espacio.

### LIB-07 — Preferencia de presentación de Biblioteca
- La selección Cuadrícula/Lista se conserva al abrir una ficha desde Biblioteca, volver, salir de Biblioteca y entrar de nuevo.
- La preferencia pertenece al estado de la aplicación/sección, no a la composición efímera de LibraryScreen.
- Debe restaurarse tras recreación de actividad con estado guardado; no se requiere escribirla en Room mientras las preferencias persistentes generales sigan pendientes.

### LIST-04 — Apertura y contenido de listas
- Cada lista creada debe ser una fila táctil que abre su propio detalle.
- La vista de detalle muestra todos los títulos añadidos, tanto películas como series, sin duplicados.
- Cada fila de lista muestra su cantidad de títulos.
- Al abrir un título desde una lista, Atrás debe regresar a esa misma lista.
- Una lista vacía muestra un estado vacío claro, sin impedir crear listas.

### CATALOG-01 — Instalación sin catálogo de demostración
- Una instalación nueva no debe mostrar fichas, pósteres o carátulas ficticias en Inicio, Descubrir o Biblioteca.
- Mientras TMDB no esté conectado, los estados vacíos explican que el catálogo aún no está disponible, sin sugerir que los filtros han eliminado resultados.
- Los datos ficticios quedan detrás del entorno de pruebas y requieren una acción explícita.

### TEST-03 — Entorno de pruebas aislado
- La activación del entorno de pruebas está disponible solo desde Ajustes en compilación debug.
- Activar el entorno no significa que se precarguen fichas automáticamente: el propietario elige cargar el catálogo de muestra, crear fichas, añadir un lote o poblar actividad personal.
- El catálogo y la actividad ficticia quedan ocultos al desactivar el entorno y se pueden borrar desde sus herramientas.
- Una instalación nueva comienza con el entorno apagado y sin contenido ficticio.
- El entorno de pruebas debe permanecer separado del catálogo normal y no puede contaminar datos personales reales cuando se implemente persistencia.


### TEST-04 — Aislamiento de datos de prueba
- El sandbox usa colecciones propias para catálogo, historial de búsqueda, Vistas, Pendientes, WatchEvents, clasificaciones y listas.
- Cambiar entre el entorno normal y el de pruebas cambia el conjunto activo; no se copian eventos, listas ni valoraciones entre ambos.
- Desactivar el entorno oculta el sandbox sin borrar datos normales. «Borrar todos los datos de prueba» limpia solo las colecciones del sandbox.
