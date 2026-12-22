# Resumen de la programación de PSP (curso 2026-2027)

IES Al-Ándalus, Departamento de Informática. CFGS Desarrollo de Aplicaciones Multiplataforma (DAM).

Fuente: [`Programacion_DAM_PSP_26-27.pdf`](./Programacion_DAM_PSP_26-27.pdf). Si algo de este resumen no cuadra con el PDF, manda el PDF. Las erratas detectadas están al final.

## Vista rápida

| | PSP (0490) |
|---|---|
| Nombre | Programación de Servicios y Procesos |
| Carga | 105 h (3 h/semana) |
| Unidades | 5 |
| RAs | 5 |

## Qué toca en el 2º trimestre: (unidades 3, 4 y 5)

| Unidad | RA | Peso del RA en el módulo | Horas | Contenidos |
|---|---|---|---|---|
| 3. Comunicaciones en red (**sockets**) | RA3 | 25 % | 9 | Arquitectura TCP/IP, modelos de comunicación, `InetAddress`, `URL`, `URLConnection`, sockets TCP, UDP y Multicast, envío de objetos por TCP y UDP, varios clientes con hilos |
| 4. Generación de **servicios** en red | RA4 | 15 % | 6 | SMTP, POP3 e IMAP (lectura de correos), servidor FTP, Telnet frente a SSH, librerías Java para SSH, servidores, comunicaciones simultáneas, monitorización |
| 5. Programación **segura** | RA5 | 15 % | 9 | Criptografía simétrica, asimétrica e híbrida, funciones hash, firma digital, certificados, gestión de claves, cifrado de flujos, comunicaciones seguras con JSSE, políticas y roles |

### Formación en empresa

Empieza la primera semana de marzo y cubre entre el 10 % y el 20 % de los RAs.

- PSP: AF11, "Desarrollo de aplicaciones cliente/servidor para el entorno empresarial" (RA4; los CE 4a y 4b tienen AF11 como instrumento).


La nota de esos RAs es la media aritmética entre la del centro y la de la empresa. La empresa valora: 10, 8, 6 y 5 si está superado; 4 y 2 si no.

---

## PSP: resultados de aprendizaje y criterios

El peso del CE es sobre 100 dentro de su RA.

### RA1 (20 %)

"Desarrolla aplicaciones compuestas por varios procesos reconociendo y aplicando principios de programación paralela."

| CE | Descripción | Peso | Instrumento |
|---|---|---|---|
| 1a | Se han reconocido las características de la programación concurrente y sus ámbitos de aplicación. | 10 | Examen |
| 1b | Se han identificado las diferencias entre programación paralela y programación distribuida, sus ventajas e inconvenientes. | 10 | Examen |
| 1c | Se han analizado las características de los procesos y de su ejecución por el sistema operativo. | 10 | Examen |
| 1d | Se han caracterizado los hilos de ejecución y descrito su relación con los procesos. | 10 | Examen |
| 1e | Se han utilizado clases para programar aplicaciones que crean subprocesos. | 12 | Tarea |
| 1f | Se han utilizado mecanismos para compartir información con los subprocesos iniciados. | 12 | Tarea |
| 1g | Se han utilizado mecanismos para sincronizar y obtener el valor devuelto por los subprocesos iniciados. | 12 | Tarea |
| 1h | Se han desarrollado aplicaciones que gestionen y utilicen procesos para la ejecución de varias tareas en paralelo. | 12 | Tarea |
| 1i | Se han depurado y documentado las aplicaciones desarrolladas. | 12 | Tarea |

### RA2 (25 %)

"Desarrolla aplicaciones compuestas por varios hilos de ejecución analizando y aplicando librerías específicas del lenguaje de programación."

| CE | Descripción | Peso | Instrumento |
|---|---|---|---|
| 2a | Se han identificado situaciones en las que resulte útil la utilización de varios hilos en un programa. | 10 | Examen |
| 2b | Se han reconocido los mecanismos para crear, iniciar y finalizar hilos. | 10 | Examen |
| 2c | Se han programado aplicaciones que implementen varios hilos. | 9,75 | Tarea |
| 2d | Se han identificado los posibles estados de ejecución de un hilo y programado aplicaciones que los gestionen. | 10 | Examen |
| 2e | Se han utilizado mecanismos para compartir información entre varios hilos de un mismo proceso. | 9,75 | Tarea |
| 2f | Se han desarrollado programas formados por varios hilos sincronizados mediante técnicas específicas. | 9,75 | Tarea |
| 2g | Se ha establecido y controlado la prioridad de cada uno de los hilos de ejecución. | 10 | Examen |
| 2h | Se han depurado y documentado los programas desarrollados. | 9,75 | Tarea |
| 2i | Se ha analizado el contexto de ejecución de los hilos. | 7 | Tarea |
| 2j | Se han analizado librerías específicas del lenguaje de programación que permiten la programación multihilo. | 7 | Tarea |
| 2k | Se han reconocido los problemas derivados de la compartición de información entre los hilos de un mismo proceso. | 7 | Tarea |

### RA3 (25 %), sockets, 2º trimestre

"Programa mecanismos de comunicación en red empleando sockets y analizando el escenario de ejecución."

