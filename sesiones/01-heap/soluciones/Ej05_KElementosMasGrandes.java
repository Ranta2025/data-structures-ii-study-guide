/**
 * Ej05: K elementos más grandes (⭐⭐⭐) — SOLUCIÓN
 *
 * Dado un arreglo y un entero K, encuentra los K elementos más grandes
 * usando un min-heap de tamaño K.
 *
 * Estrategia:
 *   1. Insertar los primeros K elementos en un min-heap.
 *   2. Para cada elemento restante, si es mayor que el mínimo del heap,
 *      extraer el mínimo e insertar el nuevo.
 *   3. Al final, el heap contiene los K más grandes.
 *
 * Complejidad: O(n log K) tiempo, O(K) espacio extra.
 *
 * Si K es cercano a n, esto es O(n log n) y conviene más ordenar.
 * Si K es chico (ej: K=10, n=1.000.000), es mucho más eficiente.
 */
import java.util.PriorityQueue;

public class Ej05_KElementosMasGrandes {

    /**
     * Devuelve los K elementos más grandes del arreglo.
     * El orden de los elementos en el resultado NO está definido.
     */
    public static int[] kMasGrandes(int[] arr, int k) {
        if (k <= 0) return new int[0];
        if (k >= arr.length) {
            int[] copia = new int[arr.length];
            System.arraycopy(arr, 0, copia, 0, arr.length);
            return copia;
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k);
        for (int i = 0; i < k; i++) {
            minHeap.add(arr[i]);
        }
        for (int i = k; i < arr.length; i++) {
            if (arr[i] > minHeap.peek()) {
                minHeap.poll();
                minHeap.add(arr[i]);
            }
        }
        return minHeap.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 6, 5, 2, 4};

        // Caso normal
        int[] res1 = kMasGrandes(arr, 3);
        // Debería contener {6, 5, 4} (en cualquier orden)
        java.util.Arrays.sort(res1);
        assert res1[0] == 4 : "Esperado 4, obtenido " + res1[0];
        assert res1[1] == 5 : "Esperado 5, obtenido " + res1[1];
        assert res1[2] == 6 : "Esperado 6, obtenido " + res1[2];

        // K = 0
        int[] res2 = kMasGrandes(arr, 0);
        assert res2.length == 0;

        // K = n (mayor que el arreglo)
        int[] res3 = kMasGrandes(arr, 10);
        assert res3.length == arr.length;

        // K = 1 (debería devolver el máximo)
        int[] res4 = kMasGrandes(arr, 1);
        assert res4[0] == 6 : "Máximo debería ser 6, obtenido " + res4[0];

        // K = n exacto
        int[] res5 = kMasGrandes(arr, arr.length);
        assert res5.length == arr.length;

        // Arreglo con repetidos
        int[] repes = {5, 5, 5, 1, 2, 5};
        int[] res6 = kMasGrandes(repes, 3);
        assert res6.length == 3;

        // Arreglo vacío
        int[] vacio = {};
        int[] res7 = kMasGrandes(vacio, 5);
        assert res7.length == 0;

        System.out.println("Ej05: K elementos más grandes SOLUCIÓN OK");
    }
}
