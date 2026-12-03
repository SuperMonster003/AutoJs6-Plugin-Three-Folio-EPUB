******

### Historial de versiones

******

# v2.1.4

###### 2026/12/04

* `Corrección` Cuando la apariencia del plugin no coincidía con la del sistema (por ejemplo, un sistema claro con el plugin siguiendo un AutoJs6 oscuro), un arranque en frío mostraba primero el modo y el idioma del sistema y luego saltaba a los del plugin. Ahora el plugin recuerda el último idioma, modo y color de tema de AutoJs6, así que la primera pantalla de un arranque en frío ya los usa; en Android 12 y posteriores además comunica su apariencia al sistema, así que desde el segundo inicio después de instalarlo la pantalla de inicio también la usa desde el principio (en Android 11 y anteriores la pantalla de inicio sigue al sistema)
* `Corrección` En modo claro, los menús desplegables de las barras de herramientas de la pantalla principal y del lector mostraban texto blanco sobre fondo claro y apenas se leían; en modo oscuro, las casillas y los botones de opción marcados del menú desplegable del lector eran demasiado oscuros. Ahora los menús usan colores neutros de fondo y de texto, y los controles marcados usan el verde azulado del plugin
* `Mejora` Se reemplazaron los enlaces a autojs6.com por sus direcciones en GitHub (el dominio caduca en marzo de 2027)

# v2.1.3

###### 2026/11/19

* `Mejora` La página Historial de versiones se expande y contrae por versión: una versión contraída muestra su fecha y el número de entradas por categoría, una expandida nombra cada categoría una sola vez; todas las versiones se pueden expandir o contraer a la vez, la más reciente se abre expandida y el subtítulo muestra el nombre del plugin
* `Mejora` Se reescribieron las instrucciones del Centro de plugins en cinco partes: primeros pasos, funciones principales, uso en scripts, requisitos y preguntas frecuentes
* `Dependencia` Se añadió Jetpack Compose BOM 2026.09.00 (página Historial de versiones)
* `Dependencia` Se actualizaron los plugins de compilación compartidos versión 1.9.0 -> 1.9.7

# v2.1.2

###### 2026/11/07

* `Corrección` En el administrador de archivos de AutoJs6, la opción "Leer EPUB" de este plugin ya no aparece como "3-Folio EPUB" en los demás idiomas de la interfaz
* `Mejora` En la interfaz en inglés, la opción de lectura de este plugin en el administrador de archivos de AutoJs6 se llama ahora "Read EPUB" en lugar de tener el mismo nombre que el submenú "3-Folio EPUB"

# v2.1.1

###### 2026/11/07

* `Mejora` El administrador de archivos de AutoJs6 agrupa las opciones de menú de este plugin en el submenú "3-Folio EPUB", con el mismo nombre que en el Centro de plugins (requiere AutoJs6 6.8.1 o posterior)

# v2.1.0

###### 2026/10/21

* `Función` Acceso a libros y al lector EPUB desde aplicaciones con firma independiente
* `Corrección` El lector de scripts no abría el libro si un cambio de apariencia recreaba la Activity durante la carga

# v2.0.1

###### 2026/10/17

* `Corrección` En la interfaz en árabe, 3-Folio EPUB ya no aparece invertido como Folio EPUB-3
* `Mejora` Los iconos del centro de plugins usan los tamaños, posiciones, imágenes claras y oscuras y fondos circulares ajustados en Icon Studio, conservando fuentes y parámetros reproducibles
* `Mejora` Los iconos de información de la aplicación de Android comparten las imágenes y los fondos claros y oscuros de Icon Studio, conservando las imágenes transparentes del centro de plugins y las opciones del lanzador

# v2.0.0

###### 2026/10/03

