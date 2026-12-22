# Corrección: PSP Tarea 4: Sincronización Multihilos

| Campo | Valor |
|---|---|
| Módulo | Programación de Servicios y Procesos (PSP) |
| Tarea | Tarea 4 (sincronización): relevos y SuperMarket |
| Fecha de recepción | 2026-12-22 |
| Nota final | **8,75 / 10** (CE 2.j) |

Código: [MartinMolinaIvan_PSP_TareaSincronizacionMultihilos](https://github.com/ivanmarrtin27/MartinMolinaIvan_PSP_TareaSincronizacionMultihilos). Identificación comprobada contra el proyecto local: coinciden `Testigo`, `Corredor`, `Caja`, `SuperMarket` y `getCajas()`.

## Calificaciones

| Bloque | Máxima | Obtenida |
|---|---|---|
| Indicadores comunes | 4,00 | 3,45 |
| Ejercicio 1, relevos | 3,00 | 2,80 |
| Ejercicio 2, SuperMarket | 3,00 | 2,50 |
| **CE 2.j** (peso 7 en el RA2) | **10,00** | **8,75** |

Puntos perdidos: I1 estructura (−0,05), I6 excepciones e interrupciones (−0,50), I9 mensajes del último corredor (−0,20), I11 orden de las colas (−0,50).

## Lecciones para próximas tareas

1. **Garantizar el orden de la cola:** registrar el turno de cada cliente al incorporarse y comprobar que el orden de cobro coincide con el de entrada en cada caja.
2. **Decidir qué hace cada hilo si se interrumpe una espera:** cancelar o completar. No volver a esperar con la interrupción activa.
3. **Anunciar el final solo cuando se confirme que todos han terminado.**
4. **Capturar los errores de argumentos en el programa principal** y mostrar un ejemplo de uso válido, sin traza de Java.
5. **No entregar arrays internos:** devolver una copia.
6. **Tratar aparte el último turno:** el cuarto corredor no debe anunciar que pasa el testigo ni esperar.
7. **Mantener lo que ya puntúa al máximo:** condición en `while` sobre el mismo monitor, estado de la salida guardado, un monitor por caja, suma común protegida, `join()` antes del mensaje final y validaciones con mensajes concretos.

## Texto original íntegro

```text
Muy buenas, Iván.

Has conseguido que los cuatro corredores se turnen y que varias cajas puedan cobrar a la vez sin perder pagos. Tu siguiente paso es garantizar el orden de la cola y decidir qué debe hacer cada hilo cuando se interrumpe una espera.

Indicadores comunes
Indicador	Máxima	Obtenida	Comentario
I1. Estructura y diseño de clases	0,25	0,20	Separas bien ambos ejercicios. En SuperMarket, getCajas() entrega el array interno y permite sustituir una caja desde fuera. Devuelve una copia.
I2. Creación, identificación y lanzamiento de hilos	0,50	0,50	Inicias cuatro corredores y un hilo por cliente con start(). Los nombres e identificadores distinguen a cada participante.
I3. Validación de datos y lanzamiento de excepciones	1,00	1,00	Compruebas que el corredor esté entre 1 y 4 y que el testigo exista. En SuperMarket verificas M y N, los identificadores y las referencias necesarias para iniciar la compra.
I4. Finalización y coordinación de hilos	0,75	0,75	En ejecución normal esperas con join() a todos los participantes antes del mensaje final. 
I5. Calidad del código y documentación	0,25	0,25	Los nombres, la indentación y los comentarios permiten seguir los turnos y localizar dónde se protege cada recurso.
I6. Tratamiento de excepciones y gestión de interrupciones	1,25	0,75	En ambos ejercicios, si se interrumpe join(), puedes anunciar el final antes de tiempo. En Testigo vuelves a esperar con la interrupción activa. En SuperMarket detectas los argumentos incorrectos, pero la excepción llega al usuario con la traza de Java.
Subtotal	4,00	3,45	 
Ejercicio 1 · Relevos
Indicador	Máxima	Obtenida	Comentario
I7. Espera inicial y señal de salida	0,75	0,75	Guardas el estado de la salida y el primer turno. Incluso si un hilo llega tarde al monitor, puede consultar si le corresponde correr.
I8. Sincronización y paso del testigo	1,75	1,75	Proteges el turno con el mismo monitor. Al despertar, cada corredor comprueba la condición en un while y solo avanza el que tiene el testigo.
I9. Simulación, temporización y mensajes	0,50	0,30	Cada corredor participa una vez y respetas la pausa de dos segundos. El cuarto también anuncia que va a pasar el testigo y espera, aunque ya ha terminado la carrera. Deja esa parte solo para los tres primeros.
Subtotal	3,00	2,80	 
Ejercicio 2 · SuperMarket
Indicador	Máxima	Obtenida	Comentario
I10. Configuración y simulación de la compra	0,50	0,50	Lees M y N por argumentos, creas las cajas solicitadas y eliges al azar tanto la duración de la compra como la caja.
I11. Gestión de cajas, colas y sincronización	1,00	0,50	Cada caja atiende a una persona a la vez y las cajas pueden trabajar en paralelo. Se pierde el orden de llegada. Con ocho clientes y una caja, el 4 anunció su llegada antes que el 3, pero pagó después.
I12. Simulación del pago	0,50	0,50	Generas un importe por cliente y lo redondeas a céntimos. En las cuatro pruebas con dos argumentos válidos, cada cliente pagó una sola vez.
I13. Sincronización de Resultados	1,00	1,00	Todas las cajas suman sobre el mismo supermercado. Proteges la actualización completa y la lectura. Con 16 clientes y 3 cajas, los pagos sumaron 668,08 €, exactamente el total mostrado.
Subtotal	3,00	2,50	Los importes cuadran. Falta asegurar el orden de atención.
Resumen de calificaciones
Bloque	Máxima	Obtenida	Comentario
Indicadores comunes	4,00	3,45	Revisa la gestión de interrupciones y el acceso al array de cajas.
Ejercicio 1 · Relevos	3,00	2,80	El turno funciona. Ajusta el final del cuarto corredor.
Ejercicio 2 · SuperMarket	3,00	2,50	Los importes cuadran. Falta asegurar el orden de atención.
Calificación del CE 2j	10,00	8,75	 
Aspectos a mejorar
Registra el turno de cada cliente al incorporarse a la cola. Comprueba después que el orden de cobro coincide con el de entrada en cada caja.
Si se interrumpe una espera, decide si vas a cancelar o a completar la operación. Anuncia el cierre solo cuando confirmes que todos han terminado.
Captura los errores de argumentos en el programa principal y muestra un ejemplo de uso válido.
Lo que has hecho bien
Has separado la señal de salida del turno de cada corredor. Así la carrera mantiene el orden aunque cambie la velocidad de los hilos.
Utilizas un monitor por caja y proteges la suma común en el supermercado. Esto permite cobrar en paralelo y conservar el total.
Validas los datos antes de crear los objetos y explicas los errores con mensajes concretos.
¡Enhorabuena, Iván! Has resuelto muy bien la coordinación de ambos ejercicios. Prueba ahora a interrumpir una espera y a comparar los turnos con una sola caja. Son dos buenas maneras de poner a prueba tu solución.
```
