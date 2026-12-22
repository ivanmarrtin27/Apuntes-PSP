package org.example.ejercicio2;

import java.util.Objects;

public class Cliente implements Runnable {

    private final SalaEstetica sala;
    private final int id;

    public Cliente(SalaEstetica sala, int id) {
        Objects.requireNonNull(sala, "ERROR: La sala de estética no puede ser nula.");
        this.sala = sala;
        this.id = id;
    }

    @Override
    public void run() {
        sala.entrar(id);
    }
}
