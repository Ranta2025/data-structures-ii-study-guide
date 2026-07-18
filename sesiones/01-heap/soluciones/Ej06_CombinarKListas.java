/**
 * Ej06: Combinar K listas ordenadas (⭐⭐⭐) — SOLUCIÓN
 *
 * Combina K listas de enteros (cada una ordenada ascendentemente)
 * en UNA sola lista ordenada.
 *
 * Estrategia con min-heap:
 *   1. Insertar el primer elemento de cada lista en un heap.
 *      Cada entrada del heap guarda: (valor, índiceDeLista, índiceEnLista).
 *   2. Mientras el heap no esté vacío:
 *      - Extraer el mínimo
 *      - Agregarlo al resultado
 *      - De la lista de origen, insertar el siguiente elemento (si existe)
 *
 * Complejidad: O(N log K), donde N = total de elementos, K = cantidad de listas.
 * Memoria: O(K) para el heap + O(N) para el resultado.
 */
import java.util.List;
import java.util.ArrayList;
import java.util.PriorityQueue;

public class Ej06_CombinarKListas {

    /**
     * Combina K listas ordenadas en una sola lista ordenada.
     */
    public static List<Integer> combinar(List<List<Integer>> listas) {
        List<Integer> resultado = new ArrayList<>();
        if (listas == null || listas.isEmpty()) return resultado;

        int k = listas.size();
        PriorityQueue<int[]> heap = new PriorityQueue<>(k, (a, b) -> a[0] - b[0]);

        for (int i = 0; i < k; i++) {
            List<Integer> lista = listas.get(i);
            if (lista != null && !lista.isEmpty()) {
                heap.add(new int[]{lista.get(0), i, 0});
            }
        }

        while (!heap.isEmpty()) {
            int[] menor = heap.poll();
            int valor = menor[0];
            int idxLista = menor[1];
            int idxElem = menor[2];

            resultado.add(valor);

            int sigIdx = idxElem + 1;
            List<Integer> lista = listas.get(idxLista);
            if (sigIdx < lista.size()) {
                heap.add(new int[]{lista.get(sigIdx), idxLista, sigIdx});
            }
        }

        return resultado;
    }

    public static void main(String[] args) {
        // Caso normal: 3 listas del mismo tamaño
        List<List<Integer>> listas = new ArrayList<>();
        listas.add(List.of(1, 4, 7));
        listas.add(List.of(2, 5, 8));
        listas.add(List.of(3, 6, 9));

        List<Integer> resultado = combinar(listas);
        assert resultado.equals(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9))
            : "Esperado 1..9, obtenido " + resultado;

        // K = 1 (una sola lista)
        List<List<Integer>> unaLista = new ArrayList<>();
        unaLista.add(List.of(10, 20, 30));
        List<Integer> res1 = combinar(unaLista);
        assert res1.equals(List.of(10, 20, 30));

        // Con listas vacías
        List<List<Integer>> conVacia = new ArrayList<>();
        conVacia.add(new ArrayList<>());
        conVacia.add(List.of(1, 2));
        conVacia.add(new ArrayList<>());
        List<Integer> res2 = combinar(conVacia);
        assert res2.equals(List.of(1, 2)) : "Con vacías: " + res2;

        // K = 0 (sin listas)
        List<Integer> res3 = combinar(new ArrayList<>());
        assert res3.isEmpty();

        // Listas de diferentes tamaños
        List<List<Integer>> dispares = new ArrayList<>();
        dispares.add(List.of(1, 3, 5, 7, 9, 11));
        dispares.add(List.of(2, 4));
        dispares.add(List.of(6));
        List<Integer> res4 = combinar(dispares);
        assert res4.equals(List.of(1, 2, 3, 4, 5, 6, 7, 9, 11))
            : "Dispares: " + res4;

        // Elementos repetidos entre listas
        List<List<Integer>> repetidos = new ArrayList<>();
        repetidos.add(List.of(1, 3, 5));
        repetidos.add(List.of(1, 3, 5));
        List<Integer> res5 = combinar(repetidos);
        assert res5.equals(List.of(1, 1, 3, 3, 5, 5));

        // Lista con un solo elemento
        List<List<Integer>> unElemento = new ArrayList<>();
        unElemento.add(List.of(42));
        List<Integer> res6 = combinar(unElemento);
        assert res6.equals(List.of(42));

        System.out.println("Ej06: Combinar K listas SOLUCIÓN OK");
    }
}
