package com.cibertec.t2.habitaciones;

import java.time.Clock;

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
        if (!habitacion.getNumero().matches("[123]\\d{2}")) {
            return "Ingrese una habitacion valida";
        }
        return "";
    }
}
