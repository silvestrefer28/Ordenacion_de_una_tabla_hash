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
