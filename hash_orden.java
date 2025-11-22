import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class hash_orden {

    public static void main(String[] args) {
        try {
            int tam = 10;
            ArrayList<Integer>[] tabla = new ArrayList[tam];

            // Crear cada lista de la tabla
            for (int i = 0; i < tam; i++) {
                tabla[i] = new ArrayList<Integer>();
            }

            // Leer datos del archivo
            Scanner sc = new Scanner(new File("entrada.txt"));
            while (sc.hasNextInt()) {
                int valor = sc.nextInt();
                int pos = valor % tam; // función hash sencilla
                tabla[pos].add(valor);
            }
            sc.close();

