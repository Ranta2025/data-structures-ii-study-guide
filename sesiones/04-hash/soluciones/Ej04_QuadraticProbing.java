/**
 * Ej04: Tabla hash con Quadratic Probing (⭐⭐⭐) — SOLUCIÓN
 *
 * Direccionamiento abierto con quadratic probing: (hash(k) + i²) % capacidad.
 * Capacidad siempre es PRIMO para cubrir todas las casillas.
 *
 * Operaciones:
 *   - put: O(1) promedio, O(n) peor caso
 *   - get: O(1) promedio, O(n) peor caso
 *   - remove: O(1) promedio, O(n) peor caso
 */
public class Ej04_QuadraticProbing<K, V> {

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

    @SuppressWarnings("unchecked")
    public Ej04_QuadraticProbing(int capacidad) {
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

    private int hash(K clave) {
        if (clave == null) throw new IllegalArgumentException("Clave no puede ser null");
        return Math.floorMod(clave.hashCode(), capacidad);
    }

    public void put(K clave, V valor) {
        if (usados >= capacidad / 2) {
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
            idx = Math.floorMod(hash(clave) + i * i, capacidad);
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
            idx = Math.floorMod(hash(clave) + i * i, capacidad);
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
            idx = Math.floorMod(hash(clave) + i * i, capacidad);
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
        Ej04_QuadraticProbing<String, Integer> map = new Ej04_QuadraticProbing<>(8);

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

        // Forzar colisiones con claves que tienen mismo hash
        Ej04_QuadraticProbing<Integer, String> big = new Ej04_QuadraticProbing<>(7);
        for (int i = 0; i < 20; i++) {
            big.put(i, "v" + i);
        }
        assert big.size() == 20;
        for (int i = 0; i < 20; i++) {
            assert big.get(i).equals("v" + i);
        }

        System.out.println("Ej04: Quadratic Probing SOLUCIÓN OK");
    }
}
