package com.cibertec.t2.habitaciones;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HabitacionServiceTest {

    @Mock
    private HabitacionRepository repository;

    private HabitacionService service;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(
                LocalDate.of(2026, 12, 4).atStartOfDay(ZoneId.systemDefault()).toInstant(),
                ZoneId.systemDefault()
        );
        service = new HabitacionService(repository, clock);
    }

    @Test
    @DisplayName("Numero con primer digito distinto de 1, 2 o 3 devuelve error")
    void numeroInvalido() {
        Habitacion habitacion = new Habitacion("412", "Gustavo", LocalDate.of(2026, 12, 5));

        String resultado = service.registrar(habitacion);

        assertEquals("Ingrese una habitacion valida", resultado);
        verifyNoInteractions(repository);
    }

    @Test
    @DisplayName("Nombre con menos de cuatro letras devuelve error")
    void nombreInvalido() {
        Habitacion habitacion = new Habitacion("101", "Ana", LocalDate.of(2026, 12, 5));

        String resultado = service.registrar(habitacion);

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
        verifyNoInteractions(repository);
    }

    @Test
    @DisplayName("Fecha de reserva pasada devuelve error")
    void fechaInvalida() {
        Habitacion habitacion = new Habitacion("101", "Gustavo", LocalDate.of(2026, 12, 3));

        String resultado = service.registrar(habitacion);

        assertEquals("Debe ingresar una fecha valida", resultado);
        verifyNoInteractions(repository);
    }

    @Test
    @DisplayName("Campos vacios devuelven mensaje de datos requeridos")
    void camposVacios() {
        Habitacion habitacion = new Habitacion("", "   ", null);

        String resultado = service.registrar(habitacion);

        assertEquals("Debe ingresar los datos requeridos", resultado);
        verifyNoInteractions(repository);
    }

    @Test
    @DisplayName("Datos validos registran la habitacion")
    void registroExitoso() {
        Habitacion habitacion = new Habitacion("101", "Gustavo", LocalDate.of(2026, 12, 5));
        when(repository.guardar(habitacion)).thenReturn(habitacion);

        String resultado = service.registrar(habitacion);

        assertEquals("El registro ha sido exitoso", resultado);
        verify(repository).guardar(habitacion);
    }
}
