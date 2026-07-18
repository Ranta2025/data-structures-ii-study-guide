/**
 * Ej05: K elementos más grandes (⭐⭐⭐)
 *
 * Dado un arreglo de enteros y un entero K,
 * encontrá los K elementos más grandes del arreglo.
 *
 * Restricciones:
 *   - No podés ordenar el arreglo completo
 *   - Tenés que usar un heap de tamaño K
 *   - Si K >= n, devolvélos todos (sin un orden particular)
 *   - Si K <= 0, devolvé un arreglo vacío
 *
 * Estrategia con min-heap de tamaño K:
 *   1. Insertá los primeros K elementos
 *   2. Para cada elemento restante, si es mayor que el mínimo del heap,
 *      sacá el mínimo y meté el nuevo
 *   3. Al final, el heap contiene los K más grandes
 *
 * Complejidad: O(n log K) — si K es chico, es casi O(n).
 *
 * CASOS BORDE:
 *   - K = 0
 *   - K > tamaño del arreglo
 *   - Arreglo con elementos repetidos
 *   - K = 1 (debería devolver el máximo)
 *   - K = n (debería devolver todo el arreglo)
 */
import java.util.PriorityQueue;

public class Ej05_KElementosMasGrandes {

    /**
     * Devuelve los K elementos más grandes del arreglo.
     */
    public static int[] kMasGrandes(int[] arr, int k) {
        // TODO: implementar con PriorityQueue<Integer> (min-heap)
        return new int[0];
    }

    public static void main(String[] args) {
        // Pruebas
        int[] arr = {3, 1, 6, 5, 2, 4};

        int[] res1 = kMasGrandes(arr, 3);
        // Debería contener {6, 5, 4} (en cualquier orden)

        int[] res2 = kMasGrandes(arr, 0);
        assert res2.length == 0 : "K=0 debería dar vacío";

        int[] res3 = kMasGrandes(arr, 10);
        assert res3.length == arr.length : "K>n debería dar todos";

        System.out.println("Ej05: K elementos más grandes OK");
    }
}
