/**
 * Ej09: Two-sum problem (⭐⭐⭐⭐⭐)
 *
 * Dado un arreglo de enteros y un target, encontrar DOS números
 * que sumen target. Devolver sus índices.
 *
 * Métodos a implementar:
 *   - int[] twoSum(int[] nums, int target): devuelve {índice1, índice2}
 *     o {-1, -1} si no existe solución
 *
 * Pistas:
 *   - Usá un HashMap<Integer, Integer> (valor → índice)
 *   - Para cada elemento, calculá complemento = target - nums[i]
 *   - Si el complemento está en el mapa, devolvé {map.get(complemento), i}
 *   - Si no, agregá nums[i] al mapa
 *   - Una sola pasada → O(n)
 *
 * CASOS BORDE:
 *   - Arreglo vacío o con 1 elemento → {-1, -1}
 *   - Múltiples soluciones (devolver la primera)
 *   - Números negativos
 *   - El mismo elemento usado dos veces (NO debe pasar)
 *   - target 0 con negativos
 */
public class Ej09_TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        // TODO
        return new int[]{-1, -1};
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // TODO: probar con casos conocidos
        // Ej: nums = {2, 7, 11, 15}, target = 9 → {0, 1}
        // Ej: nums = {3, 2, 4}, target = 6 → {1, 2}
        // Ej: nums = {3, 3}, target = 6 → {0, 1}
        // Ej: nums = {1, 2, 3}, target = 7 → {-1, -1}
        System.out.println("Ej09: Two-sum problem");
    }
}
