# Corrección: PSP Tarea 5: Tarea Presencial con ordenador

| Campo | Valor |
|---|---|
| Módulo | Programación de Servicios y Procesos (PSP) |
| Tarea | Tarea presencial: procesos (Generador, Orquestador, Sumador) y sala de estética |
| Fecha de recepción | 2026-12-22 |
| Nota final | **7,82 / 10** (media de siete CE) |

Código: [1Trimestre-PSP-Examen-TareaPresencial1](https://github.com/ivanmarrtin27/1Trimestre-PSP-Examen-TareaPresencial1) (privado). Identificación comprobada contra el proyecto local `TareaPresencial1-PSP-MartinMolinaIvan`: coinciden `Orquestador`, `Sumador`, `SalaEstetica` y la dueña.

## Calificaciones por CE

| Ejercicio | CE | Nota | Peso en la programación |
|---|---|---|---|
| Procesos | 1.f | 7,50 | 12 (RA1) |
| Procesos | 1.h | 8,50 | 12 (RA1) |
| Procesos | 1.i | 4,25 | 12 (RA1) |
| Sala de estética | 2.c | 10,00 | 9,75 (RA2) |
| Sala de estética | 2.e | 10,00 | 9,75 (RA2) |
| Sala de estética | 2.f | 10,00 | 9,75 (RA2) |
| Sala de estética | 2.h | 4,50 | 9,75 (RA2) |

## Lecciones para próximas tareas

1. **Usar `long` en las sumas** (Sumadores y Orquestador). Probar con dos valores de 1 500 000 000: debe salir 3 000 000 000.
2. **Validar argumentos antes de crear ficheros o arrancar hilos:** negativos, número de argumentos incompleto y repartos incompatibles con el total. No descartar valores sin avisar.
3. **Si un dato no es válido, avisar al padre con un código de error** y no publicar una suma incompleta.
4. **Si falla el arranque del segundo proceso,** no dejar el primero funcionando sin supervisión.
5. **Respetar la estructura del enunciado:** nombre del proyecto `TareaPresencial1` y paquete `ejercicio1`.
6. **Implementar todos los métodos solicitados,** como `dividirFichero`, sin dejar su lógica en `main`.
7. **Documentar** clases, métodos, comunicación entre procesos, hilos y estado compartido. Es donde más se perdió (1.i y 2.h).
8. **No cerrar los flujos a mano:** una excepción antes de `close()` deja el recurso abierto.
9. **Comprobar la generación de datos:** con un mínimo de 120 se generaba siempre 120.
10. **Prever los turnos pendientes si se interrumpe la dueña.**
11. **Mantener lo que ya puntúa al máximo:** arrancar los dos sumadores antes de esperar, separar resultados y errores, un mismo monitor para cola y plazas, atención fuera del monitor y cierre que atiende los turnos pendientes.

## Texto original íntegro

```text
Muy buenas, Iván.

Has conseguido que los dos ejercicios funcionen con los ejemplos del enunciado. Destaca cómo coordinas los hilos de la sala y cómo dejas que terminen los turnos pendientes. En el primer ejercicio hay dos problemas que pueden pasar inadvertidos, porque el programa muestra un resultado aunque falten números o la suma supere el límite de int.

1 · Procesos y trabajo en paralelo
Indicador	CE 1.f	CE 1.h	Comentario
FH1
Arquitectura multiproceso	—	1,00
/1,00	Separas la generación, la coordinación y la suma en procesos distintos.
FH2
Parámetros del Orquestador	0,75
/0,75	—	Recoges los cinco parámetros en el orden indicado.
FH3
Lanzamiento y comunicación con el Generador	1,00
/1,00	1,00
/1,00	El Generador recibe la cantidad, el mínimo y la ruta correctamente.
FH4
Generación y creación de numeros.txt	1,25
/2,00	—	El fichero contiene los valores separados por comas. Con un mínimo de 120 generas siempre 120.
FH5
Espera y finalización del Generador	—	1,25
/1,25	Esperas a que el Generador termine y compruebas el resultado antes de leer.
FH6
Lectura y división del original	0,50
/1,50	0,25
/0,25	Respetas el reparto 20 y 10. Si pido 5 valores y dos partes de 2, descartas el quinto sin avisar.
FH7
Creación de los temporales	1,00
/1,00	0,50
/0,50	Generas los dos temporales con los nombres y el formato pedidos.
FH8
Lanzamiento y comunicación con los Sumadores	0,75
/0,75	1,25
/1,25	Lanzas cada Sumador con la ruta absoluta de su parte.
FH9
Ejecución paralela de los Sumadores	—	2,50
/2,50	Arrancas los dos sumadores antes de leer o esperar al primero.
FH10
Lectura y cálculo de sumas parciales	0,25
/1,00	—	El cálculo habitual funciona. Al sumar dos valores de 1 500 000 000, cada parcial se vuelve negativo.
FH11
Comunicación y recuperación de sumas	2,00
/2,00	—	Recuperas cada parcial por la salida estándar y mantienes separados los errores.
FH12
Finalización de los Sumadores	—	0,50
/1,25	Esperas a ambos procesos y verificas los códigos. Si falla el segundo arranque, el primero puede quedar sin supervisión pudiendo quedarse funcionando a pesar de que el proceso padre haya finalizado debido a la excepción lanzada por el segundo proceso.
FH13
Integración y finalización	—	0,25
/1,00	Muestras ambos parciales y el total. Dos parciales positivos y correctos llegaron a producir un total negativo. Como dice el enunciado, hay que realizar una operación aritmética intensiva de suma de grandes volúmenes de datos, es decir, de números muy grandes, y es en esa situación donde la suma no se calcula bien.
Total por CE	7,50	8,50	 
1 · Organización, validación y errores
Indicador	CE 1.i	Comentario
I1
Estructura y organización	0,25
/0,75	Gradle localiza las fuentes, pero faltan el nombre de proyecto TareaPresencial1 y el paquete ejercicio1.
I2
Métodos solicitados	0,75
/1,00	Implementas cuatro de los cinco métodos. La división está escrita directamente en main.
I3
Documentación del código	0,00
/2,50	Falta documentar las clases, los métodos y la comunicación entre procesos.
I4
Validación de argumentos	0,25
/1,25	Detectas texto y algunas cantidades de argumentos incorrectas. Aceptas tamaños negativos y repartos incompatibles con el total.
I5
Funcionamiento normal	0,50
/0,50	El ejemplo del enunciado y el reparto impar de 2 y 3 funcionan.
I6
Presentación de resultados	0,25
/0,25	Muestras las etapas de ejecución, los dos parciales y el total de forma clara.
I7
Gestión y cierre de recursos	0,25
/0,75	Cierras los flujos manualmente. Una excepción antes de close() puede dejar el recurso abierto.
I8
Excepciones y comunicación de errores	2,00
/3,00	Detectas errores de acceso, pero el Sumador acepta datos corruptos y devuelve una suma incompleta como válida.
Total por CE	4,25	 
2 · Hilos, sala compartida y sincronización
Indicador	CE 2.c	CE 2.e	CE 2.f	Comentario
CEF1
Parámetros e inicialización	0,75
/0,75	1,00
/1,00	—	Recoges el número de sillas y clientes y preparas el estado inicial.
CEF2
Diseño y recurso compartido	1,00
/1,00	1,50
/1,50	—	Centralizas el estado en la sala y separas las tareas de la dueña y los clientes.
CEF3
Hilo de la dueña	1,50
/1,50	—	—	La dueña trabaja en un hilo independiente y atiende un turno cada vez.
CEF4
Hilos de los clientes	2,25
/2,25	—	—	Creas un hilo distinto para cada cliente y le asignas su identificador.
CEF5
Inicio y recurso común	1,50
/1,50	1,50
/1,50	—	Todos los hilos reciben la misma instancia de SalaEstetica y arrancan con start().
CEF6
Mecanismos de sincronización	—	—	0,75
/0,75	Usas el monitor de la sala para coordinar llegadas, espera y cierre.
CEF7
Exclusión mutua	—	—	1,50
/1,50	Proteges la comprobación de plazas y su reserva dentro de la misma sección crítica.
CEF8
Entrada y ocupación de sillas	0,50
/0,50	1,25
/1,25	1,25
/1,25	Cada persona admitida ocupa una silla y queda registrada en la cola.
CEF9
Clientes rechazados	0,50
/0,50	1,00
/1,00	—	Cuando no quedan plazas, rechazas al cliente sin modificar el turno de los demás.
CEF10
Espera de la dueña	—	—	1,25
/1,25	La dueña espera sin consumir CPU y vuelve a comprobar si hay trabajo al despertar.
CEF11
Clientes pendientes y despertar	—	1,25
/1,25	1,25
/1,25	Registras al cliente antes de despertar a la dueña y conservas los turnos pendientes.
CEF12
Liberación de sillas y atención individual	—	1,50
/1,50	1,00
/1,00	Devuelves la silla al pasar a consulta y atiendes de uno en uno.
CEF13
Tiempo y secciones críticas	1,00
/1,00	—	1,50
/1,50	Los diez segundos de atención transcurren fuera del monitor. Pueden seguir entrando clientes.
CEF14
Integridad del estado	—	1,00
/1,00	—	Mantienes coherentes la cola, el número de personas esperando y las sillas libres con entradas válidas.
CEF15
Prevención de bloqueos indefinidos	—	—	0,75
/0,75	El cierre despierta a la dueña aunque no haya clientes pendientes.
CEF16
Coordinación y fin de la simulación	1,00
/1,00	—	0,75
/0,75	Esperas las llegadas, señalas el cierre y dejas que la dueña termine los turnos pendientes.
Total por CE	10,00	10,00	10,00	 
2 · Calidad y funcionamiento de la simulación
Indicador	CE 2.h	Comentario
H1
Estructura y organización	0,25
/0,75	Gradle localiza las fuentes, pero faltan el nombre de proyecto TareaPresencial1 y el paquete ejercicio1.
H2
Documentación del código	0,50
/2,50	Explicas la entrada, la espera y por qué la atención queda fuera del monitor. Faltan las responsabilidades de las clases, los hilos y el estado compartido.
H3
Validación de argumentos	0,25
/1,25	Rechazas texto, pero si solo paso 9 usas 3 sillas y 10 clientes. También aceptas cantidades negativas.
H4
Funcionamiento normal	0,75
/0,75	La prueba con 5 sillas y 8 clientes termina con 6 servicios y 2 rechazos.
H5
Situaciones especiales	0,25
/1,25	Con cero clientes cierras bien. Con −1 clientes falla la creación del array y la dueña sigue esperando.
H6
Mensajes en consola	0,50
/0,50	La consola muestra la configuración, las plazas, los rechazos, cada servicio y el cierre.
H7
Excepciones e interrupciones	2,00
/3,00	Restauras las interrupciones y las comunicas. Si se interrumpe la dueña, pueden quedar personas admitidas sin atender.
Total por CE	4,50	 
Resumen de calificaciones
Ejercicio	Criterio	Nota sobre 10
Procesos	CE 1.f	7,50
Procesos	CE 1.h	8,50
Procesos	CE 1.i	4,25
Sala de estética	CE 2.c	10,00
Sala de estética	CE 2.e	10,00
Sala de estética	CE 2.f	10,00
Sala de estética	CE 2.h	4,50
Nota final	Media de los siete CE	7,82

Aspectos a mejorar
Valida el reparto y las entradas de la sala antes de crear ficheros o arrancar hilos. Extrae la división al método dividirFichero solicitado.
Usa long en los sumadores y en el Orquestador. Si un dato no es válido, avisa al padre con un código de error y evita publicar una suma incompleta.
Documenta los procesos y el estado compartido. Prevé qué ocurre con los turnos pendientes si se interrumpe la dueña.
Lo que has hecho bien
Arrancas ambos sumadores antes de esperar y separas los resultados de los mensajes de error.
Proteges la cola y las plazas con el mismo monitor. Durante la atención de diez segundos los demás clientes pueden seguir entrando.
Al cerrar la sala permites que se atienda a todas las personas que ya tenían turno.
¡Enhorabuena por el trabajo con los hilos, Iván! Para mejorar el primer ejercicio, prueba a sumar dos valores de 1 500 000 000 y comprueba que obtienes 3 000 000 000. Es una forma sencilla de verificar que has corregido el cálculo de principio a fin.
```
