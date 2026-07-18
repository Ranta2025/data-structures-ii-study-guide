/**
 * Ej06: Conexión de Campus Universitarios (⭐⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Estrategia:
 *   Parte 1 (MST): implementación de Kruskal con Union-Find (más pedagógica).
 *     Ordenar aristas por peso, usar Union-Find con compresión de caminos y unión por rango.
 *   Parte 2 (Dijkstra): heap de distancias + arreglo de predecesores para reconstruir camino.
 *
 * Complejidad:
 *   - Kruskal: O(E log E) por ordenamiento + O(E α(V)) para Union-Find
 *   - Prim: O((V+E) log V)
 *   - Dijkstra: O((V+E) log V)
 *
 * Espacio: O(V+E)
 */
import java.util.*;

public class Sol06_ConexionCampus {

    static class Arista implements Comparable<Arista> {
        int u, v, peso;
        Arista(int u, int v, int peso) {
            this.u = u; this.v = v; this.peso = peso;
        }
        public int compareTo(Arista o) { return this.peso - o.peso; }
    }

    static class UnionFind {
        int[] padre, rango;
        UnionFind(int n) {
            padre = new int[n];
            rango = new int[n];
            for (int i = 0; i < n; i++) padre[i] = i;
        }
        int find(int x) {
            if (padre[x] != x)
                padre[x] = find(padre[x]);
            return padre[x];
        }
        void union(int x, int y) {
            int rx = find(x), ry = find(y);
            if (rx == ry) return;
            if (rango[rx] < rango[ry]) padre[rx] = ry;
            else if (rango[rx] > rango[ry]) padre[ry] = rx;
            else { padre[ry] = rx; rango[rx]++; }
        }
    }

    private int V;
    private List<List<Arista>> grafo;
    private List<Arista> aristas;

    public Sol06_ConexionCampus(int V) {
        this.V = V;
        this.grafo = new ArrayList<>(V);
        for (int i = 0; i < V; i++) grafo.add(new ArrayList<>());
        this.aristas = new ArrayList<>();
    }

    public void agregarConexion(int u, int v, int costo) {
        grafo.get(u).add(new Arista(u, v, costo));
        grafo.get(v).add(new Arista(v, u, costo));
        aristas.add(new Arista(u, v, costo));
    }

    // ─── Kruskal ────────────────────────────────────────────────────────

    public List<Arista> kruskalMST() {
        Collections.sort(aristas);
        UnionFind uf = new UnionFind(V);
        List<Arista> mst = new ArrayList<>();
        for (Arista a : aristas) {
            if (uf.find(a.u) != uf.find(a.v)) {
                uf.union(a.u, a.v);
                mst.add(a);
            }
        }
        return mst;
    }

    // ─── Prim ───────────────────────────────────────────────────────────

    public List<Arista> primMST() {
        boolean[] visitado = new boolean[V];
        PriorityQueue<Arista> heap = new PriorityQueue<>();
        List<Arista> mst = new ArrayList<>();

        visitado[0] = true;
        for (Arista a : grafo.get(0)) heap.add(a);

        while (!heap.isEmpty() && mst.size() < V - 1) {
            Arista a = heap.poll();
            if (visitado[a.u] && visitado[a.v]) continue;
            int nuevo = visitado[a.u] ? a.v : a.u;
            visitado[nuevo] = true;
            mst.add(a);
            for (Arista vecina : grafo.get(nuevo)) {
                if (!visitado[vecina.u] || !visitado[vecina.v]) {
                    heap.add(vecina);
                }
            }
        }
        return mst;
    }

    // ─── Dijkstra ───────────────────────────────────────────────────────

    public int[] dijkstra(int origen) {
        int[] dist = new int[V];
        int[] pred = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(pred, -1);
        dist[origen] = 0;

        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        heap.add(new int[]{origen, 0});

        while (!heap.isEmpty()) {
            int[] actual = heap.poll();
            int u = actual[0], d = actual[1];
            if (d > dist[u]) continue;
            for (Arista a : grafo.get(u)) {
                int v = a.u == u ? a.v : a.u;
                int nd = d + a.peso;
                if (nd < dist[v]) {
                    dist[v] = nd;
                    pred[v] = u;
                    heap.add(new int[]{v, nd});
                }
            }
        }
        return dist;
    }

    public List<Integer> caminoMasCorto(int origen, int destino) {
        int[] dist = new int[V];
        int[] pred = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(pred, -1);
        dist[origen] = 0;

        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        heap.add(new int[]{origen, 0});

        while (!heap.isEmpty()) {
            int[] actual = heap.poll();
            int u = actual[0], d = actual[1];
            if (d > dist[u]) continue;
            for (Arista a : grafo.get(u)) {
                int v = a.u == u ? a.v : a.u;
                int nd = d + a.peso;
                if (nd < dist[v]) {
                    dist[v] = nd;
                    pred[v] = u;
                    heap.add(new int[]{v, nd});
                }
            }
        }

        LinkedList<Integer> camino = new LinkedList<>();
        if (dist[destino] == Integer.MAX_VALUE) return camino;
        for (int at = destino; at != -1; at = pred[at]) {
            camino.addFirst(at);
        }
        return camino;
    }

    public static void main(String[] args) {
        Sol06_ConexionCampus campus = new Sol06_ConexionCampus(6);
        // Edificios: 0=Lab, 1=Biblioteca, 2=Aulas, 3=Comedor, 4=Admin, 5=Gimnasio
        campus.agregarConexion(0, 1, 5);
        campus.agregarConexion(0, 2, 3);
        campus.agregarConexion(1, 2, 2);
        campus.agregarConexion(1, 3, 6);
        campus.agregarConexion(2, 3, 4);
        campus.agregarConexion(2, 4, 7);
        campus.agregarConexion(3, 4, 1);
        campus.agregarConexion(3, 5, 8);
        campus.agregarConexion(4, 5, 3);

        System.out.println("=== Kruskal MST ===");
        List<Arista> mst = campus.kruskalMST();
        int costoTotal = 0;
        for (Arista a : mst) {
            System.out.println(a.u + " - " + a.v + " (" + a.peso + ")");
            costoTotal += a.peso;
        }
        System.out.println("Costo total: " + costoTotal);

        System.out.println("\n=== Camino más corto (Lab → Admin) ===");
        List<Integer> camino = campus.caminoMasCorto(0, 4);
        System.out.println("Ruta: " + camino);

        System.out.println("\nSol06: Conexión de Campus OK");
    }
}
