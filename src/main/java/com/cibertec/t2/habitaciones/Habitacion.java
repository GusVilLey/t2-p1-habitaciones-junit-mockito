package com.cibertec.t2.habitaciones;

import java.time.LocalDate;

public class Habitacion {

    private final String numero;
    private final String nombreCliente;
    private final LocalDate fechaReserva;

    public Habitacion(String numero, String nombreCliente, LocalDate fechaReserva) {
        this.numero = numero;
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
    }

    public String getNumero() {
        return numero;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }
}
