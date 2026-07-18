/**
 * Ej03: Rutas de Evacuación (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Estrategia:
 *   - Dijkstra multi-fuente: inicializar todas las estaciones con dist=0 en el heap
 *   - Arreglo source[]: para cada nodo, qué estación es la más cercana
 *   - Arreglo pred[]: predecesor para reconstruir camino
 *   - Si dos estaciones están a la misma distancia, se queda la primera encontrada
 *
 * Complejidad:
 *   - Dijkstra multi-fuente: O((V+E) log V)
 *   - Reconstruir ruta: O(V) en el peor caso
 *
 * Espacio: O(V+E)
 */
import java.util.*;

public class Sol03_RutasEvacuacion {

    static class Arista {
        int destino, peso;
        Arista(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    static class Estado implements Comparable<Estado> {
        int dist, nodo;
        Estado(int dist, int nodo) {
            this.dist = dist;
            this.nodo = nodo;
        }
        public int compareTo(Estado o) {
            return this.dist - o.dist;
        }
    }

    private int V;
    private List<List<Arista>> grafo;
    private List<Integer> estaciones;

    public Sol03_RutasEvacuacion(int V) {
        this.V = V;
        this.grafo = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            grafo.add(new ArrayList<>());
        }
        this.estaciones = new ArrayList<>();
    }

    public void agregarArista(int u, int v, int peso) {
        grafo.get(u).add(new Arista(v, peso));
        grafo.get(v).add(new Arista(u, peso));
    }

    public void agregarEstacion(int nodo) {
        estaciones.add(nodo);
    }

    public int[] encontrarEstacionMasCercana() {
        int[] dist = new int[V];
        int[] source = new int[V];
        int[] pred = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(source, -1);
        Arrays.fill(pred, -1);

        PriorityQueue<Estado> heap = new PriorityQueue<>();

        for (int est : estaciones) {
            dist[est] = 0;
            source[est] = est;
            pred[est] = est;
            heap.add(new Estado(0, est));
        }

        while (!heap.isEmpty()) {
            Estado e = heap.poll();
            int d = e.dist;
            int u = e.nodo;

            if (d > dist[u]) continue;

            for (Arista a : grafo.get(u)) {
                int v = a.destino;
                int nd = d + a.peso;

                if (nd < dist[v]) {
                    dist[v] = nd;
                    source[v] = source[u];
                    pred[v] = u;
                    heap.add(new Estado(nd, v));
                }
            }
        }

        return source;
    }

    public int[] dijkstraDistancias() {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);

        PriorityQueue<Estado> heap = new PriorityQueue<>();

        for (int est : estaciones) {
            dist[est] = 0;
            heap.add(new Estado(0, est));
        }

        while (!heap.isEmpty()) {
            Estado e = heap.poll();
            int d = e.dist;
            int u = e.nodo;

            if (d > dist[u]) continue;

            for (Arista a : grafo.get(u)) {
                int v = a.destino;
                int nd = d + a.peso;
                if (nd < dist[v]) {
                    dist[v] = nd;
                    heap.add(new Estado(nd, v));
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        // Grafo: 0=EdificioA, 1=EdificioB, 2=Estacion1, 3=EdificioC, 4=Estacion2
        Sol03_RutasEvacuacion red = new Sol03_RutasEvacuacion(5);
        red.agregarArista(0, 1, 4);
        red.agregarArista(0, 2, 2);
        red.agregarArista(1, 2, 1);
        red.agregarArista(1, 3, 5);
        red.agregarArista(2, 3, 8);
        red.agregarArista(3, 4, 3);

        red.agregarEstacion(2);
        red.agregarEstacion(4);

        int[] source = red.encontrarEstacionMasCercana();
        int[] dist = red.dijkstraDistancias();

        String[] nombres = {"EdificioA", "EdificioB", "Estacion1", "EdificioC", "Estacion2"};
        for (int i = 0; i < 5; i++) {
            System.out.println(nombres[i] + " -> estación más cercana: " +
                (source[i] >= 0 ? nombres[source[i]] : "NINGUNA") +
                " (distancia: " + (dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]) + ")");
        }

        System.out.println("Sol03: Rutas de Evacuación OK");
    }
}
