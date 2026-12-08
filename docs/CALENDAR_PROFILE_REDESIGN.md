# Prisma — rediseño de Calendario y Perfil

**Versión:** propuesta de experiencia 0.1  
**Estado:** investigación y estructura propuestas; pendiente de validación visual del propietario antes de cerrar el diseño  
**PRD rector:** docs/PRD.md  
**Principio:** diseñar desde las preguntas que la persona quiere resolver, no desde un conjunto de tarjetas genéricas.

## 1. Diagnóstico del prototipo

El Calendario actual no es funcional: contiene días de ejemplo codificados como constantes, filas de acontecimientos ficticios y navegación de fechas que no está vinculada a los datos. Tampoco separa visual ni conceptualmente bien la exploración del mes, los eventos de una fecha y la agenda.

El Perfil presenta un bloque «Conocimiento de Espectro», dimensiones del algoritmo en forma de filas, métricas de muestra y logros estáticos. Eso convierte un proceso interno en un elemento de interfaz, precisamente lo que el propietario ha descartado. Además, algunas métricas no están sustentadas en eventos persistentes.

Estas pantallas deben rehacerse desde la función que cumplen.

# 2. Calendario

## 2.1 Preguntas que debe responder

1. ¿Qué he visto y en qué fecha?
2. ¿Qué se estrena próximamente entre las películas que tengo Pendientes?
3. ¿Qué tengo planeado ver y en qué orden?
4. ¿Qué acontecimientos hay en una fecha concreta?
5. ¿Cómo salto a hoy o a otro mes?
6. ¿Puedo distinguir rápidamente algo que ya ocurrió de algo que es una previsión o un plan?

El Calendario no debe presentar los tres tipos como si fueran intercambiables.

## 2.2 Modelo mental: tres clases de acontecimientos

| Clase | Significado | Fuente | Representación conceptual |
|---|---|---|---|
| Visionado | Algo que el propietario registró como visto. | WatchEvent local. | Actividad pasada confirmada. |
| Estreno | Fecha externa de lanzamiento de una película Pendiente en la región configurada. | TMDB + región + estado Pendiente. | Acontecimiento externo futuro; no demuestra que se haya visto. |
| Plan | Intención creada por el propietario para ver uno o varios títulos. | ViewingPlan local. | Intención futura; no es una visualización real. |

Reglas:
- Cada repetición es un WatchEvent distinto.
- Dos eventos del mismo título y día no se fusionan en un evento único aunque la agenda pueda agruparlos visualmente.
- Un estreno que ya pasó no cambia automáticamente el estado Pendiente.
- Un plan que alcanza su fecha no se convierte en visionado por sí solo.
- Marcar un plan como completado debe producir el WatchEvent correspondiente de forma atómica e idempotente.
- Los estrenos se limitan inicialmente a películas Pendientes; el soporte futuro de estrenos de series requiere una decisión específica.
- La fecha de visionado es LocalDate local, sin conversión UTC que la cambie de día.

## 2.3 Arquitectura de información propuesta

### Vista compacta predeterminada
1. Cabecera secundaria con Atrás y «Calendario».
2. Fila compacta con mes/año, acción «Hoy» y botón de calendario.
3. Franja horizontal de una semana (lunes a domingo) con la fecha seleccionada claramente resaltada.
4. Debajo, agenda de la fecha seleccionada, identificada con fecha completa.
5. Acceso contextual a la planificación sin ocupar permanentemente una gran tarjeta.

### Selector de mes
- Abre una hoja modal con la cuadrícula mensual completa.
- Incluye navegación anterior/siguiente y selección de día.
- Al elegir fecha, cierra el selector y actualiza la franja semanal y la agenda.
- La cuadrícula mensual funciona como selector temporal; no permanece ocupando gran parte de la pantalla.

### Agenda principal
La pantalla principal utiliza una lista cronológica para la fecha seleccionada. Una vista amplia puede presentar todos los próximos eventos agrupados por fecha:
- Hoy.
- Mañana.
- Próximos 7 días.
- Más adelante.
- Pendientes ya estrenadas (sección opcional).
- Sin fecha regional fiable (sección opcional).

La agenda ayuda a comprender secuencias y planes con más detalle que la cuadrícula. Debe permitir abrir la ficha del título y, en los planes, abrir la secuencia completa.

