/**
 * Comparación de memoria: Matriz vs Lista de Adyacencia (⭐⭐⭐⭐)
 *
 * Calculá cuánta memoria usa cada representación para un grafo
 * de 50 vértices en dos escenarios:
 *
 * 1. Grafo DENSO: cada vértice conectado con todos los demás (E ≈ V²)
 * 2. Grafo DISPERSO: cada vértice conectado con ~3 vecinos (E ≈ 3V/2)
 */
public class Ej13_ComparacionMemoria {

    static final int V = 50;
    static final int BYTE_BOOL = 1;
    static final int BYTE_REF = 8;
    static final int BYTE_INT = 4;
    static final int BYTE_INTEGER_OBJ = 16;
    static final int BYTE_ARRAYLIST_OVERHEAD = 40;
    static final int BYTE_ARREGLO_REF = 8;

    public static void main(String[] args) {
        System.out.println("=== Comparación de memoria: Matriz vs Lista de Adyacencia ===\n");
        System.out.println("V = " + V + " vértices\n");

        int eDenso = V * V;
        System.out.println("--- GRAFO DENSO (E ≈ V² = " + eDenso + ") ---");

        long matrizDenso = calcularMatriz(V);
        long listaDenso = calcularLista(V, eDenso);

        System.out.println("Matriz de adyacencia:  " + matrizDenso + " bytes (" + (matrizDenso / 1024) + " KB)");
        System.out.println("Lista de adyacencia:   " + listaDenso + " bytes (" + (listaDenso / 1024) + " KB)");
        System.out.printf("Diferencia: la lista usa ~%.1fx la matriz\n\n", listaDenso / (double) matrizDenso);

        int eDisperso = 3 * V;
        System.out.println("--- GRAFO DISPERSO (E ≈ " + eDisperso + ") ---");

        long matrizDisperso = calcularMatriz(V);
        long listaDisperso = calcularLista(V, eDisperso);

        System.out.println("Matriz de adyacencia:  " + matrizDisperso + " bytes (" + (matrizDisperso / 1024) + " KB)");
        System.out.println("Lista de adyacencia:   " + listaDisperso + " bytes (" + (listaDisperso / 1024) + " KB)");
        System.out.printf("Diferencia: la matriz usa ~%.1fx la lista\n\n", matrizDisperso / (double) listaDisperso);

        System.out.println("=== PREGUNTAS ===");
        System.out.println("1. ¿Cuál usarías para un grafo DENSO? ¿Por qué?");
        System.out.println("   Matriz de adyacencia. Porque para E ≈ V², la lista también");
        System.out.println("   termina ocupando O(V²) pero con MUCHO más overhead (objetos");
        System.out.println("   Integer, referencias, headers de ArrayList). La matriz es");
        System.out.println("   más compacta y da O(1) para consultar aristas.\n");

        System.out.println("2. ¿Cuál usarías para un grafo DISPERSO? ¿Por qué?");
        System.out.println("   Lista de adyacencia. La matriz siempre ocupa V² sin importar");
        System.out.println("   cuántas aristas haya. Para E ≈ V, la lista ocupa O(V) y la");
        System.out.println("   matriz O(V²), que es órdenes de magnitud más.\n");

        System.out.println("3. ¿En qué caso la matriz podría ser preferible aunque use más memoria?");
        System.out.println("   Cuando necesitás consultar existencia de aristas MUY frecuentemente");
        System.out.println("   y el grafo es chico. También cuando el overhead de las listas");
        System.out.println("   (cache misses, objetos dispersos) impacta más que la memoria extra.");
    }

    static long calcularMatriz(int v) {
        long arregloExterno = 16 + (long) v * BYTE_REF;
        long cadaInterno = 16 + (long) v * BYTE_BOOL;
        return arregloExterno + (long) v * cadaInterno;
    }

    static long calcularLista(int v, int e) {
        long arregloListas = (long) v * BYTE_REF;
        long arrayLists = (long) v * BYTE_ARRAYLIST_OVERHEAD;
        long arregloInterno = (long) e * BYTE_ARREGLO_REF;
        long integerObjetos = (long) e * BYTE_INTEGER_OBJ;
        return arregloListas + arrayLists + arregloInterno + integerObjetos;
    }
}
