/**
 * Ej06: Conexión de Campus Universitarios (⭐⭐⭐⭐⭐)
 *
 * Dado el mapa de varios campus con edificios y los costos de cableado entre ellos:
 *
 *   Parte 1: Encontrar la forma MÁS BARATA de conectar TODOS los edificios
 *            (Árbol de Expansión Mínima con Kruskal o Prim)
 *   Parte 2: Dado un edificio específico, encontrar la ruta más corta
 *            hasta la biblioteca central (Dijkstra)
 *
 * Pistas:
 *   - Kruskal: ordenar aristas por peso + Union-Find
 *   - Prim: empezar desde un nodo, heap de aristas
 *   - Dijkstra: heap de distancias + predecesores
 *
 * CASOS BORDE:
 *   - Un solo edificio (MST = 0)
 *   - Grafo no conexo (MST no existe para todos los nodos)
 *   - Biblioteca central que no existe
 *   - Edificio aislado (no hay camino a la biblioteca)
 */
import java.util.*;

public class Ej06_ConexionCampus {

    static class Arista implements Comparable<Arista> {
        int u, v, peso;

        Arista(int u, int v, int peso) {
            this.u = u;
            this.v = v;
            this.peso = peso;
        }

        public int compareTo(Arista o) {
            return this.peso - o.peso;
        }
    }

    private int V;
    private List<List<Arista>> grafo;  // para Prim y Dijkstra
    private List<Arista> aristas;       // para Kruskal

    public Ej06_ConexionCampus(int V) {
        this.V = V;
        this.grafo = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            grafo.add(new ArrayList<>());
        }
        this.aristas = new ArrayList<>();
    }

    public void agregarConexion(int u, int v, int costo) {
        Arista a = new Arista(u, v, costo);
        grafo.get(u).add(a);
        grafo.get(v).add(new Arista(v, u, costo));
        aristas.add(a);
    }

    // ─── Union-Find (para Kruskal) ───────────────────────────────────────

    static class UnionFind {
        int[] padre, rango;

        UnionFind(int n) {
            padre = new int[n];
            rango = new int[n];
            for (int i = 0; i < n; i++) padre[i] = i;
        }

        int find(int x) {
            // TODO: compresión de caminos
            return x;
        }

        void union(int x, int y) {
            // TODO: unión por rango
        }
    }

    // ─── Parte 1: Kruskal ────────────────────────────────────────────────

    public List<Arista> kruskalMST() {
        // TODO: 1. Ordenar aristas por peso
        // 2. Para cada arista: si find(u) != find(v), agregar al MST y union
        return null;
    }

    // ─── Parte 1: Prim ───────────────────────────────────────────────────

    public List<Arista> primMST() {
        // TODO: 1. visited[] booleano
        // 2. PriorityQueue<Arista> empezando desde nodo 0
        // 3. Mientras heap no vacío: si el destino no fue visitado, agregar arista al MST
        return null;
    }

    // ─── Parte 2: Dijkstra ───────────────────────────────────────────────

    public int[] dijkstra(int origen) {
        // TODO: devolver dist[] desde origen a todos los nodos
        return null;
    }

    public List<Integer> caminoMasCorto(int origen, int destino) {
        // TODO: Dijkstra + predecesores, reconstruir camino
        return null;
    }

    public static void main(String[] args) {
        // TODO: crear mapa de campus, probar MST y Dijkstra
        System.out.println("Ej06: Conexión de Campus Universitarios");
    }
}
