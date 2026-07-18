/**
 * Ej06: Rehashing automático (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Tabla hash con encadenamiento y rehashing automático.
 * Cuando λ > 0.75, duplica el tamaño y reinserta todo.
 *
 * Operaciones:
 *   - put: O(1) amortizado
 *   - get: O(1) promedio
 *   - remove: O(1) promedio
 *   - rehash: O(n), pero raro → O(1) amortizado
 */
public class Ej06_Rehashing<K, V> {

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
    private static final int CAPACIDAD_INICIAL = 4;
    private static final double FACTOR_CARGA_MAX = 0.75;

    @SuppressWarnings("unchecked")
    public Ej06_Rehashing() {
        buckets = new Nodo[CAPACIDAD_INICIAL];
        tamaño = 0;
    }

    private int hash(K clave, int capacidad) {
        if (clave == null) throw new IllegalArgumentException("Clave no puede ser null");
        return Math.floorMod(clave.hashCode(), capacidad);
    }

    public V put(K clave, V valor) {
        if ((double) tamaño / buckets.length >= FACTOR_CARGA_MAX) {
            rehash();
        }

        int idx = hash(clave, buckets.length);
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
        int idx = hash(clave, buckets.length);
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
        int idx = hash(clave, buckets.length);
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

    public double getLoadFactor() {
        return (double) tamaño / buckets.length;
    }

    public int size() {
        return tamaño;
    }

    @SuppressWarnings("unchecked")
    private void rehash() {
        Nodo<K, V>[] viejo = buckets;
        int nuevaCapacidad = buckets.length * 2;
        buckets = new Nodo[nuevaCapacidad];
        tamaño = 0;

        for (Nodo<K, V> nodo : viejo) {
            while (nodo != null) {
                put(nodo.clave, nodo.valor);
                nodo = nodo.siguiente;
            }
        }
    }

    public static void main(String[] args) {
        Ej06_Rehashing<Integer, String> map = new Ej06_Rehashing<>();

        assert map.size() == 0;
        assert map.getLoadFactor() == 0.0;

        // Insertar hasta forzar varios rehashes (capacidad inicial = 4)
        // λ > 0.75 → rehash cuando tamaño > 3
        for (int i = 0; i < 100; i++) {
            map.put(i, "v" + i);
        }

        assert map.size() == 100;
        assert map.getLoadFactor() <= 0.75;

        // Todos los elementos siguen accesibles
        for (int i = 0; i < 100; i++) {
            assert map.get(i).equals("v" + i);
        }

        // Verificar que el load factor se mantiene bajo control
        // Después de 100 inserciones con capacidad inicial 4, hubo múltiples rehashes
        // 4 → 8 → 16 → 32 → 64 → 128 → λ = 100/128 ≈ 0.78 (justo arriba porque insertamos 100 de una)
        System.out.println("Load factor final: " + map.getLoadFactor());

        // Eliminar algunos elementos
        assert map.remove(0).equals("v0");
        assert map.remove(1).equals("v1");
        assert map.size() == 98;

        // Insertar después de eliminar
        map.put(200, "v200");
        assert map.get(200).equals("v200");

        System.out.println("Ej06: Rehashing SOLUCIÓN OK");
    }
}
