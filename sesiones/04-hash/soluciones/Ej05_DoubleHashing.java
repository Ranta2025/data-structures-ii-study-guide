/**
 * Ej05: Tabla hash con Double Hashing (⭐⭐⭐) — SOLUCIÓN
 *
 * Direccionamiento abierto con double hashing:
 *   probe = (hash1(k) + i * hash2(k)) % capacidad
 *
 * hash1(k) = k.hashCode() % capacidad
 * hash2(k) = PRIMO_HASH2 - (k.hashCode() % PRIMO_HASH2)
 *
 * Operaciones:
 *   - put: O(1) promedio, O(n) peor caso
 *   - get: O(1) promedio, O(n) peor caso
 *   - remove: O(1) promedio, O(n) peor caso
 */
public class Ej05_DoubleHashing<K, V> {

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
    private int capacidad;
    private static final int PRIMO_HASH2 = 7;

    @SuppressWarnings("unchecked")
    public Ej05_DoubleHashing(int capacidad) {
        this.capacidad = siguientePrimo(capacidad);
        tabla = new Entrada[this.capacidad];
        tamaño = 0;
        usados = 0;
    }

    private boolean esPrimo(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    private int siguientePrimo(int n) {
        while (!esPrimo(n)) n++;
        return n;
    }

    private int hash1(K clave) {
        if (clave == null) throw new IllegalArgumentException("Clave no puede ser null");
        return Math.floorMod(clave.hashCode(), capacidad);
    }

    private int hash2(K clave) {
        int h = Math.floorMod(clave.hashCode(), PRIMO_HASH2);
        int resultado = PRIMO_HASH2 - h;
        return resultado == 0 ? 1 : resultado;
    }

    public void put(K clave, V valor) {
        if (usados >= capacidad / 2) {
            rehash();
        }

        int h1 = hash1(clave);
        int h2 = hash2(clave);
        int idx = h1;
        int i = 0;

        while (tabla[idx] != null && tabla[idx].activo) {
            if (tabla[idx].clave.equals(clave)) {
                tabla[idx].valor = valor;
                return;
            }
            i++;
            idx = Math.floorMod(h1 + i * h2, capacidad);
        }

        tabla[idx] = new Entrada<>(clave, valor);
        tamaño++;
        usados++;
    }

    public V get(K clave) {
        int h1 = hash1(clave);
        int h2 = hash2(clave);
        int idx = h1;
        int i = 0;

        while (tabla[idx] != null) {
            if (tabla[idx].activo && tabla[idx].clave.equals(clave)) {
                return tabla[idx].valor;
            }
            i++;
            idx = Math.floorMod(h1 + i * h2, capacidad);
        }
        return null;
    }

    public V remove(K clave) {
        int h1 = hash1(clave);
        int h2 = hash2(clave);
        int idx = h1;
        int i = 0;

        while (tabla[idx] != null) {
            if (tabla[idx].activo && tabla[idx].clave.equals(clave)) {
                V valor = tabla[idx].valor;
                tabla[idx].activo = false;
                tamaño--;
                return valor;
            }
            i++;
            idx = Math.floorMod(h1 + i * h2, capacidad);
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
        capacidad = siguientePrimo(capacidad * 2);
        tabla = new Entrada[capacidad];
        tamaño = 0;
        usados = 0;

        for (Entrada<K, V> e : vieja) {
            if (e != null && e.activo) {
                put(e.clave, e.valor);
            }
        }
    }

    public static void main(String[] args) {
        Ej05_DoubleHashing<String, Integer> map = new Ej05_DoubleHashing<>(8);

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

        // Eliminar
        assert map.remove("b") == 2;
        assert map.get("b") == null;
        assert map.size() == 2;

        // Elementos siguen accesibles
        assert map.get("a") == 100;
        assert map.get("c") == 3;

        // Insertar después de eliminar
        map.put("d", 4);
        assert map.get("d") == 4;

        // Muchos elementos
        Ej05_DoubleHashing<Integer, String> big = new Ej05_DoubleHashing<>(7);
        for (int i = 0; i < 30; i++) {
            big.put(i, "v" + i);
        }
        assert big.size() == 30;
        for (int i = 0; i < 30; i++) {
            assert big.get(i).equals("v" + i);
        }

        System.out.println("Ej05: Double Hashing SOLUCIÓN OK");
    }
}
