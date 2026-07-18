import java.util.*;

/**
 * Ej11: Cache LRU (Least Recently Used) (⭐⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Cache con capacidad limitada que elimina el elemento usado
 * menos recientemente cuando alcanza el límite.
 *
 * Estructura: HashMap<K, Nodo> + lista doblemente enlazada
 * - get: O(1)
 * - put: O(1)
 */
public class Ej11_CacheLRU<K, V> {

    private static class Nodo<K, V> {
        K clave;
        V valor;
        Nodo<K, V> anterior;
        Nodo<K, V> siguiente;

        Nodo(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
        }
    }

    private final int capacidad;
    private Nodo<K, V> cabeza;
    private Nodo<K, V> cola;
    private Map<K, Nodo<K, V>> mapa;

    public Ej11_CacheLRU(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("Capacidad debe ser > 0");
        }
        this.capacidad = capacidad;
        this.mapa = new HashMap<>();
    }

    public V get(K clave) {
        Nodo<K, V> nodo = mapa.get(clave);
        if (nodo == null) return null;

        moverAlFrente(nodo);
        return nodo.valor;
    }

    public void put(K clave, V valor) {
        if (mapa.containsKey(clave)) {
            Nodo<K, V> nodo = mapa.get(clave);
            nodo.valor = valor;
            moverAlFrente(nodo);
            return;
        }

        if (mapa.size() >= capacidad) {
            Nodo<K, V> ultimo = eliminarUltimo();
            if (ultimo != null) {
                mapa.remove(ultimo.clave);
            }
        }

        Nodo<K, V> nodo = new Nodo<>(clave, valor);
        agregarAlFrente(nodo);
        mapa.put(clave, nodo);
    }

    private void moverAlFrente(Nodo<K, V> nodo) {
        if (nodo == cabeza) return;

        eliminarNodo(nodo);
        agregarAlFrente(nodo);
    }

    private void agregarAlFrente(Nodo<K, V> nodo) {
        nodo.anterior = null;
        nodo.siguiente = cabeza;

        if (cabeza != null) {
            cabeza.anterior = nodo;
        }
        cabeza = nodo;

        if (cola == null) {
            cola = nodo;
        }
    }

    private void eliminarNodo(Nodo<K, V> nodo) {
        Nodo<K, V> prev = nodo.anterior;
        Nodo<K, V> next = nodo.siguiente;

        if (prev != null) prev.siguiente = next;
        if (next != null) next.anterior = prev;

        if (nodo == cabeza) cabeza = next;
        if (nodo == cola) cola = prev;
    }

    private Nodo<K, V> eliminarUltimo() {
        if (cola == null) return null;

        Nodo<K, V> nodo = cola;

        if (nodo.anterior != null) {
            nodo.anterior.siguiente = null;
        }
        cola = nodo.anterior;

        if (cola == null) {
            cabeza = null;
        }

        return nodo;
    }

    public int size() {
        return mapa.size();
    }

    public static void main(String[] args) {
        // Capacidad 3
        Ej11_CacheLRU<Integer, String> cache = new Ej11_CacheLRU<>(3);

        assert cache.size() == 0;

        // Insertar hasta capacidad
        cache.put(1, "uno");
        cache.put(2, "dos");
        cache.put(3, "tres");
        assert cache.size() == 3;

        // Acceder a 1 → mueve al frente; 2 queda como el más viejo
        assert cache.get(1).equals("uno");

        // Insertar 4 → debe eliminar 2 (el menos reciente)
        cache.put(4, "cuatro");
        assert cache.size() == 3;
        assert cache.get(2) == null;  // 2 fue eliminado por LRU
        assert cache.get(1).equals("uno");
        assert cache.get(3).equals("tres");
        assert cache.get(4).equals("cuatro");

        // Actualizar existente
        cache.put(1, "UNO");
        assert cache.get(1).equals("UNO");

        // Capacidad 1
        Ej11_CacheLRU<String, String> cache1 = new Ej11_CacheLRU<>(1);
        cache1.put("a", "A");
        assert cache1.get("a").equals("A");
        cache1.put("b", "B");
        assert cache1.get("a") == null;
        assert cache1.get("b").equals("B");

        // get de inexistente
        assert cache1.get("zzz") == null;

        System.out.println("Ej11: Cache LRU SOLUCIÓN OK");
    }
}
