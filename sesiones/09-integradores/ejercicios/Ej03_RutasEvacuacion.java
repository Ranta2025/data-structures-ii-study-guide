/**
 * Ej03: Rutas de Evacuación (⭐⭐⭐⭐)
 *
 * Dado un grafo de una ciudad (intersecciones = nodos, calles = aristas con peso = minutos),
 * y un conjunto de estaciones de bomberos (nodos fuente):
 *
 *   1. Encontrar para CADA edificio (nodo) la estación de bomberos MÁS CERCANA
 *   2. Mostrar la ruta completa desde el edificio hasta esa estación
 *
 * Pistas:
 *   - Usar Dijkstra desde MÚLTIPLES ORÍGENES (inicializar dist en 0 para cada estación)
 *   - Arreglo de predecesores para reconstruir camino
 *   - Arreglo source[] que guarda qué estación es la más cercana para cada nodo
 *
 * CASOS BORDE:
 *   - Edificio aislado (sin camino a ninguna estación)
 *   - Múltiples estaciones a la misma distancia
 *   - Grafo vacío
 *   - Estaciones repetidas
 *   - Todos los edificios son estaciones
 */
import java.util.*;

public class Ej03_RutasEvacuacion {

    static class Arista {
        int destino;
        int peso;

        Arista(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    private int V;  // cantidad de nodos (intersecciones/edificios)
    private List<List<Arista>> grafo;
    private List<Integer> estaciones;  // nodos que son estaciones de bomberos

    public Ej03_RutasEvacuacion(int V) {
        this.V = V;
        this.grafo = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            grafo.add(new ArrayList<>());
        }
        this.estaciones = new ArrayList<>();
    }

    public void agregarArista(int u, int v, int peso) {
        // grafo no dirigido
        grafo.get(u).add(new Arista(v, peso));
        grafo.get(v).add(new Arista(u, peso));
    }

    public void agregarEstacion(int nodo) {
        estaciones.add(nodo);
    }

    /**
     * Encontrar la estación más cercana para cada nodo.
     *
     * @return int[] donde result[i] = id de la estación más cercana al nodo i,
     *         o -1 si no hay camino a ninguna estación
     */
    public int[] encontrarEstacionMasCercana() {
        // TODO: implementar Dijkstra multi-fuente
        // 1. Inicializar dist[] = INF, source[] = -1, pred[] = -1
        // 2. PriorityQueue<Estado> donde Estado = (dist, nodo)
        // 3. Para cada estación: dist[estacion] = 0, source[estacion] = estacion, agregar a heap
        // 4. Mientras heap no vacío:
        //    a. Extraer (d, u)
        //    b. Si d > dist[u], seguir (optimización)
        //    c. Para cada arista (u, v, peso):
        //       Si dist[v] > dist[u] + peso:
        //         dist[v] = dist[u] + peso
        //         source[v] = source[u]
        //         pred[v] = u
        //         heap.add((dist[v], v))
        // 5. Devolver source[]
        return null;
    }

    /**
     * Reconstruir la ruta desde un nodo hasta su estación más cercana.
     */
    public List<Integer> reconstruirRuta(int nodo, int[] pred) {
        // TODO: seguir pred[] desde nodo hasta que pred sea -1
        return null;
    }

    public static void main(String[] args) {
        // TODO: construir un grafo de ejemplo, agregar estaciones, ejecutar
        System.out.println("Ej03: Rutas de Evacuación");
    }
}