### Fila de evento
Cada fila debe combinar:
- símbolo reconocible de su clase;
- etiqueta explícita «Visionado», «Estreno» o «Plan»;
- título del contenido y miniatura discreta si aporta identificación;
- fecha y, solo si existe un dato real, hora;
- indicación secundaria útil: número de repetición, región/tipo de lanzamiento o posición dentro del plan;
- acción de abrir la ficha o el plan.

No inventar horas para visionados que solo guardan fecha. No mostrar las imágenes de evento como carátulas rotuladas con nombres superpuestos.

## 2.4 Diferenciación visual

Propuesta inicial:
- Visionado: símbolo de historial/verificación, etiqueta «Visionado», estilo de evento registrado.
- Estreno: símbolo de ticket/calendario, etiqueta «Estreno», estilo informativo futuro.
- Plan: símbolo de calendario/marcador, etiqueta «Plan», estilo de intención personal.

No codificar los tres tipos solamente con tres colores. La forma, el icono y el texto son primarios; un acento de color complementa. Usar el azul de Prisma para selección y foco temporal, no asignar automáticamente verde al acto de ver ni rojo a un pendiente.

En el mini calendario se puede utilizar un marcador compacto y accesible para indicar presencia. Cuando coexistan varias clases, la agenda de la fecha seleccionada las identifica individualmente. TalkBack debe anunciar la fecha completa y el número/clase de eventos; el color por sí solo nunca debe transmitirlo.

## 2.5 Estados de Calendario

- Con eventos: cuadrícula con marcas y agenda de la fecha seleccionada.
- Fecha vacía: mantener el mes y mostrar «No hay acontecimientos en esta fecha», sin filas ficticias.
- Mes vacío: mantener la cuadrícula y ofrecer una frase breve; no fabricar días marcados.
- Agenda sin elementos: mostrar «No hay acontecimientos en este periodo».
- Sin red: visionados y planes locales siguen visibles; los estrenos cacheados identifican su actualización/antigüedad cuando sea relevante.
- Error TMDB: no borrar eventos locales ni presentar un error de Calendario completo.
- Pendiente sin fecha: permanece en Biblioteca; puede aparecer en «Sin fecha conocida» sin inventar fecha.
- Estreno pasado: continúa Pendiente hasta acción del propietario; no se considera Visionado.

## 2.6 Acciones y navegación

- Pulsar un día selecciona la fecha y actualiza su agenda.
- Pulsar un Visionado abre la ficha y conserva el contexto del día al regresar.
- Pulsar un Estreno abre la ficha y explica la región/tipo de fecha cuando se consulta.
- Pulsar un Plan abre el plan completo, no crea ni confirma un visionado.
- «Hoy» vuelve a la fecha local del dispositivo.
- Cambiar entre Mes y Agenda conserva mes, filtro y fecha seleccionada.
- «Crear plan» inicia el flujo de planificación de saga; no debe ser un botón decorativo que lleva a una pantalla provisional.

## 2.7 Decisiones pendientes

| ID | Decisión |
|---|---|
| CAL-05 | La propuesta nueva prioriza una franja semanal compacta + agenda; el mes completo se abre en selector modal. Pendiente de validación en teléfono. |
| CAL-06 | Si el filtro de tipo de contenido comienza siguiendo el tipo activo global o conserva el último filtro local; «Todo» siempre sería una elección explícita. |
| CAL-07 | Tipos de fecha de estreno que entran por defecto (cine, digital, físico, TV) y prioridad cuando hay varias fechas regionales. |
| CAL-08 | Si se incluye grupo «Pendientes ya estrenadas» y «Sin fecha conocida» en Agenda inicial. |
| CAL-09 | Si se habilitan recordatorios locales en la primera entrega del Calendario. |
| CAL-10 | Si se muestra tiempo/hora de planes o solo fecha, y qué granularidad ofrece el primer plan de saga. |

Estas decisiones no bloquean implementar primero las entidades y repositorios de eventos, ni el mapa mensual con datos locales.

# 3. Perfil

## 3.1 Principio de producto

Espectro es el algoritmo interno de Prisma y debe permanecer invisible como marca o función en la interfaz. No mostrar el nombre «Espectro», logotipo, etiqueta, explicación técnica, nivel de conocimiento del algoritmo ni indicador de progreso del modelo.

