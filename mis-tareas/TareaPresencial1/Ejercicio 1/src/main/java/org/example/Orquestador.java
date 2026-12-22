package org.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class Orquestador {

    private static final String[] ARGS_POR_DEFECTO = {"10", "1", "5", "5", "datos"};

    public static void main(String[] args) {
        if (args.length == 0) {
            args = ARGS_POR_DEFECTO;
        } else if (args.length != 5) {
            System.err.println("Uso: Orquestador <cantidad> <min> <cantParte1> <cantParte2> <ruta>");
            System.exit(1);
        }

        try {
            int cantidad = Integer.parseInt(args[0]);
            int min = Integer.parseInt(args[1]);
            int cantParte1 = Integer.parseInt(args[2]);
            int cantParte2 = Integer.parseInt(args[3]);
            String ruta = args[4];

            File directorio = new File(ruta);
            if (!directorio.exists()) {
                directorio.mkdirs();
            }

            System.out.println("Lanzando generador...");
            boolean ok = lanzarProcesoGenerador(cantidad, min, ruta);
            if (!ok) {
                System.err.println("El proceso Generador falló.");
                System.exit(1);
            }
            System.out.println("Generador: numeros.txt creado con éxito");
            System.out.println("Generador finalizado, dividiendo ficheros...");

            File numeros = new File(directorio, "numeros.txt");
            BufferedReader br = new BufferedReader(new FileReader(numeros));
            String linea = br.readLine();
            br.close();

            String[] datos;
            if (linea == null || linea.trim().isEmpty()) {
                datos = new String[0];
            } else {
                datos = linea.trim().split(",");
            }

            File parte1 = new File(directorio, "parte1.txt");
            File parte2 = new File(directorio, "parte2.txt");

            escribirFichero(parte1, datos, 0, cantParte1);
            escribirFichero(parte2, datos, cantParte1, cantParte1 + cantParte2);

            System.out.println("Lanzando sumadores...");
            Process sumador1 = lanzarProcesoSumador(parte1.getAbsolutePath());
            Process sumador2 = lanzarProcesoSumador(parte2.getAbsolutePath());

            String salida1 = leerLineaStdout(sumador1);
            String salida2 = leerLineaStdout(sumador2);

            int codigo1 = sumador1.waitFor();
            int codigo2 = sumador2.waitFor();

            if (codigo1 != 0 || codigo2 != 0) {
                System.err.println("Uno o ambos Sumadores terminaron con error.");
                System.exit(1);
            }

            if (salida1 == null || salida2 == null) {
                System.err.println("Salida vacía de Sumador(es).");
                System.exit(1);
            }

            int valor1 = Integer.parseInt(salida1.trim());
            int valor2 = Integer.parseInt(salida2.trim());

            System.out.println("Valor Sumador 1: " + valor1);
            System.out.println("Valor Sumador 2: " + valor2);
            System.out.println("Total Final: " + (valor1 + valor2));

        } catch (NumberFormatException e) {
            System.err.println("Los argumentos numéricos deben ser enteros.");
            System.exit(1);
        } catch (IOException e) {
            System.err.println("Error de E/S: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Se interrumpió la espera de un proceso hijo");
        }
    }

    private static boolean lanzarProcesoGenerador(int cantidad, int min, String ruta) {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "java", "-cp", obtenerClasspath(),
                    "org.example.Generador",
                    String.valueOf(cantidad),
                    String.valueOf(min),
                    ruta
            );
            pb.redirectError(ProcessBuilder.Redirect.INHERIT);

            Process proceso = pb.start();
            return proceso.waitFor() == 0;
        } catch (IOException e) {
            System.err.println("Error al iniciar el Generador: " + e.getMessage());
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Se interrumpió la espera del Generador");
            return false;
        }
    }

    private static Process lanzarProcesoSumador(String rutaFichero) throws IOException {
        ProcessBuilder pb = new ProcessBuilder(
                "java", "-cp", obtenerClasspath(),
                "org.example.Sumador",
                rutaFichero
        );
        pb.redirectError(ProcessBuilder.Redirect.INHERIT);
        return pb.start();
    }

    private static String leerLineaStdout(Process proceso) throws IOException {
        BufferedReader lector = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
        String linea = lector.readLine();
        lector.close();
        return linea;
    }

    private static String obtenerClasspath() {
        String cp = System.getProperty("java.class.path");
        if (cp == null || cp.trim().isEmpty()) {
            return ".";
        }
        return cp;
    }

    private static void escribirFichero(File fichero, String[] datos, int inicio, int fin) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(fichero));
        boolean primero = true;
        for (int i = inicio; i < fin && i < datos.length; i++) {
            if (!primero) {
                bw.write(",");
            }
            bw.write(datos[i].trim());
            primero = false;
        }
        bw.close();
    }
}
