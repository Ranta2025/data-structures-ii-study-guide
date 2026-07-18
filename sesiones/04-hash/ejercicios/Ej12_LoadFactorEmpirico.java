/**
 * Ej12: Load Factor empírico (⭐⭐)
 *
 * Demostrá experimentalmente cómo el factor de carga afecta el rendimiento
 * de las operaciones en una tabla hash.
 *
 * Métodos a implementar:
 *   - long medirTiempoInsercion(int elementos, double factorCargaMax):
 *     crea tabla con tamaño calculado para que λ llegue aproximadamente
 *     a factorCargaMax, inserta 'elementos' claves y mide tiempo
 *   - void mostrarResultados(): ejecuta mediciones con distintos factores
 *     de carga e imprime los resultados en una tabla
 *
 * Pistas:
 *   - Usá un HashMap<Integer, Integer> de Java
 *   - Creá el HashMap con capacidad inicial específica y el factor de carga
 *   - Capacidad = (int)(elementos / factorCargaMax) + 1
 *   - Probá con λ = 0.25, 0.5, 0.75, 0.9, 0.99
 *   - Usá System.nanoTime() para medir
 *
 * CASOS BORDE:
 *   - λ = 0.99 con capacidad entera dividida exacta
 *   - Muchos elementos (100k+) para que las diferencias sean medibles
 *   - Rehashing puede distorsionar las mediciones (tenerlo en cuenta)
 */
public class Ej12_LoadFactorEmpirico {

    public static long medirTiempoInsercion(int elementos, double factorCargaMax) {
        // TODO: crear HashMap con factor de carga específico
        // HashMap(int initialCapacity, float loadFactor)
        // Probar inserción de 'elementos' claves enteras
        return 0;
    }

    public static void mostrarResultados() {
        // TODO: probar con diferentes factores de carga e imprimir tabla
        // λ = 0.25, 0.50, 0.75, 0.90, 0.99
        // Para cada λ, medir inserción de 100k elementos
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // TODO: correr mostrarResultados() y analizar la salida
        System.out.println("Ej12: Load Factor empírico");
    }
}
