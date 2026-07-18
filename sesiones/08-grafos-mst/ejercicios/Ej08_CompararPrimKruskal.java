/**
 * Ej08 — Comparar Prim vs Kruskal: medir tiempos para grafos densos y dispersos
 *
 * Dificultad: ⭐⭐⭐⭐⭐
 *
 * Implementá ambos algoritmos (Prim con matriz para denso, Kruskal para disperso)
 * y compará sus tiempos de ejecución.
 *
 * Tenés que generar dos tipos de grafos:
 *   - Denso: grafo completo con V vértices (E ≈ V²/2)
 *   - Disperso: grafo con E ≈ 2V aristas
 *
 * Para V = 100, 500, 1000, medí el tiempo de cada algoritmo en cada tipo de grafo.
 *
 * Métodos a implementar:
 *   int primMatriz(int[][] grafo, int inicio) — O(V²)
 *   int kruskal(List<Arista> aristas, int V) — O(E log E)
 *
 * IMPORTANTE: No uses System.nanoTime() para medir. Usá System.currentTimeMillis()
 * o Instant.now(). Corré cada test varias veces y tomá el promedio.
 */
import java.util.*;

public class Ej08_CompararPrimKruskal {

    static class Arista {
        int origen, destino, peso;
        Arista(int origen, int destino, int peso) {
            this.origen = origen;
            this.destino = destino;
            this.peso = peso;
        }
    }

    // TODO: implementar primMatriz (O(V²))
    public static int primMatriz(int[][] grafo, int inicio) {
        int n = grafo.length;
        return -1;
    }

    // TODO: implementar kruskal (O(E log E))
    public static int kruskal(List<Arista> aristas, int V) {
        return -1;
    }

    // Generar grafo denso (completo) con V vértices
    public static int[][] generarDenso(int V) {
        Random rand = new Random(42);
        int[][] grafo = new int[V][V];
        for (int i = 0; i < V; i++) {
            for (int j = i + 1; j < V; j++) {
                int peso = rand.nextInt(100) + 1;
                grafo[i][j] = peso;
                grafo[j][i] = peso;
            }
        }
        return grafo;
    }

    // Generar grafo disperso (≈2V aristas)
    public static List<Arista> generarDisperso(int V) {
        Random rand = new Random(42);
        List<Arista> aristas = new ArrayList<>();
        // Primero asegurar conexidad: spanning tree aleatorio
        for (int i = 1; i < V; i++) {
            int padre = rand.nextInt(i);
            aristas.add(new Arista(padre, i, rand.nextInt(100) + 1));
        }
        // Agregar ≈V aristas extra
        int extras = V;
        for (int i = 0; i < extras; i++) {
            int u = rand.nextInt(V);
            int v = rand.nextInt(V);
            if (u != v) {
                aristas.add(new Arista(u, v, rand.nextInt(100) + 1));
            }
        }
        return aristas;
    }

    // Convertir matriz a lista de aristas para Kruskal
    public static List<Arista> matrizALista(int[][] grafo) {
        int n = grafo.length;
        List<Arista> aristas = new ArrayList<>();
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if (grafo[i][j] != 0)
                    aristas.add(new Arista(i, j, grafo[i][j]));
        return aristas;
    }

    // TODO: implementar las mediciones
    public static void main(String[] args) {
        System.out.println("Comparando Prim vs Kruskal...");
        System.out.println("V\tTipo\tPrim(ms)\tKruskal(ms)");

        // Probar con distintos tamaños
        int[] tamanos = {50, 100, 200};

        for (int V : tamanos) {
            // --- Grafo DENSO ---
            int[][] denso = generarDenso(V);
            List<Arista> densoList = matrizALista(denso);

            long t1 = System.currentTimeMillis();
            int p1 = primMatriz(denso, 0);
            long t2 = System.currentTimeMillis();
            int k1 = kruskal(densoList, V);
            long t3 = System.currentTimeMillis();

            System.out.println(V + "\tDenso\t" + (t2 - t1) + "\t\t" + (t3 - t2));
            assert p1 == k1 : "Los MST deben tener el mismo peso";

            // --- Grafo DISPERSO ---
            List<Arista> dispersoList = generarDisperso(V);
            // Para Prim necesitamos matriz (ineficiente para disperso pero lo medimos igual)
            int[][] dispersoMat = new int[V][V];
            for (Arista a : dispersoList) {
                dispersoMat[a.origen][a.destino] = a.peso;
                dispersoMat[a.destino][a.origen] = a.peso;
            }

            t1 = System.currentTimeMillis();
            int p2 = primMatriz(dispersoMat, 0);
            t2 = System.currentTimeMillis();
            int k2 = kruskal(dispersoList, V);
            t3 = System.currentTimeMillis();

            System.out.println(V + "\tDisperso\t" + (t2 - t1) + "\t\t" + (t3 - t2));
            if (p2 != -1) { // si es conexo
                assert p2 == k2 : "Los MST deben tener el mismo peso";
            }
        }

        System.out.println("✓ Ej08: Comparación Prim vs Kruskal OK");
        System.out.println("(Analizá los resultados: ¿cuándo gana cada uno?)");
    }
}
