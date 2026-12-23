# Tareas · HU-02

Marca cada tarea con [x] cuando la termines. Cada criterio de la especificación debe aparecer en al menos una tarea.

- [X] T-01 · Escribir la prueba de CA-06: cancelar una reserva con al menos 1 hora de anticipación y comprobar que el laboratorio queda libre y que la reserva deja de contar para el límite.
- [x] T-02 · Escribir la prueba de CA-07: rechazar la cancelación con menos de 1 hora de anticipación y verificar la excepción y el mensaje.
- [x] T-03 · Escribir la prueba de CA-08: rechazar la cancelación de una reserva perteneciente a otro estudiante y verificar la excepción y el mensaje.
- [x] T-04 · Escribir la prueba de CA-09: rechazar la cancelación de una reserva inexistente y verificar la excepción y el mensaje.
- [X] T-05 · Agregar a `ServicioReservas` el método `cancelar(int idReserva, String estudiante, LocalDateTime ahora)`.
- [X] T-06 · Implementar las validaciones de CA-07, CA-08 y CA-09.
- [X] T-07 · Implementar CA-06: eliminar la reserva cancelada y liberar el laboratorio y el límite del estudiante.