El usuario sí debe poder entender lo que Prisma muestra de su propia actividad, sus gustos y sus caminos posibles de descubrimiento. La interfaz presenta resultados útiles en lenguaje humano, no el componente interno que los calcula.

## 3.2 Preguntas que debe responder

1. ¿Qué he visto y cuántas veces?
2. ¿Qué películas o series he clasificado?
3. ¿Qué géneros aparecen con más frecuencia en mis visionados?
4. ¿Qué géneros o épocas todavía no he explorado?
5. ¿Qué gustos parecen consistentes y cuáles todavía tienen poca evidencia?
6. ¿Qué logros he conseguido de verdad?

## 3.3 Selector de tipo

- Perfil de Películas y Perfil de Series permanecen separados.
- Cambiar el selector actualiza todas las métricas y tendencias de esa sección.
- Los datos no se mezclan accidentalmente.
- El control mantiene la geometría, jerarquía e iconografía del selector de tipo usado en las demás áreas personales.

## 3.4 Jerarquía propuesta

### 1. Tu recorrido
Un resumen que cambia según Películas o Series:
- Títulos vistos (conteo de títulos únicos).
- Visionados registrados (conteo de eventos).
- Pendientes.
- Clasificaciones personales, si existen.

El primer bloque usa pocas cifras y etiquetas que aclaran qué se está contando. No sumar títulos y eventos, porque miden cosas distintas.

### 2. Tu actividad
Métricas adicionales que tengan significado real:
- Películas: tiempo estimado a partir de la duración conocida por cada WatchEvent; indicar que es estimación.
- Series: series con al menos un visionado registrado; no inferir horas ni episodios vistos si no hay tracking episódico.
- Repeticiones: mostrar eventos repetidos y títulos revisados, sin inferir que el usuario los considera favoritos.
- Clasificaciones: número de notas y media personal solo si la muestra es suficiente y se describe claramente.

### 3. Tus tendencias
Separar dos perspectivas para no confundir volumen con preferencia:
- **Más presentes en tus visionados:** frecuencia de aparición de géneros/atributos entre los títulos registrados. Esto describe actividad, no satisfacción.
- **Mejor valorados por ti:** agregación de ratings personales; solo mostrar cuando existe muestra suficiente y no equiparar la nota media a calidad objetiva.

Los insights deben ser sencillos y verificables. Ejemplo: «Drama aparece en 8 de tus 20 películas registradas», no «Drama es tu género favorito» salvo que exista evidencia y una regla aprobada para definir favorito.

### 4. Tu exploración cinematográfica
El propietario ya había pedido un indicador visual de cuánto ha explorado su propio universo cinematográfico y qué áreas aún podría descubrir. Esa necesidad se conserva, pero no se presenta como un marcador del algoritmo ni como una calificación del usuario.

Propuesta: mostrar progreso **por dimensiones separadas**, no una nota global:
- **Géneros:** géneros con al menos un título visto / géneros disponibles en la taxonomía del tipo activo.
- **Décadas:** décadas con títulos vistos / décadas cubiertas por el periodo de catálogo que se defina.
- **Países:** países de producción/origen representados en títulos vistos / conjunto de referencia válido.
- **Idiomas:** idiomas originales presentes en visionados / conjunto de referencia elegido.

Cada indicador debe mostrar numerador y denominador (por ejemplo, «6 de 18 géneros explorados») y una barra o segmento que corresponda exactamente a esa proporción. El denominador se obtiene del catálogo y se identifica; no se inventa un total universal. Películas y Series mantienen taxonomías y progreso separados.

Un título se considera explorado en una dimensión cuando existe al menos un visionado registrado y metadatos fiables para esa dimensión. Pendientes, aperturas de ficha y recomendaciones no cuentan como experiencia consumida. La cobertura es una medida de exposición, no de satisfacción o preferencia.

El texto debe ser invitación, nunca reproche: «Aún no has explorado el documental» en vez de «Tu perfil está incompleto». No combinar dimensiones con pesos arbitrarios ni mostrar un porcentaje total de «perfil completo». La persona puede haber explorado muchos géneros y pocos países: ambos datos deben permanecer visibles por separado.

