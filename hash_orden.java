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
            Scanner sc = new Scanner(new File("numeros.txt"));
            while (sc.hasNextInt()) {
                int valor = sc.nextInt();
                int pos = valor % tam; // función hash sencilla
                tabla[pos].add(valor);
            }
            sc.close();

            // Sacar todos los valores en una sola lista
            ArrayList<Integer> todos = new ArrayList<>();
            for (int i = 0; i < tam; i++) {
                for (int x : tabla[i]) {
                    todos.add(x);
                }
            }

            // Convertir a arreglo
            int[] arr = new int[todos.size()];
            for (int i = 0; i < todos.size(); i++) {
                arr[i] = todos.get(i);
            }

            // Ordenar con bubble sort super simple
            for (int i = 0; i < arr.length - 1; i++) {
                for (int j = 0; j < arr.length - 1 - i; j++) {
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }

            // Guardar salida
            FileWriter fw = new FileWriter("salida.txt");
            for (int n : arr) {
                fw.write(n + " ");
            }
            fw.close();

            System.out.println("Proceso terminado. Revisa salida.txt");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
