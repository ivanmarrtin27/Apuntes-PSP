# Corrección: PSP Tarea 3, aplicación multihilos

| Campo | Valor |
|---|---|
| Módulo | Programación de Servicios y Procesos (PSP) |
| Tarea | Tarea 3 (multihilos): venta de entradas en tres taquillas y laboratorio fotográfico |
| Fecha de recepción | 2026-12-22 |
| Nota final | **7,32 / 10** |

Código: [MartinMolinaIvan_PSP_TareaAplicacionMultihilos](https://github.com/ivanmarrtin27/MartinMolinaIvan_PSP_TareaAplicacionMultihilos). Identificación comprobada contra el proyecto local: coinciden `Concierto`, `HiloTaquilla`, `TaquillaRunnable`, `TareaImpresion` y el monitor cada 250 ms.

## Calificaciones

| Apartado | Nota | Peso |
|---|---|---|
| Ejercicio 1, venta de entradas | 8,65 | 50 % |
| Ejercicio 2, laboratorio fotográfico | 6,00 | 50 % |
| **Calificación del CE** | **7,32** | 100 % |

El texto de la corrección no indica la letra del CE.

Puntos perdidos: A2 validación (−0,10), A3 hilos (−0,50), A8 informe (−0,50), A9 interrupciones (−0,25), B3 servicio de ejecución (−1,00), B4 `Future` (−1,00), B6 seguimiento (−0,75), B9 informe final (−1,00), B10 cierre de ejecutores (−0,25).

## Lecciones para próximas tareas

1. **Usar solo herramientas de sincronización vistas en clase.** Fue la causa del 0 en B3, B4 y B9, y también restó en A8.
2. **El monitor solo lee el contador.** Los `Future` se recogen en el hilo principal; si el monitor espera en `Future.get()`, deja de mostrar el progreso.
3. **No publicar el informe sin comprobar que la espera ha terminado.** Una pausa fija puede quedarse corta.
4. **Rechazar nombres en blanco** al crear el objeto, con `isBlank()`.
5. **Validar que los objetos recibidos no sean nulos** en los constructores de las clases que se ejecutan en hilos.
6. **Si se interrumpe un `join()`,** salir del método tras avisar o esperar a que terminen todos antes de informar.
7. **Mantener lo que ya puntúa al máximo:** comprobación y registro protegidos en una sola operación, pausa fuera del bloqueo, orden de envío conservado, recuperación de pendientes y causa de los fallos.

## Texto original íntegro

```text
Muy buenas, Iván.

Has resuelto bien la venta simultánea de entradas y el cálculo de los encargos. Destaca cómo proteges el aforo y cómo identificas cada resultado. La mejora principal está en el seguimiento del laboratorio, donde la espera de los justificantes impide mostrar el progreso cada 250 ms.

1 · Venta concurrente de entradas en tres taquillas
Indicador	Puntuación máxima	Puntuación obtenida	Comentario
Total del ejercicio	10,00	8,65	 
A1. Estructura y clases	0,75	0,75	Separas los datos de clientes y entradas, la venta y la atención de cada cola. Las tres taquillas reutilizan la misma lógica.
A2. Validación de datos	0,75	0,65	Compruebas el aforo y las cantidades. En Cliente aceptas un nombre formado solo por espacios. Usa isBlank() para rechazarlo antes de iniciar la venta.
A3. Creación y arranque de hilos	1,50	1,00	Usas Thread, Runnable y una lambda. Arrancas las tres taquillas antes de esperar a que terminen. Sin embargo, en la clase HiloTaquilla no validas que la taquilla sea nula. Lo mismo te ocurre en TaquillaRunnable
A4. Atención de las colas	1,00	1,00	Respetas el orden de cada cola, esperas 100 ms por cliente y sigues atendiendo tras un rechazo.
A5. Lógica de venta	1,25	1,25	Creas una entrada por localidad, numeras desde 1 y rechazas la petición completa si no cabe. Las plazas quedan disponibles para el siguiente cliente.
A6. Sincronización del concierto	2,00	2,00	Las tres taquillas comparten un concierto. Proteges en una sola operación la comprobación del aforo, la numeración y el registro. La pausa queda fuera del bloqueo.
A7. Coordinación de los hilos	0,75	0,75	En la ejecución normal esperas a las tres taquillas con join() antes de generar el informe.
A8. Mensajes e informe de ventas	0,75	0,25	Identificas al hilo y al cliente, indicas las entradas asignadas o el motivo del rechazo y muestras el listado y el saldo final. Sin embargo, en el método getEntradasVendidas haces uso de métodos de sincronización que no se han visto en clase.
A9. Excepciones e interrupciones	0,75	0,50	Restauras la interrupción y detienes la taquilla afectada. En Principal, si se interrumpe un join(), todavía llamas a mostrarInforme(). Sal del método tras avisar o espera a que terminen las tres taquillas.
A10. Calidad y presentación	0,50	0,50	El código está bien organizado y usas la librería Entrada para leer el aforo sin confundirla con tu clase de entradas.
2 · Gestión de encargos en un laboratorio fotográfico
Indicador	Puntuación máxima	Puntuación obtenida	Comentario
Total del ejercicio	10,00	6,00	 
B1. Estructura y clases	0,75	0,75	Separas los datos del encargo, el justificante y el trabajo de impresión. Los campos finales mantienen estables los datos durante la ejecución.
B2. Tareas Callable	1,25	1,25	Validas el encargo, simulas su duración y devuelves el importe en céntimos junto con el identificador y el hilo. El fallo simulado del encargo 4 permite comprobar el tratamiento de errores.
B3. Servicio de ejecución	1,00	0,00	Envías los seis encargos a un grupo fijo de tres hilos y aprovechas las máquinas que van quedando libres. Sin embargo, haces usos de métodos de sincronización que no han sido vistos en clase.
B4. Gestión de Future	1,00	0,00	Con LinkedHashMap conservas el orden de envío y la relación de cada encargo con su resultado, aunque las impresiones acaben en otro orden. Sin embargo, haces usos de métodos de sincronización que no han sido vistos en clase.
B5. Contador compartido	1,00	1,00	Compartes un único AtomicInteger y lo incrementas después de crear el justificante. El encargo fallido queda fuera del recuento.
B6. Seguimiento periódico	1,25	0,50	Programas el monitor cada 250 ms, pero lo dejas esperando dentro de Future.get(). En la prueba solo mostró el contador inicial de 0. Deja al monitor la lectura del contador y recoge los resultados en el hilo principal.
B7. Tiempos de espera y pendientes	1,00	1,00	Limitas la espera a 500 ms por consulta, guardas los identificadores pendientes y continúas con los demás. Después recuperas los resultados que faltaban.
B8. Excepciones e interrupciones	0,75	0,75	Distingues los fallos de impresión de los tiempos de espera y recuperas la causa de la excepción. También restauras el estado de interrupción.
B9. Informe final	1,00	0,00	En el informe aparecen los seis encargos una sola vez. Los cinco completados suman 12,35 € y el cuarto figura como fallido con su causa. Haces uso de métodos de sincronización que no hemos visto en clase.
B10. Cierre de ejecutores	0,50	0,25	Cierras ambos ejecutores, pero esperar 750 ms no garantiza que el monitor haya terminado de registrar los resultados. Coordina ese final antes de imprimir el informe.
B11. Calidad y presentación	0,50	0,50	Usas nombres claros, constantes para los tiempos y la librería Entrada para iniciar la prueba. Las tareas de Gradle permiten elegir el ejercicio.
Calificación del criterio de evaluación
Apartado	Máxima	Obtenida	Peso
Calificación del CE	10,00	7,32	100 %
Ejercicio 1	10,00	8,65	50 %
Ejercicio 2	10,00	6,00	50 %
Aspectos a mejorar
Debes usar solo herramientas de sincronización que hemos visto en clase.
Deja al monitor libre para mostrar el progreso y recoge los justificantes desde el hilo principal.
Antes de publicar un informe, comprueba que la espera haya terminado correctamente. Una pausa fija puede quedarse corta.
Rechaza los nombres en blanco al crear el cliente para evitar que la venta falle más tarde.
Lo que has hecho bien
Proteges la venta completa sin bloquear a las demás taquillas durante la atención.
Conservas el orden de los encargos y recuperas los resultados que habían quedado pendientes.
Identificas el fallo de la impresora y calculas el coste únicamente con los trabajos completados.
¡Enhorabuena, Iván! Has resuelto con precisión la parte más delicada de las ventas. Prueba ahora a separar el monitor de la recogida de resultados y comprueba cómo evoluciona el contador mientras trabajan las tres máquinas.
```
