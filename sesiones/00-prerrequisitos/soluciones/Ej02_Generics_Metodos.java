/**
 * Métodos Genéricos e Intercambio (⭐)
 * 
 * Implementá dos métodos genéricos en una clase Utils:
 * 
 * 1. intercambiar(T[] arr, int i, int j): intercambia dos posiciones de un arreglo
 * 2. maximo(T a, T b, Comparator<T> cmp): devuelve el mayor según el comparator
 * 
 * Los métodos genéricos tienen el <T> ANTES del return type.
 * El T del método es independiente del T de la clase.
 */
import java.util.Comparator;
import java.util.Arrays;

public class Ej02_Generics_Metodos {
    // Clase con métodos genéricos
    static class Utils {
        // Método genérico: <T> va antes de void
        // Intercambia elementos en un arreglo
        public static <T> void intercambiar(T[] arr, int i, int j) {
            T temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        
        // Método genérico que usa Comparator
        // T no necesita restricción porque el Comparator se encarga
        public static <T> T maximo(T a, T b, Comparator<T> cmp) {
            return cmp.compare(a, b) >= 0 ? a : b;
        }
    }
    
    public static void main(String[] args) {
        // Prueba de intercambiar
        Integer[] nums = {1, 2, 3, 4, 5};
        System.out.println("Antes: " + Arrays.toString(nums));
        Utils.intercambiar(nums, 0, 4);
        System.out.println("Después de intercambiar(0,4): " + Arrays.toString(nums) + " (esperado: [5, 2, 3, 4, 1])");
        
        String[] palabras = {"hola", "mundo"};
        Utils.intercambiar(palabras, 0, 1);
        System.out.println("Palabras: " + Arrays.toString(palabras) + " (esperado: [mundo, hola])");
        
        // Prueba de máximo
        Integer a = 10, b = 20;
        Integer max = Utils.maximo(a, b, Integer::compareTo);
        System.out.println("Máximo: " + max + " (esperado: 20)");
        
        String s1 = "abc", s2 = "xyz";
        String maxStr = Utils.maximo(s1, s2, Comparator.naturalOrder());
        System.out.println("Máximo string: " + maxStr + " (esperado: xyz)");
        
        // Con lambda explícita
        Integer max2 = Utils.maximo(42, 17, (x, y) -> Integer.compare(x, y));
        System.out.println("Máximo con lambda: " + max2 + " (esperado: 42)");
    }
}