* `Aviso` Nuevo nombre 3-Folio EPUB y paquete io.github.supermonster003.autojs6.plugin.three.folio.epub. Es una instalación independiente; los ajustes, libros recientes y anotaciones de Readium EPUB Reader no se migran automáticamente. Requiere AutoJs6 5318 o posterior
* `Función` Icono del lanzador en Ajustes: adaptable claro, adaptable oscuro, adaptable automático (predeterminado) o fondo transparente. Los colores automáticos y la transparencia dependen del lanzador, que puede guardar iconos en caché o añadir un fondo. Algunos accesos directos pueden necesitar añadirse de nuevo tras el cambio
* `Función` Ajustes unificados de idioma, modo nocturno, color del tema e icono del lanzador, con confirmación, 16 colores predefinidos y vista previa HEX/RGB. La apariencia sigue AutoJs6 por defecto y utiliza una alternativa segura si el anfitrión no está disponible
* `Función` La apariencia de la aplicación es independiente del esquema de colores de lectura
* `Corrección` Los ajustes de apariencia ya no fijan la orientación ni el tamaño de la ventana del lector, por lo que el diseño horizontal y la vista automática de dos páginas se actualizan al girar
* `Corrección` Volver al lector mientras se guardan las preferencias ya no sustituye la selección pendiente por los valores anteriores del disco, incluida la migración del modo de desplazamiento antiguo
* `Mejora` Superficies grises neutras y controles y diálogos Material 3 legibles con el color del tema, con espaciado, iconos lineales y divisores uniformes. El icono automático es el nuevo valor predeterminado; las actualizaciones conservan las elecciones explícitas y corrigen entradas duplicadas
* `Mejora` Tamaño visual uniforme de los iconos del lanzador y del Centro de complementos, con fondos transparentes y diseños en blanco, negro o grises neutros

# v1.1.0

###### 2026/09/21

* `Aviso` 1.1.0 cierra la hoja de ruta P9 (resaltados, notas y exportación): el lector resalta y anota el texto seleccionado, lista los resaltados en un panel y los exporta como Markdown; la versión 2 del contrato EPUB permite a los anfitriones que la llevan leer los resaltados con `book.annotations()` y recibir eventos `highlight`, mientras que AutoJs6 6.8.0 (compilación 5282) sigue funcionando con la versión 1 del contrato
* `Función` Resaltados y notas en el lector (hoja de ruta P9.2): la barra de selección de texto resalta el pasaje con el último color elegido o abre el editor de notas (resaltado / subrayado, cinco colores, nota); los resaltados se dibujan en la página y un toque vuelve a abrir su editor; el panel "Resaltados y notas" los lista por capítulo en orden de lectura con saltar / editar / eliminar / borrar todo; la página de ajustes muestra y borra los resaltados guardados
* `Función` Exportación de los resaltados y notas de un libro como Markdown (hoja de ruta P9.3): el botón de exportar del panel comparte el texto mediante la hoja de compartir del sistema o guarda un archivo `.md` en el lugar elegido en el selector de documentos; el documento lista el título, los autores y los capítulos en orden de lectura con cada pasaje, su nota y la hora
* `Función` Versión 2 del contrato EPUB para los hosts (hoja de ruta P9.4): `IEpubBook.getAnnotations` lista los resaltados y notas de un libro en orden de lectura, página a página, y una sesión del lector envía un evento `highlight` cuando se añade, edita o elimina uno; el plugin mantiene la versión 1 como base anunciada, indica la versión 2 en `epubMaxContractVersion`, responde a cada libro y sesión con la versión que llevó la petición de apertura del host, y los hosts de la versión 1 (AutoJs6 6.8.0 build 5282) no notan cambio alguno
* `Dependencia` Se añade `androidx.room:room-runtime` 2.8.1 (la base de datos de resaltados y notas, hoja de ruta D4 / P9); `room-compiler` solo se ejecuta mediante KSP durante la compilación
* `Dependencia` Actualización de `epub-api.aar` a la compilación de lanzamiento de la versión 2 del contrato EPUB (módulo del host `plugin-api/epub-api`; el commit del host de origen y el resumen se registran en `libs/README.md` y `locks/host-api-aars.lock`)

# v1.0.0

###### 2026/09/21

