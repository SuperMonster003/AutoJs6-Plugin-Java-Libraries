******

### Historial De Versiones

******

# v1.0.2

###### 2026/12/01

* `Corrección` Cuando la apariencia del plugin no coincidía con la del sistema (por ejemplo, un sistema claro con el plugin siguiendo un AutoJs6 oscuro), un arranque en frío mostraba primero el modo y el idioma del sistema y luego saltaba a los del plugin. Ahora el plugin recuerda el último idioma, modo y color de tema de AutoJs6, así que la primera pantalla de un arranque en frío ya los usa; en Android 12 y posteriores además comunica su apariencia al sistema, así que desde el segundo inicio después de instalarlo la pantalla de inicio también la usa desde el principio (en Android 11 y anteriores la pantalla de inicio sigue al sistema)

# v1.0.1

###### 2026/11/20

* `Mejora` La página del historial de versiones ahora se expande o contrae por versión: una versión contraída muestra su fecha y el número de entradas por categoría, una expandida nombra cada categoría una sola vez; todas las versiones se pueden expandir o contraer a la vez, la más reciente se abre expandida y el subtítulo muestra el nombre del plugin
* `Mejora` Se reescribieron las instrucciones del Centro de plugins en cinco partes: primeros pasos, funciones principales, uso en scripts, requisitos y preguntas frecuentes
* `Dependencia` Se añadió Jetpack Compose BOM 2026.09.00 (página Historial de versiones)
* `Dependencia` Se actualizaron los plugins de compilación compartidos versión 1.9.1 -> 1.9.7

# v1.0.0

###### 2026/11/05

* `Aviso` Requiere AutoJs6 6.8.1 (build 6641) o posterior
* `Aviso` Desde AutoJs6 6.8.0, Apache Commons Lang3, Commons IO y Jackson ya no vienen incluidos; con este plugin instalado y activado, los scripts usan las clases de estas bibliotecas por su nombre completo como con AutoJs6 6.7.0, y los scripts existentes no necesitan cambios
* `Función` Apache Commons Lang3 3.18.0, Apache Commons IO 2.8.0 y Jackson 2.13.4.2 (core y annotations 2.13.4), las versiones que incluía AutoJs6 6.7.0
* `Función` El plugin es solo un paquete de recursos: AutoJs6 carga las clases directamente del plugin, ejecutar scripts nunca inicia el proceso del plugin y el plugin no pide ningún permiso
* `Función` Las aplicaciones empaquetadas con AutoJs6 pueden llevar estas clases (encontradas analizando los scripts, o marcadas en la lista de bibliotecas) y usarlas después en dispositivos sin el plugin
* `Función` La página del plugin muestra la versión, la licencia y el paquete Java de cada biblioteca, un ejemplo, los archivos NOTICE y el historial de versiones
* `Función` La página del plugin sigue el idioma, el modo nocturno y el color de tema de AutoJs6, y el sistema cuando AutoJs6 no está instalado o no se pueden leer sus ajustes
* `Dependencia` Se agrega AutoJs6 Common Plugin API
* `Dependencia` Se agrega desugar_jdk_libs_nio 2.1.5
