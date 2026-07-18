/**
 * Ej03: Tabla hash con Linear Probing (⭐⭐) — SOLUCIÓN
 *
 * Direccionamiento abierto con linear probing: (hash(k) + i) % tamaño.
 * Usa tombstones para eliminación.
 *
 * Operaciones:
 *   - put: O(1) promedio, O(n) peor caso
 *   - get: O(1) promedio, O(n) peor caso
 *   - remove: O(1) promedio, O(n) peor caso
 */
public class Ej03_LinearProbing<K, V> {

    private static class Entrada<K, V> {
        K clave;
        V valor;
        boolean activo;

        Entrada(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
            this.activo = true;
        }
    }

    private Entrada<K, V>[] tabla;
    private int tamaño;
    private int usados;
    private static final int CAPACIDAD_INICIAL = 16;

    @SuppressWarnings("unchecked")
    public Ej03_LinearProbing() {
        tabla = new Entrada[CAPACIDAD_INICIAL];
        tamaño = 0;
        usados = 0;
    }

    private int hash(K clave) {
        if (clave == null) throw new IllegalArgumentException("Clave no puede ser null");
        return Math.floorMod(clave.hashCode(), tabla.length);
    }

    public void put(K clave, V valor) {
        if (usados >= tabla.length / 2) {
            rehash();
        }

        int idx = hash(clave);
        int i = 0;
        while (tabla[idx] != null && tabla[idx].activo) {
            if (tabla[idx].clave.equals(clave)) {
                tabla[idx].valor = valor;
                return;
            }
            i++;
            idx = (hash(clave) + i) % tabla.length;
        }

        tabla[idx] = new Entrada<>(clave, valor);
        tamaño++;
        usados++;
    }

    public V get(K clave) {
        int idx = hash(clave);
        int i = 0;
        while (tabla[idx] != null) {
            if (tabla[idx].activo && tabla[idx].clave.equals(clave)) {
                return tabla[idx].valor;
            }
            i++;
            idx = (hash(clave) + i) % tabla.length;
        }
        return null;
    }

    public V remove(K clave) {
        int idx = hash(clave);
        int i = 0;
        while (tabla[idx] != null) {
            if (tabla[idx].activo && tabla[idx].clave.equals(clave)) {
                V valor = tabla[idx].valor;
                tabla[idx].activo = false;
                tamaño--;
                return valor;
            }
            i++;
            idx = (hash(clave) + i) % tabla.length;
        }
        return null;
    }

    public int size() {
        return tamaño;
    }

    public boolean isEmpty() {
        return tamaño == 0;
    }

    @SuppressWarnings("unchecked")
    private void rehash() {
        Entrada<K, V>[] vieja = tabla;
        tabla = new Entrada[vieja.length * 2];
        tamaño = 0;
        usados = 0;

        for (Entrada<K, V> e : vieja) {
            if (e != null && e.activo) {
                put(e.clave, e.valor);
            }
        }
    }

    public static void main(String[] args) {
        Ej03_LinearProbing<String, Integer> map = new Ej03_LinearProbing<>();

        assert map.isEmpty();
        assert map.size() == 0;

        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);

        assert map.size() == 3;
        assert map.get("a") == 1;
        assert map.get("b") == 2;
        assert map.get("c") == 3;

        // Actualizar
        map.put("a", 100);
        assert map.get("a") == 100;
        assert map.size() == 3;

        // Eliminar
        assert map.remove("b") == 2;
        assert map.size() == 2;
        assert map.get("b") == null;

        // Después de eliminar, los otros elementos siguen accesibles
        assert map.get("a") == 100;
        assert map.get("c") == 3;

        // Insertar después de eliminar (usa tombstone)
        map.put("d", 4);
        assert map.get("d") == 4;
        assert map.size() == 3;

        // Eliminar inexistente
        assert map.remove("zzz") == null;

        // Forzar rehash insertando muchos elementos
        Ej03_LinearProbing<Integer, String> big = new Ej03_LinearProbing<>();
        for (int i = 0; i < 50; i++) {
            big.put(i, "v" + i);
        }
        assert big.size() == 50;
        for (int i = 0; i < 50; i++) {
            assert big.get(i).equals("v" + i);
        }

        System.out.println("Ej03: Linear Probing SOLUCIÓN OK");
    }
}
