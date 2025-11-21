import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class ordenacion_de_una_tabla {

    public static void insertar(int[] tabla, int numero) {
        int pos = numero % tabla.length;

        while (tabla[pos] != -1) {
            pos = (pos + 1) % tabla.length;
        }

        tabla[pos] = numero;
    }

    public static void main(String[] args) {

        ArrayList<Integer> lista = new ArrayList<>();

        try {
            File archivo = new File("numeros.txt");
            Scanner sc = new Scanner(archivo);

            while (sc.hasNextInt()) {
                lista.add(sc.nextInt());
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error al leer archivo.");
            return;
        }

        int size = lista.size() * 2;
        int[] tabla = new int[size];

        for (int i = 0; i < tabla.length; i++) {
            tabla[i] = -1;
        }

        for (int n : lista) {
            insertar(tabla, n);
        }

        ArrayList<Integer> ordenados = new ArrayList<>();

        for (int i = 0; i < tabla.length; i++) {
            if (tabla[i] != -1) {
                ordenados.add(tabla[i]);
            }
        }

        System.out.println("Ordenados:");
        System.out.println(ordenados);

        // ----------------------------------
        // CREAR ARCHIVO DE SALIDA (VERSIÓN BÁSICA)
        // ----------------------------------
        try {
            FileWriter fw = new FileWriter("salida.txt");

            for (int n : ordenados) {
                fw.write(n + "\n");
            }

            fw.close();
            System.out.println("Archivo salida.txt creado.");
        } catch (Exception e) {
            System.out.println("No se pudo crear salida.txt");
        }
    }
}
