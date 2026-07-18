import java.util.*;

/**
 * Ej09: Two-sum problem (⭐⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Dado un arreglo de enteros y un target, encuentra dos números
 * que sumen target. Devuelve sus índices.
 *
 * Complejidad: O(n) tiempo, O(n) espacio
 */
public class Ej09_TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[]{-1, -1};
        }

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complemento = target - nums[i];
            if (map.containsKey(complemento)) {
                return new int[]{map.get(complemento), i};
            }
            map.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        // Caso 1: ejemplo clásico
        int[] r1 = twoSum(new int[]{2, 7, 11, 15}, 9);
        assert r1[0] == 0 && r1[1] == 1 : "Esperado {0, 1}, obtuve {" + r1[0] + ", " + r1[1] + "}";

        // Caso 2: índices no consecutivos
        int[] r2 = twoSum(new int[]{3, 2, 4}, 6);
        assert r2[0] == 1 && r2[1] == 2 : "Esperado {1, 2}";

        // Caso 3: mismo valor repetido
        int[] r3 = twoSum(new int[]{3, 3}, 6);
        assert r3[0] == 0 && r3[1] == 1 : "Esperado {0, 1}";

        // Caso 4: sin solución
        int[] r4 = twoSum(new int[]{1, 2, 3}, 7);
        assert r4[0] == -1 && r4[1] == -1;

        // Caso 5: números negativos
        int[] r5 = twoSum(new int[]{-3, 4, 3, 90}, 0);
        assert r5[0] == 0 && r5[1] == 2 : "Esperado {0, 2}";

        // Caso 6: arreglo vacío
        int[] r6 = twoSum(new int[]{}, 5);
        assert r6[0] == -1 && r6[1] == -1;

        // Caso 7: un solo elemento
        int[] r7 = twoSum(new int[]{5}, 5);
        assert r7[0] == -1 && r7[1] == -1;

        // Caso 8: target 0 con opuestos
        int[] r8 = twoSum(new int[]{-10, 20, 10, -5}, 0);
        assert r8[0] == 0 && r8[1] == 2 : "Esperado {0, 2}";

        System.out.println("Ej09: Two-sum SOLUCIÓN OK");
    }
}
