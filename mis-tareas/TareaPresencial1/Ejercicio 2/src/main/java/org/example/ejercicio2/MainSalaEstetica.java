package org.example.ejercicio2;

public class MainSalaEstetica {

    public static void main(String[] args) {
        int sillas = 3;
        int clientes = 10;
        int segundos = 10;

        if (args.length >= 2) {
            try {
                sillas = Integer.parseInt(args[0]);
                clientes = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                System.err.println("Los argumentos deben ser enteros.");
                System.exit(1);
            }
        }

        System.out.println("-------INICIANDO SALA ESTETICA-------");
        System.out.println("Sillas en sala de espera: " + sillas);
        System.out.println("Clientes previstos: " + clientes);
        System.out.println("-------------------------------------");

        try {
            SalaEstetica sala = new SalaEstetica(sillas, segundos);

            Thread hiloDuena = new Thread(new Duena(sala), "Dueña");
            hiloDuena.start();

            Thread[] hilosClientes = new Thread[clientes];
            for (int i = 1; i <= clientes; i++) {
                hilosClientes[i - 1] = new Thread(new Cliente(sala, i), "Cliente-" + i);
                hilosClientes[i - 1].start();
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                    System.out.println("El hilo principal ha sido interrumpido.");
                    Thread.currentThread().interrupt();
                    break;
                }
            }

            for (Thread hilo : hilosClientes) {
                if (hilo != null) {
                    hilo.join();
                }
            }

            sala.cerrar();
            hiloDuena.join();

            System.out.println("-------------------------------------");
            System.out.println("Sala de estética cerrada.");
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
            System.out.println("El hilo principal ha sido interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}
