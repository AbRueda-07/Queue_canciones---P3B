Spotify Queue Simulation - Programación III

Simulación tipo Spotify utilizando una estructura de datos Cola (FIFO) implementada manualmente desde cero en Java.

Proyecto desarrollado con arquitectura modular usando Maven, separando la estructura de datos en una librería independiente.

Estructura del Proyecto:

/umg.edu.gt.data-structure.queue   → Librería de estructura de datos
/queueHandler                      → Simulación de reproducción
/README.md                   → Instructivo de como se realizo el proyecto
/evidencias                  → capturas de como se ve la implementacion de comandos.

Como compilar la Libreria :

Librería de Cola Propia:

En mi proyecto:
umg.edu.gt.data-structure.queue

Características:

-Implementación genérica Queue<T>
-Clase interna Node<T>
-eferencias privadas head y tail
-ariable interna size
-Operaciones en O(1)
-Manejo correcto cuando la cola queda vacía
-Excepción controlada si se hace dequeue() en cola vacía

Métodos Implementados:

-enqueue(T item)
-dequeue()
-peek()
-sEmpty()
-size()

Compilar e instalar la librería:
Desde la carpeta:
umg.edu.gt.data-structure.queue

Se debe ejecutar este comando: 
 mvn clean install
Esto instala la librería en el repositorio local de Maven.

Simulación de Reproducción:

En mi proyecto:
queueHandler

Modelo Song:

-title
-artist
-duration (5 a 30 segundos)
-priority (1 = alta, 2 = normal)

Simulación:

-Reproducción segundo a segundo
-Uso de Thread.sleep(1000)
-Logs detallados
-Progreso visual
-Ejecución completa desde consola

Ejemplo:
[LOG] Now playing: All of Me - John Legend (10s)
[LOG] Playing: All of Me [#---------] 1s / 10s
[LOG] Playing: All of Me [##--------] 2s / 10s
[LOG] Playing: All of Me [###-------] 3s / 10s
[LOG] Playing: All of Me [####------] 4s / 10s
[LOG] Playing: All of Me [#####-----] 5s / 10s
[LOG] Playing: All of Me [######----] 6s / 10s
[LOG] Playing: All of Me [#######---] 7s / 10s
[LOG] Playing: All of Me [########--] 8s / 10s
[LOG] Playing: All of Me [#########-] 9s / 10s
[LOG] Playing: All of Me [##########] 10s / 10s
[LOG] Finished: All of Me

Sistema de Prioridad:

Implementación usando dos colas internas:

-Cola de alta prioridad
-Cola de prioridad normal

Reglas:

-Prioridad 1 se reproduce primero
-FIFO respetado dentro de cada prioridad
-No se utilizó PriorityQueue

Extensiones Implementadas:

Se implementaron las siguientes mejoras:

-Historial de canciones reproducidas
-Barra de progreso visual

Cómo Compilar el Handler:

Desde la carpeta:
queueHandler

Ejecutar:
mvn clean package

Cómo Ejecutar la Simulación

Desde:
queueHandler

Ejecutar:
mvn exec:java "-Dexec.mainClass=umg.edu.gt.handler.Main"

EXTRA:
-Se utilizó una cola enlazada manual para garantizar O(1)
-Se separó la lógica en módulos Maven
-Se implementó prioridad mediante dos colas internas
-La simulación de duración se realiza usando Thread.sleep(1000)
-Se implementó barra proporcional usando cálculo matemático con redondeo
 int progressBars = (int) Math.round((double) i * 10 / total);                   