* `Aviso` Primera versión: 1.0.0 cierra las fases P0 a P8 de la hoja de ruta (lector, preferencias y fuentes, búsqueda y marcadores, lectura en voz alta, entrada independiente, contrato del anfitrión, API de scripts `epub`, robustez y puerta de lanzamiento); la API de scripts `epub` y los scripts de ejemplo se distribuyen con AutoJs6 6.8.0 (compilación 5282); los resaltados, las notas y la exportación llegarán en 1.1.0 (hoja de ruta P9)
* `Función` Un botón principal `Leer EPUB` y una acción de menú para archivos `.epub` en el administrador de archivos de AutoJs6 (ID de complemento `readium-epub-reader`, Explorer Action v2); los archivos con extensión `.epub` que el host informa como `application/zip` también se aceptan
* `Función` Base del lector: los libros EPUB 2 y EPUB 3 se representan con el navegador de Readium, con índice y enlaces externos confirmados
* `Función` Memoria de la posición de lectura: la última posición de cada libro se guarda bajo la huella de su contenido (clave rápida al abrir, luego SHA-256 del archivo completo) y se restaura en la siguiente apertura; `Empezar desde el principio` la borra
* `Función` Interfaz del lector: título del libro y capítulo actual en la barra de herramientas, barra de progreso con posición sintética y porcentaje, modo inmersivo con un toque en el centro, zonas de toque y teclas de volumen para pasar páginas, y conmutador de modo de desplazamiento
* `Función` Panel de preferencias de lectura: el tamaño del texto, la fuente, el interlineado, los márgenes, el espaciado de párrafos, la alineación, los guiones, los estilos del editor, el número de columnas y el diseño paginado o de desplazamiento se aplican de inmediato y se recuerdan para todos los libros; temas claro, sepia y oscuro más `Seguir al host`, con la barra de herramientas y las barras del sistema recoloreadas a juego
* `Función` Importación de fuentes: los archivos TTF y OTF elegidos con el selector de documentos del sistema se validan (firma SFNT, tabla `name`, 20 MB por archivo, 10 fuentes), se guardan de forma privada en `files/fonts/<sha256>` y se sirven al navegador de Readium como declaraciones `@font-face`; las fuentes importadas aparecen en el panel de preferencias junto a las integradas y pueden eliminarse allí
* `Función` Libros CJK verticales y de derecha a izquierda: la progresión de lectura sigue a la publicación (las zonas de toque se invierten en los libros de derecha a izquierda), los libros japoneses / chinos con progresión de página de derecha a izquierda se muestran en vertical mediante Readium CSS, una preferencia `Dirección del texto` fuerza el texto horizontal o vertical, y la dirección del diseño de la interfaz es independiente del libro
* `Función` Libros de diseño fijo: `Página x de N` en la barra de progreso, una preferencia `Doble página` (auto = dos páginas en horizontal, una página, dos páginas) con las preferencias de texto ocultas, y el zoom de pellizco de Readium
* `Función` Búsqueda de texto completo: la entrada `Buscar` de la barra de herramientas abre un panel de resultados que carga 50 coincidencias a la vez (hasta 500), agrupadas por capítulo con su contexto; tocar una coincidencia salta a ella y la resalta en la página, con anterior / siguiente en una barra sobre el progreso
* `Función` Marcadores: un icono de la barra de herramientas añade o quita un marcador de la página actual (con el capítulo y un extracto del texto), y un panel `Marcadores` los lista del más reciente al más antiguo con saltar, eliminar y borrar todo; se guardan por libro (hasta 500) junto a la posición de lectura
* `Función` Controles de lectura: las zonas de toque pueden desactivarse o fijarse en izquierda / derecha o arriba / abajo, los teclados físicos pasan página con las flechas, las teclas de página y el espacio, y el texto seleccionado ofrece copiar, compartir, búsqueda web y las aplicaciones de procesamiento de texto del sistema
* `Función` Enlaces: los enlaces internos del libro se abren en el lector y la tecla atrás vuelve a donde estaba, las notas al pie y finales se abren en un diálogo, y los enlaces externos se abren tras confirmar o, si así lo elige, directamente en el navegador; los enlaces de otros esquemas se rechazan
* `Función` Imágenes: tocar una imagen la abre a pantalla completa con su pie
* `Función` Lectura en voz alta: el menú desplegable lee el libro desde la página actual con el motor de texto a voz del sistema, resalta la frase que se está leyendo y pasa las páginas; una barra bajo la página y una notificación multimedia ofrecen reproducir / pausar, frase anterior / siguiente y detener, los botones de los auriculares funcionan, la velocidad, el tono, el idioma y la voz son ajustables, la lectura continúa con la pantalla apagada y se detiene al cerrar el lector
* `Función` Temporizador de apagado para la lectura en voz alta (15 / 30 / 60 minutos o el final del capítulo), interruptor para mantener la pantalla encendida y `Continuar en segundo plano` (desactivado por defecto): con él activado, la voz continúa tras cerrar el lector hasta el final del libro o del temporizador, la notificación permite pausar, detener o volver a abrir el libro en la frase leída, y al volver a abrir el mismo libro la voz continúa donde va; la posición de lectura se guarda cuando una voz en segundo plano se detiene
* `Función` Los libros se leen en su lugar a través del descriptor de archivo concedido, con lecturas posicionales; nada se copia ni se extrae al almacenamiento
* `Función` Interfaz, instrucciones, README y changelog en 10 idiomas
* `Función` Lanzador independiente: el icono de la aplicación abre una cuadrícula de libros recientes (portada, título, autor, progreso y última lectura, hasta 100) y un botón `Abrir EPUB` que elige un libro con el selector de documentos del sistema; los libros elegidos conservan un permiso de lectura persistente y se reabren desde la cuadrícula, un libro cuyo archivo desapareció se marca como no disponible, y una pulsación larga quita un libro y libera su permiso
* `Función` Apertura desde otras aplicaciones: los administradores de archivos, navegadores y aplicaciones de correo pueden entregar un EPUB `content://` al lector mediante `ACTION_VIEW`; el libro se abre como cualquier otro pero no aparece en el lanzador, salvo que `Añadir a libros recientes` en el menú desbordante logre conservar el acceso concedido por el remitente (si no puede, lo rechaza); las rutas `file://`, las solicitudes sin permiso de lectura y las carpetas se rechazan
* `Función` Página de ajustes e historial de versiones: el menú del lanzador y el menú desbordante del lector abren una página de ajustes para el tema, las zonas de toque, las teclas de volumen, la velocidad, el tono y el temporizador de sueño predeterminado de la lectura en voz alta, los enlaces externos y los datos que guarda el complemento (posiciones de lectura, libros recientes, fuentes importadas, preferencias, cada uno borrado tras confirmar), con una sección Acerca de, el historial de versiones integrado y una comprobación manual de actualizaciones que solo consulta GitHub al tocar y abre la página de la versión en el navegador (sin descargas, `Ignorar esta versión` se recuerda)
* `Función` Servicio de capacidades EPUB para el anfitrión AutoJs6 (hoja de ruta P5.2): el servicio Binder `org.autojs.plugin.EPUB` abre un libro desde el descriptor de solo lectura del anfitrión y responde con metadatos, índice, orden de lectura, texto de capítulos (texto plano o Markdown ligero, paginado), recursos a través de una tubería, búsqueda de texto completo y recuento de posiciones; como máximo hay 8 libros abiertos a la vez, un libro inactivo se cierra a los 5 minutos, cada solicitud se comprueba contra sus límites y solo el anfitrión AutoJs6 puede llamar al servicio
* `Función` Sesión de lectura dirigida por el anfitrión sobre el contrato EPUB (hoja de ruta P5.3): `openReader` abre el libro, emite un token de sesión de un solo uso y deja el lanzamiento al anfitrión, que inicia explícitamente la Activity del lector con ese token; la sesión informa después los eventos `open`, `progress` (como máximo cada 500 ms), `bookmark`, `error` y `close` con una sola generación y una secuencia estrictamente creciente, acepta `goTo` (locator, href o progresión), `navigate` (página o capítulo), `setPreferences` (el subconjunto de preferencias del contrato; las claves desconocidas se informan, no se aplican), `getBookmarks` y `getState`, sustituye a una sesión anterior, se cierra a los 60 s si ningún lector la reclama, y un `close` del anfitrión deja el lector abierto salvo que pida terminarlo
* `Corrección` Advertencias de lectura de SDK XML v4 con AGP 9.1 y comprobaciones de alineación nativa de APK activadas por error al ensamblar pruebas unitarias JVM, mediante los plugins de compilación compartidos 1.8.3
* `Corrección` Un fallo al escribir el progreso (carpeta del libro eliminada, almacenamiento no escribible) ya no bloquea el lector; ese registro se pierde y la lectura continúa
* `Corrección` El lector ya no muere junto con el anfitrión cuando AutoJs6 se detiene o se actualiza mientras se lee su proveedor de ajustes; esa lectura simplemente falla y no se aplican el idioma / modo nocturno del anfitrión
* `Corrección` Una sesión del anfitrión cuyo intent de inicio llega a un lector que ya está en la cima de su tarea (entrega single-top, por ejemplo después de que un script dejara el lector abierto) se abre ahora en un lector nuevo en lugar de esperar sin reclamar hasta el tiempo límite de 60 s; el lector anterior termina como si fuera reemplazado (hoja de ruta P6.2)
* `Corrección` Un libro cuyo XML de NCX / OPF está truncado o malformado ahora falla de forma segura: el servicio responde `PARSE_FAILED` y el lector muestra su panel de apertura fallida, en lugar del código `INTERNAL` o de un cierre inesperado por el `AssertionError` que lanza el analizador XML de Readium (hoja de ruta P7.1)
* `Corrección` Una página de `search` se limita a 50 s en el lado del plugin y responde `TIMEOUT` cuando la consulta solo coincide al final de un libro enorme (50 000 recursos), de modo que el hilo Binder ya no sigue ocupado más allá del propio tiempo límite de llamada de 60 s del anfitrión (hoja de ruta P7.1)
* `Corrección` Cada WebView de página que Readium crea en el lector lleva ahora una frontera además de la configuración propia de Readium: sin acceso al sistema de archivos ni a proveedores de contenido y con los dos interruptores de origen cruzado para file URL apagados, mientras JavaScript sigue activado para Readium (hoja de ruta D6); la revisión de las fronteras del WebView, del contenedor y de los componentes queda registrada en `docs/dev/security-boundaries.md` (hoja de ruta P7.2)
* `Corrección` Si el proceso del lector muere por una excepción no capturada, la posición de lectura actual se escribe primero en disco, de forma sincrónica, antes de que actúe el manejo de fallos del propio sistema; el plugin no escribe registros ni planta ningún árbol de Timber, así que ningún título, ruta o texto de libro llega jamás a logcat (hoja de ruta P7.7)
* `Corrección` Elegir una colección TrueType u OpenType (`.ttc` / `.otc`) como fuente de lectura ahora informa de que las colecciones de fuentes no son compatibles, en lugar de decir que el archivo no es una fuente; encontrado al ejecutar la matriz de compatibilidad dispositivo x escenario registrada en `docs/dev/compatibility-matrix.md` (hoja de ruta P7.3)
* `Corrección` Accesibilidad: los cuatro deslizadores del panel de preferencias de lectura (tamaño del texto, márgenes de página, altura de línea, espaciado de párrafos) llevan ahora etiquetas que un lector de pantalla puede pronunciar, y la barra de herramientas del lector crece con los tamaños de fuente grandes del sistema en lugar de recortar el subtítulo del capítulo; lo respalda una auditoría de instrumentation sobre etiquetas, objetivos táctiles de 48 dp, escala de fuente 1.3x, modo nocturno, RTL forzado, paginación con teclado y orientación horizontal (hoja de ruta P7.6)
* `Corrección` La lectura en voz alta ya no espera indefinidamente a un motor de voz que nunca termina de inicializarse (el Google TTS sin datos de voz del emulador API 24 hace exactamente eso): tras 20 segundos el lector informa de que no hay ningún motor utilizable y vuelve al reposo, y una sesión que llegue más tarde se cierra (hoja de ruta P7.3)
* `Mejora` Tamaño del APK de release: el reproductor DiViNa que Readium incluye en los assets del navegador (427 KB, nunca usado por un lector EPUB) queda fuera de los assets combinados y la regla keep general del paquete del plugin desaparece, de modo que R8 también reduce las clases propias del plugin; el APK de release pasa de 3,922,786 B tras P5 a 3,328,220 B (hoja de ruta P7.5, detalles en `docs/dev/release-size.md`)
* `Dependencia` Se añade Readium Kotlin Toolkit 3.4.0 (`readium-shared`, `readium-streamer`, `readium-navigator`, `readium-navigator-media-tts`)
* `Dependencia` Se añade `androidx.media3:media3-session` 1.11.0 (ya incluido por `readium-navigator-media-tts`; declarado directamente para el servicio en primer plano de lectura en voz alta)
* `Dependencia` Se añade `org.jsoup:jsoup` 1.23.2 (ya incluido por `readium-shared`; declarado directamente para la extracción del texto de capítulos del servicio EPUB)
