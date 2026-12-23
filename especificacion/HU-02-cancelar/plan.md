# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`.
- La hora actual se recibe como parámetro `ahora` de tipo `LocalDateTime`, siguiendo el principio 6 de la constitución. No se utilizará `LocalDateTime.now()` dentro de la lógica.
- Las reservas se mantienen en la lista en memoria de `ServicioReservas`. Al cancelar correctamente, la reserva se elimina de la lista, liberando el laboratorio y dejando de contar para el límite del estudiante.
- CA-07 (cancelación tardía): lanza `IllegalArgumentException`, porque la solicitud incumple la anticipación mínima establecida.
- CA-08 (reserva de otra persona): lanza `IllegalStateException`, porque el estudiante no tiene autorización para cancelar esa reserva.
- CA-09 (reserva inexistente): lanza `IllegalArgumentException`, porque el número de reserva proporcionado no corresponde a una reserva registrada.

## Pruebas

- Archivo `src/test/java/reservas/CancelarTest.java`, con al menos una prueba por criterio (CA-06, CA-07, CA-08 y CA-09).
