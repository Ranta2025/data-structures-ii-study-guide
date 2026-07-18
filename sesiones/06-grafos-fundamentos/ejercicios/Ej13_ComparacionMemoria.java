/**
 * Comparación de memoria: Matriz vs Lista de Adyacencia (⭐⭐⭐⭐)
 *
 * Calculá cuánta memoria usa cada representación para un grafo
 * de 50 vértices en dos escenarios:
 *
 * 1. Grafo DENSO: cada vértice conectado con todos los demás (E ≈ V²)
 * 2. Grafo DISPERSO: cada vértice conectado con ~3 vecinos (E ≈ 3V/2)
 *
 * Hacé las cuentas y mostralas. Después respondé:
 * - ¿Cuál usarías para un grafo denso? ¿Por qué?
 * - ¿Cuál usarías para un grafo disperso? ¿Por qué?
 *
 * Asumí:
 * - boolean en Java ocupa 1 byte (en realidad depende de la JVM,
 *   pero para simplificar usamos 1 byte)
 * - int ocupa 4 bytes
 * - Referencia a objeto ocupa 8 bytes (en JVM de 64 bits)
 * - Cada Integer como objeto ocupa ~16 bytes (header + int)
 * - Cada ArrayList tiene overhead de ~40 bytes + el arreglo interno
 *   (que apunta a Integer[])
 *
 * Para la lista de adyacencia, contá:
 *   - Arreglo de listas: n referencias = n * 8 bytes
 *   - Cada ArrayList: ~40 bytes de overhead
 *   - Cada arista en un Integer: ~16 bytes + 4 bytes en el arreglo interno
 *   - Arreglo interno de cada ArrayList
 *
 * No hace falta que sea exacto al byte, con una aproximación razonable alcanza.
 */
public class Ej13_ComparacionMemoria {

    static final int V = 50;
    static final int BYTE_BOOL = 1;
    static final int BYTE_REF = 8;
    static final int BYTE_INT = 4;
    static final int BYTE_INTEGER_OBJ = 16;
    static final int BYTE_ARRAYLIST_OVERHEAD = 40;
    static final int BYTE_ARREGLO_REF = 8; // por entrada en un Object[]

    public static void main(String[] args) {
        System.out.println("=== Comparación de memoria: Matriz vs Lista de Adyacencia ===\n");
        System.out.println("V = " + V + " vértices\n");

        // ============= GRAFO DENSO (E ≈ V² = 2500) =============
        System.out.println("--- GRAFO DENSO (E ≈ V² = " + (V * V) + ") ---");

        long matrizDenso = calcularMatriz(V);
        long listaDenso = calcularLista(V, V * V);

        System.out.println("Matriz de adyacencia:  " + matrizDenso + " bytes (" + (matrizDenso / 1024) + " KB)");
        System.out.println("Lista de adyacencia:   " + listaDenso + " bytes (" + (listaDenso / 1024) + " KB)");
        System.out.println("Diferencia: la lista usa ~" + (listaDenso / (double) matrizDenso) + "x la matriz\n");

        // ============= GRAFO DISPERSO (E ≈ 3V = 150) =============
        int eDisperso = 3 * V / 2;
        System.out.println("--- GRAFO DISPERSO (E ≈ " + eDisperso + ") ---");

        long matrizDisperso = calcularMatriz(V);
        long listaDisperso = calcularLista(V, eDisperso);

        System.out.println("Matriz de adyacencia:  " + matrizDisperso + " bytes (" + (matrizDisperso / 1024) + " KB)");
        System.out.println("Lista de adyacencia:   " + listaDisperso + " bytes (" + (listaDisperso / 1024) + " KB)");
        System.out.println("Diferencia: la matriz usa ~" + (matrizDisperso / (double) listaDisperso) + "x la lista\n");

        // ============= PREGUNTAS =============
        System.out.println("=== PREGUNTAS ===");
        System.out.println("1. ¿Cuál usarías para un grafo DENSO? ¿Por qué?");
        System.out.println("   TODO: responder");
        System.out.println();
        System.out.println("2. ¿Cuál usarías para un grafo DISPERSO? ¿Por qué?");
        System.out.println("   TODO: responder");
        System.out.println();
        System.out.println("3. ¿En qué caso la matriz podría ser preferible aunque use más memoria?");
        System.out.println("   TODO: responder");
    }

    // Calcula memoria de una matriz boolean[V][V]
    static long calcularMatriz(int v) {
        // TODO: calcular memoria de boolean[v][v]
        // En Java, un arreglo bidimensional es un arreglo de arreglos.
        // El arreglo externo: 16 bytes header + v * 8 bytes referencias + padding
        // Cada arreglo interno: 16 bytes header + v * 1 byte boolean + padding
        // Aproximación: ignoramos padding y headers, solo el contenido
        // return v * v * BYTE_BOOL;
        return 0;
    }

    // Calcula memoria de una lista de adyacencia con v vértices y e aristas
    static long calcularLista(int v, int e) {
        // TODO: calcular memoria aproximada:
        // - Arreglo de listas: v referencias (v * 8 bytes)
        // - Cada ArrayList: overhead (~40 bytes) + arreglo interno
        //   - El arreglo interno tiene capacidad para algunos elementos.
        //     Asumimos que está ajustado a la cantidad de vecinos.
        //     Cada entrada en el arreglo es una referencia (8 bytes)
        //     a un objeto Integer.
        // - Cada Integer: ~16 bytes
        //
        // En un grafo no dirigido cada arista se representa 2 veces
        // (una en cada lista), pero e ya es el total de elementos en
        // las listas = 2 * (aristas reales).
        //
        // Aproximación:
        //   return v * BYTE_REF + v * BYTE_ARRAYLIST_OVERHEAD + e * BYTE_INTEGER_OBJ + e * BYTE_ARREGLO_REF;
        return 0;
    }
}