| CE | Descripción | Peso | Instrumento |
|---|---|---|---|
| 3a | Se han identificado escenarios que precisan establecer comunicación en red entre varias aplicaciones. | 5 | Examen |
| 3b | Se han identificado los roles de cliente y de servidor y sus funciones asociadas. | 5 | Examen |
| 3c | Se han reconocido librerías y mecanismos del lenguaje de programación que permiten programar aplicaciones en red. | 15 | Examen y tarea |
| 3d | Se ha analizado el concepto de socket, sus tipos y características. | 5 | Examen |
| 3e | Se han utilizado sockets para programar una aplicación cliente que se comunique con un servidor. | 10 | Tarea |
| 3f | Se ha desarrollado una aplicación servidor en red y verificado su funcionamiento. | 15 | Tarea |
| 3g | Se han desarrollado aplicaciones que utilizan sockets para intercambiar información. | 10 | Tarea (el PDF anota "tp2") |
| 3h | Se han utilizado hilos para posibilitar la comunicación simultánea de varios clientes con el servidor. | 10 | Tarea |
| 3i | Se han caracterizado los modelos de comunicación más usuales en las arquitecturas de aplicaciones distribuidas. | 10 | Examen |
| 3j | Se han depurado y documentado las aplicaciones desarrolladas. | 15 | Tarea |

### RA4 (15 %), servicios en red, 2º trimestre

"Desarrolla aplicaciones que ofrecen servicios en red, utilizando librerías de clases y aplicando criterios de eficiencia y disponibilidad."

| CE | Descripción | Peso | Instrumento |
|---|---|---|---|
| 4a | Se han identificado diferentes protocolos estándar de comunicación para la implementación de servicios en red. | 5 | AF11 |
| 4b | Se han reconocido las ventajas de la utilización de protocolos estándar para la comunicación entre aplicaciones y procesos. | 5 | AF11 |
| 4c | Se han analizado librerías que permitan implementar servicios en red utilizando protocolos estándar de comunicación. | 15 | Tarea |
| 4d | Se han desarrollado y probado servicios de comunicación en red. | 30 | Tarea |
| 4e | Se han utilizado clientes de comunicaciones para verificar el funcionamiento de los servicios. | 20 | Tarea |
| 4f | Se han incorporado mecanismos para posibilitar la comunicación simultánea de varios clientes con el servicio. | 20 | Tarea |
| 4g | Se ha verificado la disponibilidad del servicio. | 2,5 | Tarea |
| 4h | Se han depurado y documentado las aplicaciones desarrolladas. | 2,5 | Tarea |

### RA5 (15 %), seguridad, 2º trimestre

"Protege las aplicaciones y los datos definiendo y aplicando criterios de seguridad en el acceso, almacenamiento y transmisión de la información."

| CE | Descripción | Peso | Instrumento |
|---|---|---|---|
| 5a | Se han identificado y aplicado principios y prácticas de programación segura. | 9 | Examen |
| 5b | Se han analizado las principales técnicas y prácticas criptográficas. | 20 | Tarea |
| 5c | Se han definido e implantado políticas de seguridad para limitar y controlar el acceso de los usuarios a las aplicaciones desarrolladas. | 9 | Examen |
| 5d | Se han utilizado esquemas de seguridad basados en roles. | 9 | Examen |
| 5e | Se han empleado algoritmos criptográficos para proteger el acceso a la información almacenada. | 12 | Tarea |
| 5f | Se han identificado métodos para asegurar la información transmitida. | 9 | Examen |
| 5g | Se han desarrollado aplicaciones que utilicen comunicaciones seguras para la transmisión de información. | 20 | Tarea |
| 5h | Se han depurado y documentado las aplicaciones desarrolladas. | 12 | Tarea |

---

## Evaluación

### Instrumentos

- **Tareas online:** por unidad, en clase o en casa. Se corrigen después en la pizarra.
- **Tareas presenciales:** empiezan y terminan en clase, no se pueden entregar después. El enunciado indica los CE que se evalúan.
- **Exámenes:** tipo test en Moodle, cada pregunta asociada a un CE.
- Las tareas prácticas se corrigen con **rúbrica**.

### Calificación

- Nota de cada evaluación: media **ponderada** según la programación de los CE tratados en ella.
- Nota final del módulo: media ponderada de **todos** los CE.
- Se supera con una nota **igual o superior a 5**.

### Copias (texto literal)

> La copia fehaciente detectada en cualquier actividad conllevará la calificación de un 0 en cada uno de los criterios de evaluación evaluados, tanto a la persona que copia como a la persona que se deja copiar. En cualquier caso, si por parte del profesorado hay algún tipo de duda en la realización de una actividad, se llamará a las partes implicadas a que realicen una defensa de la misma. En tal situación, si alguna de las partes no es capaz de superar dicha defensa, se actuará como en el caso anteriormente citado.

### Asistencia y recuperación

- La evaluación continua exige asistir al menos al **80 %** de las horas, incluida la formación en empresa.
- Si se pierde: actividades de recuperación entre el 10 y el 22 de junio.
- Primera convocatoria final: no antes del 22 de mayo. Segunda: no antes del 15 de junio (también sirve para subir nota).

---

## Erratas y dudas detectadas en el PDF

1. **PSP, tabla "Relación entre Unidades y RAs":** está desplazada (unidad 3 → RA4, unidad 4 → RA5, unidad 5 → RA6, que no existe). Las páginas de cada unidad indican RA3, RA4 y RA5, que es lo usado aquí.
2. **PSP, introducción y temporalización:** hablan de "Acceso a Datos" (texto copiado del otro módulo).
3. **PSP, formación en empresa:** la segunda fila de AF11 cita como "RA4" el de bases de datos objeto-relacionales, que es de AD.
4. **Horas:** las tablas de temporalización suman 66 h en PSP (de 105) y 95 h en AD (de 140). Los PDF no detallan a qué corresponde el resto.
5. **Empresa, valor máximo:** la columna sale cortada en el PDF ("1"); se interpreta como 10.
