/**
 * Ej09: Cola de prioridad con decrease-key (⭐⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Heap que soporta "disminuirClave(id, nuevoValor)" — operación
 * FUNDAMENTAL para el algoritmo de Dijkstra.
 *
 * java.util.PriorityQueue NO tiene decrease-key.
 *
 * Para soportar decrease-key en O(log n):
 *   1. Mantenemos un arreglo posicion[] que mapea id → índice en el heap.
 *   2. Al hacer swap, actualizamos posiciones.
 *   3. decrease-key: encontramos el índice por ID, actualizamos valor,
 *      y hacemos sift-up (porque al disminuir, la prioridad "sube").
 *
 * SUTILEZA IMPORTANTE:
 *   En un min-heap, al DISMINUIR el valor de un nodo, ese nodo
 *   asciende (sift-up). La implementación debe manejar decrease-key
 *   y también soportaría increase-key (con sift-down), pero
 *   decrease-key es lo que necesita Dijkstra.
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
    private int[] posicion;
    private int tam;

    public Ej09_ColaPrioridadConDecreaseKey(int maxNodos) {
        heap = new Nodo[maxNodos];
        posicion = new int[maxNodos];
        for (int i = 0; i < maxNodos; i++) posicion[i] = -1;
        tam = 0;
    }

    public void insert(Nodo nodo) {
        if (tam == heap.length) {
            throw new IllegalStateException("Heap lleno");
        }
        if (nodo.id < 0 || nodo.id >= posicion.length) {
            throw new IllegalArgumentException("ID fuera de rango: " + nodo.id);
        }
        heap[tam] = nodo;
        posicion[nodo.id] = tam;
        siftUp(tam);
        tam++;
    }

    public Nodo extractMin() {
        if (tam == 0) {
            throw new IllegalStateException("Heap vacío");
        }
        Nodo min = heap[0];
        posicion[min.id] = -1;

        tam--;
        heap[0] = heap[tam];
        if (tam > 0) {
            posicion[heap[0].id] = 0;
            siftDown(0);
        }

        return min;
    }

    /**
     * Disminuye el valor del nodo con el ID dado.
     * nuevoValor debe ser MENOR que el valor actual.
     */
    public void decreaseKey(int id, int nuevoValor) {
        if (id < 0 || id >= posicion.length || posicion[id] == -1) {
            throw new IllegalArgumentException("El nodo " + id + " no está en el heap");
        }
        int idx = posicion[id];
        if (nuevoValor >= heap[idx].valor) {
            throw new IllegalArgumentException(
                "nuevoValor (" + nuevoValor + ") debe ser menor que el actual ("
                + heap[idx].valor + ")"
            );
        }
        heap[idx].valor = nuevoValor;
        siftUp(idx);
    }

    public boolean isEmpty() {
        return tam == 0;
    }

    public boolean contiene(int id) {
        if (id < 0 || id >= posicion.length) return false;
        return posicion[id] != -1;
    }

    public int size() {
        return tam;
    }

    public Nodo peek() {
        if (tam == 0) return null;
        return heap[0];
    }

    // ─── Métodos privados ────────────────────────────────────────────────

    private void siftUp(int i) {
        while (i > 0 && heap[i].valor < heap[(i - 1) / 2].valor) {
            swap(i, (i - 1) / 2);
            i = (i - 1) / 2;
        }
    }

    private void siftDown(int i) {
        while (true) {
            int menor = i;
            int izq = 2 * i + 1;
            int der = 2 * i + 2;

            if (izq < tam && heap[izq].valor < heap[menor].valor) menor = izq;
            if (der < tam && heap[der].valor < heap[menor].valor) menor = der;

            if (menor == i) break;

            swap(i, menor);
            i = menor;
        }
    }

    private void swap(int i, int j) {
        Nodo tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
        posicion[heap[i].id] = i;
        posicion[heap[j].id] = j;
    }

    // ─── Pruebas ─────────────────────────────────────────────────────────

    public static void main(String[] args) {
        // Simulación de Dijkstra: nodos con distancias
        Ej09_ColaPrioridadConDecreaseKey pq = new Ej09_ColaPrioridadConDecreaseKey(5);

        pq.insert(new Nodo(0, 100)); // distancia infinita (simulada)
        pq.insert(new Nodo(1, 50));
        pq.insert(new Nodo(2, 20));
        pq.insert(new Nodo(3, 10));
        pq.insert(new Nodo(4, 5));

        // Disminuir clave del nodo 0: encontramos un camino más corto
        pq.decreaseKey(0, 3);

        // El orden de extracción ahora debería ser 0(valor 3), 4(valor 5), 3(valor 10), 2(valor 20), 1(valor 50)
        assert pq.extractMin().id == 0 : "Decrease-key debería haber subido el nodo 0";
        assert pq.extractMin().id == 4 : "Siguiente debería ser 4";
        assert pq.extractMin().id == 3 : "Siguiente debería ser 3";
        assert pq.extractMin().id == 2 : "Siguiente debería ser 2";
        assert pq.extractMin().id == 1 : "Siguiente debería ser 1";

        // Verificar que está vacío
        assert pq.isEmpty();

        // Probar que decrease-key valida que nuevo valor sea menor
        Ej09_ColaPrioridadConDecreaseKey pq2 = new Ej09_ColaPrioridadConDecreaseKey(3);
        pq2.insert(new Nodo(0, 10));
        pq2.insert(new Nodo(1, 20));

        try {
            pq2.decreaseKey(0, 15); // 15 > 10, debería fallar
            assert false : "Debió lanzar excepción por decrease-key con valor mayor";
        } catch (IllegalArgumentException e) {
            // OK
        }

        // Probar decrease-key de nodo que no está
        try {
            pq2.decreaseKey(99, 5);
            assert false : "Debió lanzar excepción por ID inexistente";
        } catch (IllegalArgumentException e) {
            // OK
        }

        System.out.println("Ej09: Decrease-key SOLUCIÓN OK");
    }
}
