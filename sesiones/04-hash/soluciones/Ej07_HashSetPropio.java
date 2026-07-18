/**
 * Ej07: HashSet propio (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * HashSet<T> implementado con Ej02_HashChaining internamente.
 * Como en Java: HashSet<T> = HashMap<T, Object> con PRESENT como valor dummy.
 *
 * Operaciones:
 *   - add: O(1) promedio
 *   - remove: O(1) promedio
 *   - contains: O(1) promedio
 */
public class Ej07_HashSetPropio<T> {

    private Ej02_HashChaining<T, Object> map;
    private static final Object PRESENT = new Object();

    public Ej07_HashSetPropio() {
        map = new Ej02_HashChaining<>();
    }

    public boolean add(T elemento) {
        return map.put(elemento, PRESENT) == null;
    }

    public boolean remove(T elemento) {
        return map.remove(elemento) != null;
    }

    public boolean contains(T elemento) {
        return map.get(elemento) != null;
    }

    public int size() {
        return map.size();
    }

    public boolean isEmpty() {
        return map.isEmpty();
    }

    public static void main(String[] args) {
        Ej07_HashSetPropio<String> set = new Ej07_HashSetPropio<>();

        assert set.isEmpty();
        assert set.size() == 0;

        // Agregar
        assert set.add("hola");
        assert set.add("mundo");
        assert set.add("java");

        assert !set.isEmpty();
        assert set.size() == 3;
        assert set.contains("hola");
        assert set.contains("mundo");
        assert set.contains("java");

        // Agregar duplicado → false
        assert !set.add("hola");
        assert set.size() == 3;

        // Verificar existencia
        assert set.contains("hola");
        assert !set.contains("noexiste");

        // Eliminar
        assert set.remove("hola");
        assert set.size() == 2;
        assert !set.contains("hola");

        // Eliminar inexistente → false
        assert !set.remove("noexiste");

        // Eliminar todo
        assert set.remove("mundo");
        assert set.remove("java");
        assert set.isEmpty();

        // Integers
        Ej07_HashSetPropio<Integer> nums = new Ej07_HashSetPropio<>();
        for (int i = 0; i < 50; i++) {
            assert nums.add(i);
        }
        assert nums.size() == 50;
        for (int i = 0; i < 50; i++) {
            assert nums.contains(i);
        }

        System.out.println("Ej07: HashSet propio SOLUCIÓN OK");
    }
}
