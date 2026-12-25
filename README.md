# Proyectos en Java

Dos aplicaciones de escritorio con Swing, hechas en NetBeans para aprender programación
orientada a objetos y manejo de eventos.

| Proyecto | Qué hace |
|---|---|
| [CalificacionesEstudiantes](CalificacionesEstudiantes) | Registra estudiantes con tres notas de 0 a 5, calcula el promedio e indica si aprueban (3,0 o más). |
| [FocusUp](FocusUp) | Organizador académico: tareas con materia, entrega y prioridad, progreso y próximas a vencer en siete días. |

## Ejecutar

Se necesita JDK 21 y Ant (o NetBeans, abriendo la carpeta de cada proyecto).

```bash
cd FocusUp
ant jar
java -jar dist/FocusUp.jar
```

Con el otro es igual: `cd CalificacionesEstudiantes`, `ant jar` y
`java -jar dist/CalificacionesEstudiantes.jar`.

## Límites actuales

- Los datos viven en memoria: al cerrar la ventana se pierden.
- El calendario de FocusUp todavía no está hecho; su botón aparece desactivado.
