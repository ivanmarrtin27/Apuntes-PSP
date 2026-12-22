# Comentarios del profesor — Tareas PSP anteriores

Notas y observaciones recibidas sobre las tareas de Programación de Servicios y Procesos del primer trimestre. Las correcciones exigidas ya están incorporadas en `mis-tareas/Tarea-1-Comunicacion-entre-procesos-corregida` y `mis-tareas/Tarea-2-Comunicacion-entre-procesos-II-corregida`. La entrega original está en las mismas carpetas sin el sufijo `-corregida`.

## Notas

| Tarea | Nota | Desglose |
| --- | --- | --- |
| Tarea 1: Comunicación entre procesos (Tubería + Lector-Escritor) | **6,50** | R1 1,25 · R2 1,125 · R3 0,75 · R4 0 · R5 1,25 · R6 0,75 · R7 1 · R8 0,375 · R9 0 · R10 0 |
| Tarea 2: Comunicación entre procesos II | **8,75** | CE 1.e 9,5/10 · CE 1.g 8/10 (media) |
| [Tarea 3: Aplicación Multihilos](../curso/feedback/PSP-Tarea-3-Aplicacion-Multihilos.md) | **7,32** | Ejercicio 1 8,65 · Ejercicio 2 6,00 |
| [Tarea 4: Sincronización Multihilos](../curso/feedback/PSP-Tarea-4-Sincronizacion-Multihilos.md) | **8,75** | CE 2.j |
| [Tarea 5: Tarea Presencial con ordenador](../curso/feedback/PSP-Tarea-5-Tarea-Presencial-con-ordenador.md) | **7,82** | 1.f 7,50 · 1.h 8,50 · 1.i 4,25 · 2.c 10 · 2.e 10 · 2.f 10 · 2.h 4,50 |

---

## Feedback 1 — Tarea 1: Comunicación entre procesos (nota 6,50/10)

### Aspectos correctos

- Dos procesos (`DIR` y `FINDSTR`) con conexión salida→entrada y cierre del envío.
- `Lector` inicia `Escritor` en JVM independiente; stdin con el número; diez sucesores.
- Código claro; `catch` de `IOException` e `InterruptedException` separados en `Tuberia`.

### Correcciones exigidas (aplicadas en el código)

1. **Entrada del aula en `Lector`.** Usar `import org.iesalandalus.programacion.utilidades.Entrada;` y `Entrada.entero()` en lugar de `ES.leerEntero()`. En Gradle: repositorio JitPack y dependencia `implementation 'com.github.JRJimenezReyes:entrada:1.0.3'`.
2. **`Tuberia` sin bloqueo.** `pb2.redirectOutput(ProcessBuilder.Redirect.INHERIT)`; quitar la lectura de `proceso2.getInputStream()`; conservar la transferencia `pb1`→`pb2`; `waitFor` de ambos y mensaje final.
3. **stderr de los hijos.** `redirectError(INHERIT)` en `pb1`, `pb2` y en el `ProcessBuilder` de `Lector` antes de `start()`.
4. **`checkError()` tras cerrar `PrintWriter`.** En `Tuberia` y `Lector`; si falla, lanzar `IOException`.
5. **`Escritor`:** tratar `NumberFormatException` si la entrada no es un número.
6. **Gestión de excepciones.** `IOException` → `System.err` con la causa; `InterruptedException` → `Thread.currentThread().interrupt()` + mensaje. Mensajes concretos en `Lector`/`Escritor` (iniciar hijo / enviar / leer).
7. **Ortografía** en comentario de `Escritor`: «número».

### Rúbrica obtenida

| Criterio | Puntos |
| --- | --- |
| R1 | 1,25 |
| R2 | 1,125 |
| R3 | 0,75 |
| R4 | 0 |
| R5 | 1,25 |
| R6 | 0,75 |
| R7 | 1 |
| R8 | 0,375 |
| R9 | 0 |
| R10 | 0 |
| **Total** | **6,50 / 10** |

---

## Feedback 2 — Tarea 2: Comunicación entre procesos II (nota 8,75/10)

### Aspectos correctos

- Códigos del validador.
- Visualizador con espacios / cadenas vacías.
- Transformador y generador: un hijo por sesión.

### Correcciones exigidas (aplicadas en el código)

1. **E6 — `Visualizador`.** Capturar la conversión si repeticiones = `abc`; rechazar negativos (p. ej. `-3`); mostrar mensaje; **no** terminar con código 0 en silencio.
2. **G6 — `GeneraAleatorios`.** Al escribir `fin`, cerrar la entrada del hijo y hacer **`waitFor()`** antes de que el padre termine (no `destroy()` a ciegas).
3. **G7 — `GeneraAleatorios`.** Si `readLine()` devuelve `null` → aviso de cierre inesperado y fin del intercambio. Validar que la respuesta del hijo sea un entero en el rango **0–10** antes de mostrarla.

### Rúbrica obtenida

| Criterio | Nota |
| --- | --- |
| CE 1.e | 9,5 / 10 |
| CE 1.g | 8 / 10 |
| **Media** | **8,75 / 10** |

---

## Lecciones para siguientes tareas

Checklist breve a revisar antes de entregar:

- [ ] Usar la clase `Entrada` del aula (JitPack) cuando el enunciado lo pida.
- [ ] `redirectError(INHERIT)` (y `redirectOutput(INHERIT)` si no se consume la salida) para evitar bloqueos.
- [ ] Tras cerrar un `PrintWriter` hacia un hijo: `checkError()` y fallar si hay error de escritura.
- [ ] `InterruptedException` → restaurar el flag de interrupción; `IOException` → `System.err` con causa.
- [ ] Validar conversiones (`NumberFormatException`), rangos (negativos, 0–10) y `null` de `readLine()`.
- [ ] Al terminar un hijo: cerrar su stdin y `waitFor()` (no dejar el padre salir antes).
