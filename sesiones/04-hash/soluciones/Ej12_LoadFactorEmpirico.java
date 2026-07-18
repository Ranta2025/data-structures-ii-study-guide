import java.util.*;

/**
 * Ej12: Load Factor empírico (⭐⭐) — SOLUCIÓN
 *
 * Demostración experimental de cómo el factor de carga afecta
 * el rendimiento de inserción en HashMap.
 *
 * Mide tiempo de inserción para distintos factores de carga.
 */
public class Ej12_LoadFactorEmpirico {

    public static long medirTiempoInsercion(int elementos, double factorCargaMax) {
        int capacidadInicial = (int) (elementos / factorCargaMax) + 1;

        Map<Integer, Integer> map = new HashMap<>(capacidadInicial, (float) factorCargaMax);

        long inicio = System.nanoTime();
        for (int i = 0; i < elementos; i++) {
            map.put(i, i);
        }
        long fin = System.nanoTime();

        return fin - inicio;
    }

    public static void mostrarResultados() {
        int elementos = 100_000;
        double[] factores = {0.25, 0.50, 0.75, 0.90, 0.99};

        System.out.println("Load Factor vs Tiempo de inserción (100k elementos):");
        System.out.println("------------------------------------------------------");
        System.out.printf("  %-10s | %-10s | %-10s%n", "λ", "Tiempo (ms)", "Rehashes");
        System.out.println("  ----------+------------+------------");

        for (double factor : factores) {
            long totalNanos = 0;
            int repeticiones = 5;
            for (int r = 0; r < repeticiones; r++) {
                totalNanos += medirTiempoInsercion(elementos, factor);
            }
            long promedioMs = (totalNanos / repeticiones) / 1_000_000;

            // Estimar cantidad de rehashes:
            // Capacidad inicial = (int)(elementos / factor) + 1
            // HashMap duplica cada vez que λ > factor
            int cap = (int) (elementos / factor) + 1;
            int rehashes = 0;
            while (cap < elementos) {
                cap *= 2;
                rehashes++;
            }

            System.out.printf("  %-10.2f | %-10d | %-10d%n", factor, promedioMs, rehashes);
        }

        System.out.println();
        System.out.println("Conclusión: λ bajos → más rehashes (más caro),");
        System.out.println("pero λ altos → más colisiones (más lento por operación).");
        System.out.println("λ = 0.75 es el balance clásico que elige Java.");
    }

    public static void main(String[] args) {
        mostrarResultados();
        System.out.println();
        System.out.println("Ej12: Load Factor empírico SOLUCIÓN OK");
    }
}
