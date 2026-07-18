/**
 * Ej09_ComparacionesSwaps
 * ⭐⭐⭐⭐ Contar comparaciones e intercambios reales en cada
 * algoritmo para el mismo arreglo.
 *
 * Instrucciones:
 * 1. Implementar los 6 algoritmos MODIFICADOS para contar
 *    comparaciones (if entre elementos) y swaps (intercambios).
 * 2. Usar variables static long comparaciones, swaps.
 * 3. Mostrar una tabla comparativa con los resultados.
 * 4. Pregunta: ¿cuál hace más comparaciones? ¿cuál más swaps?
 *    ¿coincide con la teoría?
 */
public class Ej09_ComparacionesSwaps {

    static long comparaciones = 0;
    static long swaps = 0;

    public static void resetCounters() {
        comparaciones = 0;
        swaps = 0;
    }

    // TODO: implementar los 6 algoritmos incrementando
    // comparaciones y swaps según corresponda

    public static void main(String[] args) {
        int[] arr = {5, 1, 4, 2, 8, 0, 3, 6, 9, 7, 15, 11, 13, 12, 14};

        System.out.println("Comparación de comparaciones y swaps");
        System.out.println("=====================================");
        System.out.println("Arreglo: {5, 1, 4, 2, 8, 0, 3, 6, 9, 7, 15, 11, 13, 12, 14}");
        System.out.println();

        // TODO: por cada algoritmo:
        // 1. resetCounters()
        // 2. copiar arreglo
        // 3. ordenar
        // 4. mostrar nombre, comparaciones, swaps
    }
}