Las sugerencias optativas pueden usar la cobertura para señalar rutas nuevas, pero nunca convertir lo no explorado en un disgusto o una carencia personal.

### 5. Logros
- Mostrar solo logros realmente obtenidos.
- Cada logro explica el hecho que lo activó.
- Los logros no conseguidos no deben ocupar espacio como una larga cuadrícula gris de candados.
- No crear rachas culpabilizantes ni recompensar solo la cantidad de consumo.
- No inventar horas vistas de series sin seguimiento de episodios.

## 3.5 Lenguaje y confianza de la información

La interfaz no nombra el algoritmo. Aun así, debe distinguir cuidadosamente:
- Dato observado: «Has registrado 12 visionados».
- Cálculo derivado: «Drama aparece en 8 títulos registrados».
- Inferencia: «Parece que el misterio te interesa», solo con evidencia suficiente.
- Estimación: «Tiempo aproximado», siempre con contexto y límites.

No presentar una estimación como un hecho ni ocultar la cantidad de evidencia disponible cuando esa cantidad afecte la interpretación. No mostrar una nota predicha como si fuera una clasificación ya asignada.

## 3.6 Estados

- Perfil vacío: indicar que aún no hay actividad y explicar qué acciones normales lo irán completando; no solicitar cuestionarios.
- Pocos datos: mostrar solo contadores directos; ocultar tendencias no sustentadas.
- Datos suficientes: habilitar tendencias e insights concretos.
- Sin ratings: no mostrar media personal ni «mejor valorados».
- Sin conexión: perfil e historial local siguen visibles.
- Series sin tracking episódico: no mostrar total de horas vistas ni progreso por episodio.
- Error de cálculo: ocultar el dato erróneo; no reemplazarlo por cero.

## 3.7 Decisiones pendientes

| ID | Decisión |
|---|---|
| PROF-05 | Si el resumen inicial muestra 2, 3 o 4 métricas y cuáles priorizar. |
| PROF-06 | Umbral mínimo de ratings/títulos para mostrar tendencias de valoración. |
| PROF-07 | Qué taxonomías forman el mapa de exploración y cuál es el denominador válido por tipo de contenido. |
| PROF-08 | Cuáles logros reales entran en la primera versión y sus umbrales. |
| PROF-09 | Si Perfil incluye una tendencia temporal inicial o la pospone para evitar un panel demasiado denso. |

## 4. Recorrido de validación de diseño

1. Revisar la maqueta conceptual del Calendario con foco en la distinción Visionado/Estreno/Plan.
2. Revisar la maqueta de Perfil sin el nombre del algoritmo, con métricas reales y un mapa de exploración honesto.
3. Comprobar legibilidad y espacio en móviles de 320–360 dp.
4. Ajustar una sola vez la jerarquía antes de implementar el layout.
5. Implementar el primer incremento de Calendario/Perfil con datos locales reales, sin crear más eventos de muestra ni cifras fingidas.
6. Entregar un APK para que el propietario valide la experiencia en su teléfono.

## 5. Fuentes investigadas

- Google Calendar Help — mes, día y agenda; navegación por mes, selección de fecha y salto a hoy. https://support.google.com/calendar/answer/6110849
- Material Components — date picker; cuadrícula mensual, fecha seleccionada, navegación y patrón modal adaptado a móvil. https://github.com/material-components/material-components-android/blob/master/docs/components/DatePicker.md
- Android Developers — Semantics in Compose; roles, estados, descripciones y accesibilidad de calendarios personalizados. https://developer.android.com/develop/ui/compose/accessibility/semantics
- Android Accessibility Help — objetivos táctiles de 48 dp. https://support.google.com/accessibility/android/answer/7101858
- U.S. Web Design System — Data visualizations; mantener visualizaciones sencillas, centradas en una idea y con pocos conceptos. https://designsystem.digital.gov/components/data-visualizations/
- NHS Turas Design System — Designing a dashboard; explicar qué significan los números, periodo, actualización, calidad y limitaciones; evitar datos sin contexto. https://www.turasdesignsystem.nhs.scot/design/data-visualisation/data-dashboards/designing-a-dashboard/
- Minnesota IT Services — Data visualization basics; no usar solo color, combinar etiquetas/formas y proporcionar resumen textual. https://mn.gov/mnit/about-mnit/accessibility/data-visualization/basics.jsp
