/**
 * Ej02: Cache LRU con Estadísticas (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Estrategia:
 *   - HashMap<String, Nodo> para get O(1)
 *   - Lista doblemente enlazada con centinelas para orden LRU
 *   - Contador de accesos en cada nodo
 *   - MinHeap de tamaño k para topK (heap de Map.Entry comparado por accesos)
 *
 * Complejidad:
 *   - get: O(1) promedio
 *   - put: O(1) promedio
 *   - topK: O(n log k) donde n = cantidad de claves
 *   - hitRatio: O(1)
 *
 * Espacio: O(capacidad)
 */
import java.util.*;

public class Sol02_CacheLRU {

    private class Nodo {
        String key, value;
        int accesos;
        Nodo prev, next;

        Nodo(String key, String value) {
            this.key = key;
            this.value = value;
            this.accesos = 0;
        }
    }

    private int capacidad;
    private Map<String, Nodo> mapa;
    private Nodo head, tail;
    private int hits, misses;

    public Sol02_CacheLRU(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("Capacidad debe ser positiva");
        }
        this.capacidad = capacidad;
        this.mapa = new HashMap<>();
        this.head = new Nodo("", "");
        this.tail = new Nodo("", "");
        head.next = tail;
        tail.prev = head;
        this.hits = 0;
        this.misses = 0;
    }

    public String get(String key) {
        Nodo n = mapa.get(key);
        if (n != null) {
            hits++;
            n.accesos++;
            moverAlFrente(n);
            return n.value;
        }
        misses++;
        return null;
    }

    public void put(String key, String value) {
        Nodo n = mapa.get(key);
        if (n != null) {
            n.value = value;
            n.accesos++;
            moverAlFrente(n);
            return;
        }
        if (mapa.size() == capacidad) {
            Nodo aRemover = tail.prev;
            eliminar(aRemover);
            mapa.remove(aRemover.key);
        }
        Nodo nuevo = new Nodo(key, value);
        mapa.put(key, nuevo);
        insertarAlFrente(nuevo);
    }

    public double hitRatio() {
        int total = hits + misses;
        return total == 0 ? 0.0 : (double) hits / total;
    }

    public List<String> topK(int k) {
        if (k <= 0 || mapa.isEmpty()) return new ArrayList<>();

        PriorityQueue<Map.Entry<String, Integer>> minHeap = new PriorityQueue<>(
            (a, b) -> a.getValue() - b.getValue()
        );

        for (Map.Entry<String, Nodo> e : mapa.entrySet()) {
            int accesos = e.getValue().accesos;
            if (minHeap.size() < k) {
                minHeap.add(new AbstractMap.SimpleEntry<>(e.getKey(), accesos));
            } else if (accesos > minHeap.peek().getValue()) {
                minHeap.poll();
                minHeap.add(new AbstractMap.SimpleEntry<>(e.getKey(), accesos));
            }
        }

        List<String> resultado = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            resultado.add(0, minHeap.poll().getKey());
        }
        return resultado;
    }

    private void moverAlFrente(Nodo nodo) {
        eliminar(nodo);
        insertarAlFrente(nodo);
    }

    private void insertarAlFrente(Nodo nodo) {
        nodo.next = head.next;
        nodo.prev = head;
        head.next.prev = nodo;
        head.next = nodo;
    }

    private void eliminar(Nodo nodo) {
        nodo.prev.next = nodo.next;
        nodo.next.prev = nodo.prev;
    }

    public static void main(String[] args) {
        Sol02_CacheLRU cache = new Sol02_CacheLRU(3);

        cache.put("A", "1");
        cache.put("B", "2");
        cache.put("C", "3");
        cache.get("A");
        cache.get("B");
        cache.get("A");
        cache.get("D"); // miss

        System.out.println("Hits: " + cache.hits + ", Misses: " + cache.misses);
        System.out.println("Hit ratio: " + cache.hitRatio());

        cache.put("E", "5"); // debe eliminar LRU = C
        System.out.println("C after eviction: " + cache.get("C")); // null

        System.out.println("TopK(2): " + cache.topK(2));

        // Test con un solo elemento
        Sol02_CacheLRU cache2 = new Sol02_CacheLRU(1);
        cache2.put("X", "10");
        System.out.println("Un solo elemento: " + cache2.get("X"));

        System.out.println("Sol02: Cache LRU OK");
    }
}
