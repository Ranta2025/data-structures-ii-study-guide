// Comparar tiempos de los 3 algoritmos para distintos tamaños.
// Generar arreglos de n = 100, 1000, 10000, 100000.
// Medir tiempo de búsqueda lineal, binaria e interpolación.
// Para binaria e interpolación, el arreglo debe estar ordenado.
// Para lineal, buscar el último elemento (peor caso).
// Usar System.nanoTime() para medir.

import java.util.Random;
import java.util.Arrays;

public class Ej08_ComparacionTiempos {

    public static void main(String[] args) {
        int[] tamanos = {100, 1000, 10000, 100000};
        Random rand = new Random(42);

        for (int n : tamanos) {
            // TODO: generar arreglo ordenado de tamaño n
            // TODO: buscar el último elemento con cada algoritmo
            // TODO: mostrar resultados
            System.out.println("n = " + n + " — pendiente");
        }
    }

    // Copiar implementaciones de los ejercicios anteriores o
    // implementarlas acá mismo
}
