/**
 * Ej06: Combinar K listas ordenadas (⭐⭐⭐)
 *
 * Tenés K listas de enteros, cada una ordenada ascendentemente.
 * Combinalas en UNA sola lista ordenada.
 *
 * Estrategia con min-heap:
 *   1. Meté el primer elemento de cada lista en un min-heap.
 *      Guardá también de qué lista viene y en qué índice está.
 *   2. Mientras el heap no esté vacío:
 *      - Extraé el mínimo y agregalo al resultado
 *      - De la lista de donde vino, meté el siguiente elemento (si existe)
 *
 * Complejidad: O(N log K) donde N es el total de elementos.
 *
 * CASOS BORDE:
 *   - Listas vacías
 *   - K = 0 (sin listas)
 *   - Una lista es mucho más larga que las otras
 *   - Listas con un solo elemento
 *   - Elementos repetidos entre listas
 */
import java.util.List;
import java.util.ArrayList;
import java.util.PriorityQueue;

public class Ej06_CombinarKListas {

    /**
     * Combina K listas ordenadas en una sola lista ordenada.
     * Cada lista interna ya está ordenada ascendentemente.
     */
    public static List<Integer> combinar(List<List<Integer>> listas) {
        // TODO: implementar con un heap de tuplas (valor, indiceLista, indiceElemento)
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        List<List<Integer>> listas = new ArrayList<>();
        listas.add(List.of(1, 4, 7));
        listas.add(List.of(2, 5, 8));
        listas.add(List.of(3, 6, 9));

        List<Integer> resultado = combinar(listas);
        // Debería ser [1, 2, 3, 4, 5, 6, 7, 8, 9]

        // Probar con listas vacías
        List<List<Integer>> conVacia = new ArrayList<>();
        conVacia.add(new ArrayList<>());
        conVacia.add(List.of(1, 2));
        List<Integer> res2 = combinar(conVacia);
        assert res2.equals(List.of(1, 2)) : "Listas vacías mal manejadas";

        // Probar K = 0
        List<Integer> res3 = combinar(new ArrayList<>());
        assert res3.isEmpty() : "Sin listas debería dar vacío";

        System.out.println("Ej06: Combinar K listas OK");
    }
}
