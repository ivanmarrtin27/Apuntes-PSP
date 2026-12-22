package org.example.ejercicio2;

import java.util.LinkedList;
import java.util.Queue;

public class SalaEstetica {

    private final int totalSillas;
    private final int tiempoAtencionSegundos;
    private int sillasLibres;
    private int clientesEsperando;
    private boolean duenaDormida;
    private boolean clienteDesperto;
    private boolean ultimoFueDespertar;
    private boolean abierta;
    private final Queue<Integer> colaEspera;

    public SalaEstetica(int sillasEspera, int tiempoAtencionSegundos) {
        this.totalSillas = sillasEspera;
        this.tiempoAtencionSegundos = tiempoAtencionSegundos;
        this.sillasLibres = sillasEspera;
        this.clientesEsperando = 0;
        this.duenaDormida = true;
        this.clienteDesperto = false;
        this.ultimoFueDespertar = false;
        this.abierta = true;
        this.colaEspera = new LinkedList<>();
    }

    public int getTiempoAtencionSegundos() {
        return tiempoAtencionSegundos;
    }

    public int getTotalSillas() {
        return totalSillas;
    }

    /**
     * El cliente intenta entrar: despierta a la dueña, se sienta o abandona.
     */
    public synchronized boolean entrar(int idCliente) {
        if (sillasLibres == 0) {
            System.out.println("Cliente " + idCliente
                    + " se va enfadado: no hay sillas libres en la sala de espera.");
            return false;
        }

        sillasLibres--;
        clientesEsperando++;
        colaEspera.offer(idCliente);

        if (duenaDormida) {
            System.out.println("Cliente " + idCliente
                    + " entra y me despierta en la sala de espera.(Sillas libres:"
                    + sillasLibres + ")");
            duenaDormida = false;
            clienteDesperto = true;
            notifyAll();
        } else {
            System.out.println("Cliente " + idCliente
                    + " entra y se sienta en la sala de espera.(Sillas libres:"
                    + sillasLibres + ")");
        }
        return true;
    }

    /**
     * La dueña duerme (wait) si no hay clientes; si hay, toma el siguiente.
     *
     * @return id del cliente, o -1 si la sala cerró sin nadie esperando
     */
    public synchronized int siguienteCliente() {
        while (clientesEsperando == 0 && abierta) {
            duenaDormida = true;
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                System.out.println("La dueña ha sido interrumpida mientras dormía.");
                Thread.currentThread().interrupt();
                return -1;
            }
        }

        if (clientesEsperando == 0) {
            return -1;
        }

        int id = colaEspera.poll();
        clientesEsperando--;
        sillasLibres++;
        duenaDormida = false;
        ultimoFueDespertar = clienteDesperto;
        clienteDesperto = false;
        return id;
    }

    public synchronized boolean fueDespertada() {
        return ultimoFueDespertar;
    }

    public synchronized void cerrar() {
        abierta = false;
        notifyAll();
    }
}
