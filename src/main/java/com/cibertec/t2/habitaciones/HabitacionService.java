package com.cibertec.t2.habitaciones;

import java.time.Clock;
import java.time.LocalDate;

/**
 * Stub inicial (RED): aún no valida nada.
 * La primera prueba debe fallar contra este stub.
 */
public class HabitacionService {

    private final HabitacionRepository repository;
    private final Clock clock;

    public HabitacionService(HabitacionRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    public String registrar(Habitacion habitacion) {
        if (esBlanco(habitacion.getNumero())
                || esBlanco(habitacion.getNombreCliente())
                || habitacion.getFechaReserva() == null) {
            return "Debe ingresar los datos requeridos";
        }

        if (!habitacion.getNumero().matches("[123]\\d{2}")) {
            return "Ingrese una habitacion valida";
        }

        if (!nombreValido(habitacion.getNombreCliente())) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        if (!habitacion.getFechaReserva().isAfter(LocalDate.now(clock))) {
            return "Debe ingresar una fecha valida";
        }

        repository.guardar(habitacion);
        return "El registro ha sido exitoso";
    }

    private boolean esBlanco(String valor) {
        return valor == null || valor.trim().isEmpty();
    }

    private boolean nombreValido(String nombre) {
        String limpio = nombre.trim();
        long letras = limpio.chars().filter(Character::isLetter).count();
        boolean soloLetrasOEspacios = limpio.chars()
                .allMatch(c -> Character.isLetter(c) || Character.isWhitespace(c));
        return letras >= 4 && soloLetrasOEspacios;
    }
}
