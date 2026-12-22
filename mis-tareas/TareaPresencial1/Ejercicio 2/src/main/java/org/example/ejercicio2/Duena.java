package org.example.ejercicio2;

import java.util.Objects;

public class Duena implements Runnable {

    private final SalaEstetica sala;

    public Duena(SalaEstetica sala) {
        Objects.requireNonNull(sala, "ERROR: La sala de estética no puede ser nula.");
        this.sala = sala;
    }

    @Override
    public void run() {
        while (true) {
            int idCliente = sala.siguienteCliente();
            if (idCliente < 0) {
                break;
            }

            if (sala.fueDespertada()) {
                System.out.println(">> Dueña: Me despertaron! Voy a atender al cliente");
            }

            int segundos = sala.getTiempoAtencionSegundos();
            System.out.println(">> Dueña: Atendiendo cliente...(Tardaré " + segundos + " seg)");
            try {
                // Fuera del synchronized: los clientes pueden seguir sentándose
                Thread.sleep(segundos * 1000L);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                System.out.println("La dueña ha sido interrumpida mientras atendía.");
                Thread.currentThread().interrupt();
                break;
            }
            System.out.println(">> Dueña: Cliente finalizado. ¡Adiós!");
        }
    }
}
