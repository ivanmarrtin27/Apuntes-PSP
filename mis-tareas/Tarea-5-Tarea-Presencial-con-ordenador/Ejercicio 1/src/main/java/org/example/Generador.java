package org.example;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Generador {

    public static void main(String[] args) {
        if (args.length != 3) {
            System.err.println("Uso: Generador <cantidad> <min> <ruta>");
            System.exit(1);
        }

        try {
            int cantidad = Integer.parseInt(args[0]);
            int min = Integer.parseInt(args[1]);
            String ruta = args[2];

            File directorio = new File(ruta);
            if (!directorio.exists()) {
                directorio.mkdirs();
            }

            int max = 100;
            if (min > max) {
                max = min;
            }

            Random random = new Random();
            File fichero = new File(directorio, "numeros.txt");
            BufferedWriter bw = new BufferedWriter(new FileWriter(fichero));

            for (int i = 0; i < cantidad; i++) {
                int valor = min + random.nextInt(max - min + 1);
                if (i > 0) {
                    bw.write(",");
                }
                bw.write(String.valueOf(valor));
            }

            bw.close();
        } catch (NumberFormatException e) {
            System.err.println("Los argumentos cantidad y min deben ser enteros");
            System.exit(1);
        } catch (IOException e) {
            System.err.println("Error al escribir numeros.txt: " + e.getMessage());
            System.exit(1);
        }
    }
}
