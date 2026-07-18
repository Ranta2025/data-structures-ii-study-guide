/**
 * Ej02: Tabla hash con encadenamiento (Separate Chaining) (⭐⭐) — SOLUCIÓN
 *
 * Tabla hash genérica <K, V> con listas enlazadas para colisiones.
 *
 * Operaciones:
 *   - put: O(1) promedio, O(n) peor caso
 *   - get: O(1) promedio, O(n) peor caso
 *   - remove: O(1) promedio, O(n) peor caso
 */
public class Ej02_HashChaining<K, V> {

    private static class Nodo<K, V> {
        K clave;
        V valor;
        Nodo<K, V> siguiente;

        Nodo(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
        }
    }

    private Nodo<K, V>[] buckets;
    private int tamaño;
    private static final int CAPACIDAD_INICIAL = 16;

    @SuppressWarnings("unchecked")
    public Ej02_HashChaining() {
        buckets = new Nodo[CAPACIDAD_INICIAL];
        tamaño = 0;
    }

    private int hash(K clave) {
        if (clave == null) throw new IllegalArgumentException("Clave no puede ser null");
        return Math.floorMod(clave.hashCode(), buckets.length);
    }

    public V put(K clave, V valor) {
        int idx = hash(clave);
        Nodo<K, V> actual = buckets[idx];

        while (actual != null) {
            if (actual.clave.equals(clave)) {
                V viejo = actual.valor;
                actual.valor = valor;
                return viejo;
            }
            actual = actual.siguiente;
        }

        Nodo<K, V> nuevo = new Nodo<>(clave, valor);
        nuevo.siguiente = buckets[idx];
        buckets[idx] = nuevo;
        tamaño++;
        return null;
    }

    public V get(K clave) {
        int idx = hash(clave);
        Nodo<K, V> actual = buckets[idx];

        while (actual != null) {
            if (actual.clave.equals(clave)) {
                return actual.valor;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public V remove(K clave) {
        int idx = hash(clave);
        Nodo<K, V> actual = buckets[idx];
        Nodo<K, V> previo = null;

        while (actual != null) {
            if (actual.clave.equals(clave)) {
                if (previo == null) {
                    buckets[idx] = actual.siguiente;
                } else {
                    previo.siguiente = actual.siguiente;
                }
                tamaño--;
                return actual.valor;
            }
            previo = actual;
            actual = actual.siguiente;
        }
        return null;
    }

    public int size() {
        return tamaño;
    }

    public boolean isEmpty() {
        return tamaño == 0;
    }

    public static void main(String[] args) {
        Ej02_HashChaining<String, Integer> map = new Ej02_HashChaining<>();

        assert map.isEmpty();
        assert map.size() == 0;

        // Insertar
        map.put("uno", 1);
        map.put("dos", 2);
        map.put("tres", 3);

        assert !map.isEmpty();
        assert map.size() == 3;
        assert map.get("uno") == 1;
        assert map.get("dos") == 2;
        assert map.get("tres") == 3;

        // Actualizar
        map.put("uno", 100);
        assert map.get("uno") == 100;
        assert map.size() == 3;

        // Eliminar
        assert map.remove("dos") == 2;
        assert map.size() == 2;
        assert map.get("dos") == null;

        // Eliminar inexistente
        assert map.remove("noexiste") == null;

        // Eliminar hasta vaciar
        assert map.remove("uno") == 100;
        assert map.remove("tres") == 3;
        assert map.isEmpty();

        // Insertar después de eliminar todo
        map.put("nuevo", 42);
        assert map.get("nuevo") == 42;
        assert map.size() == 1;

        // Colisiones forzadas (strings que dan mismo hash)
        Ej02_HashChaining<Integer, String> map2 = new Ej02_HashChaining<>();
        for (int i = 0; i < 100; i++) {
            map2.put(i, "v" + i);
        }
        assert map2.size() == 100;
        for (int i = 0; i < 100; i++) {
            assert map2.get(i).equals("v" + i);
        }

        System.out.println("Ej02: Hash Chaining SOLUCIÓN OK");
    }
}
