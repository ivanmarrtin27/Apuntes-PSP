package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Sumador {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Uso: Sumador <rutaFichero>");
            System.exit(1);
        }

        int resultado = 0;
        try {
            BufferedReader br = new BufferedReader(new FileReader(args[0]));
            String contenido = br.readLine();
            br.close();

            if (contenido != null && !contenido.trim().isEmpty()) {
                String[] partes = contenido.trim().split(",");
                for (int i = 0; i < partes.length; i++) {
                    String texto = partes[i].trim();
                    if (!texto.isEmpty()) {
                        if (isNumeric(texto)) {
                            resultado += Integer.parseInt(texto);
                        } else {
                            System.err.println("Error: El número introducido no tiene un formato válido");
                        }
                    }
                }
            }

            System.out.println(resultado);
        } catch (IOException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }

    private static boolean isNumeric(String dato) {
        try {
            Integer.parseInt(dato);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
