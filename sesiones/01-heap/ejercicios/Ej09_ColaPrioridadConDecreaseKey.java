/**
 * Ej09: Cola de prioridad con decrease-key (⭐⭐⭐⭐⭐)
 *
 * Implementá un heap que soporte la operación "disminuirClave(i, nuevoValor)".
 * Esta operación es FUNDAMENTAL para el algoritmo de Dijkstra.
 *
 * En Dijkstra, cuando encontrás un camino más corto a un nodo,
 * necesitás disminuir su distancia en la cola de prioridad.
 * java.util.PriorityQueue NO tiene decrease-key.
 *
 * Estrategia:
 *   - Guardar un arreglo de índices que mapee cada elemento a su posición
 *     en el heap (indexMap).
 *   - Al disminuir la clave, buscás la posición del elemento,
 *     actualizás su valor, y hacés sift-up (porque el valor disminuye,
 *     entonces "sube" hacia la raíz en un min-heap).
 *
 * IMPORTANTE: Acá los elementos son objetos con un identificador único
 * y un valor (prioridad). Usamos un arreglo auxiliar para trackear
 * la posición de cada elemento por su ID.
 *
 * CASOS BORDE:
 *   - decrease-key de un elemento que no está en el heap
 *   - decrease-key a un valor MAYOR (no debería pasar, pero validar)
 *   - Elemento en la raíz
 *   - Elemento en una hoja
 */
public class Ej09_ColaPrioridadConDecreaseKey {

    static class Nodo {
        int id;
        int valor;

        Nodo(int id, int valor) {
            this.id = id;
            this.valor = valor;
        }
    }

    private Nodo[] heap;
    private int[] posicion; // posicion[id] = índice en el heap
    private int tam;

    public Ej09_ColaPrioridadConDecreaseKey(int maxNodos) {
        heap = new Nodo[maxNodos];
        posicion = new int[maxNodos];
        // Inicializar posiciones como -1 (no está en el heap)
        for (int i = 0; i < maxNodos; i++) posicion[i] = -1;
        tam = 0;
    }

    public void insert(Nodo nodo) {
        // TODO: insertar al final, actualizar posición, sift-up
    }

    public Nodo extractMin() {
        // TODO: extraer raíz, actualizar posiciones, sift-down
        return null;
    }

    /**
     * Disminuye el valor del nodo con el ID dado.
     * nuevoValor debe ser MENOR que el valor actual.
     */
    public void decreaseKey(int id, int nuevoValor) {
        // TODO: encontrar el nodo por ID, actualizar valor, sift-up
        // 1. Obtener índice desde posicion[id]
        // 2. Validar que nuevoValor < heap[idx].valor
        // 3. Actualizar heap[idx].valor
        // 4. Hacer sift-up desde idx (porque el valor disminuyó)
    }

    public boolean isEmpty() {
        return tam == 0;
    }

    public boolean contiene(int id) {
        return posicion[id] != -1;
    }

    // ─── Métodos privados ────────────────────────────────────────────────

    private void siftUp(int i) {
        // TODO: min-heap sift-up
    }

    private void siftDown(int i) {
        // TODO: min-heap sift-down
    }

    private void swap(int i, int j) {
        Nodo tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
        // TODO: actualizar posiciones de los nodos intercambiados
    }

    // ─── Pruebas ─────────────────────────────────────────────────────────

    public static void main(String[] args) {
        Ej09_ColaPrioridadConDecreaseKey pq = new Ej09_ColaPrioridadConDecreaseKey(5);

        pq.insert(new Nodo(0, 10)); // id=0, valor=10
        pq.insert(new Nodo(1, 5));  // id=1, valor=5
        pq.insert(new Nodo(2, 8));  // id=2, valor=8
        pq.insert(new Nodo(3, 3));  // id=3, valor=3

        // decrease-key: el nodo 0 pasa de valor 10 a valor 1
        pq.decreaseKey(0, 1);

        // Ahora el orden de extracción debería ser: 0(valor 1), 3(valor 3), 1(valor 5), 2(valor 8)
        assert pq.extractMin().id == 0 : "Decrease-key no funcionó";
        assert pq.extractMin().id == 3 : "Decrease-key no funcionó";

        System.out.println("Ej09: Decrease-key OK");
    }
}
