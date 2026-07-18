// Verificar la distribución de alturas de los nodos en una Skip List.
// Insertar N nodos, contar cuántos tienen cada altura,
// y mostrar que sigue aproximadamente P(altura=k) = 1/2^(k+1).

import java.util.Random;

public class Ej07_DistribucionAlturas {

    private static final int MAX_NIVEL = 16;

    // Generar alturas usando la misma lógica que una Skip List
    private static int elegirAltura(Random rand) {
        int altura = 0;
        while (altura < MAX_NIVEL && rand.nextBoolean()) {
            altura++;
        }
        return altura;
    }

    public static void main(String[] args) {
        Random rand = new Random(42);
        int N = 100000;

        // TODO: array de conteos de tamaño MAX_NIVEL+1
        // int[] conteoAlturas = new int[MAX_NIVEL + 1];

        // TODO: generar N alturas y contar frecuencias
        for (int i = 0; i < N; i++) {
            // int h = elegirAltura(rand);
            // conteoAlturas[h]++;
        }

        // TODO: mostrar la tabla:
        // Altura | Frecuencia | Frecuencia relativa | Teórica (1/2^(k+1))

        System.out.println("Altura | Frecuencia | Relativa | Teórica");
        System.out.println("-------+------------+----------+--------");
        // for (int k = 0; k <= MAX_NIVEL; k++) {
        //     double rel = (double) conteoAlturas[k] / N;
        //     double teorica = Math.pow(0.5, k + 1);
        //     System.out.printf("  %2d   |   %6d   |  %.4f  | %.4f%n",
        //             k, conteoAlturas[k], rel, teorica);
        // }
    }
}
