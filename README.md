# T2 Pregunta 1 — Registro de habitaciones de hotel

Pruebas unitarias con **JUnit 5 + Mockito** aplicando **TDD**.
Curso: Pruebas de Software (5511) — Cibertec VI ciclo.
Alumno: **Vila Leyva, Gustavo**.

## Reglas (mensajes exactos del enunciado)

| # | Regla | Mensaje |
|---|---|---|
| 1 | Número de 3 caracteres: primero `1`, `2` o `3`; otros dos dígitos | `Ingrese una habitacion valida` |
| 2 | Nombre del cliente con al menos 4 caracteres alfabéticos | `Recuerde que el nombre del cliente debe contener al menos cuatro caracteres` |
| 3 | Fecha de reserva mayor a la fecha actual | `Debe ingresar una fecha valida` |
| 4 | Todo válido | `El registro ha sido exitoso` |
| 5 | Cualquier campo en blanco | `Debe ingresar los datos requeridos` |

## Diseño

- `Habitacion` — modelo inmutable: numero, nombreCliente, fechaReserva.
- `HabitacionRepository` — interfaz `guardar(Habitacion)`. Existe para poder usar Mockito.
- `HabitacionService` — valida en orden (blancos → número → nombre → fecha) y solo guarda si todo es válido. Recibe un `Clock` inyectado para que la fecha sea determinista en los tests.

## Los 5 casos elegidos (uno por regla)

1. `numeroInvalido` — "412" → error de habitación.
2. `nombreInvalido` — "Ana" → error de nombre.
3. `fechaInvalida` — fecha pasada → error de fecha.
4. `camposVacios` — blancos → error de datos requeridos.
5. `registroExitoso` — todo válido → guarda en el repositorio.

## Cómo correr

```bash
mvn test
```

## Historial TDD

Cada prueba nace en rojo (`test:`), pasa a verde (`feat:`) y se limpia (`refactor:`). Ver `git log`.
