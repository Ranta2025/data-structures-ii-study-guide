/**
 * Métodos Genéricos e Intercambio (⭐)
 * 
 * Implementá dos métodos genéricos en una clase Utils:
 * 
 * 1. intercambiar(T[] arr, int i, int j): intercambia dos posiciones de un arreglo
 * 2. maximo(T a, T b, Comparator<T> cmp): devuelve el mayor según el comparator
 * 
 * Después probalos con diferentes tipos.
 */
import java.util.Comparator;
import java.util.Arrays;

public class Ej02_Generics_Metodos {
    // TODO: implementar la clase Utils con los métodos genéricos
    
    public static void main(String[] args) {
        // Prueba de intercambiar
        Integer[] nums = {1, 2, 3, 4, 5};
        System.out.println("Antes: " + Arrays.toString(nums));
        // TODO: intercambiar(nums, 0, 4)
        System.out.println("Después de intercambiar(0,4): " + Arrays.toString(nums) + " (esperado: [5, 2, 3, 4, 1])");
        
        String[] palabras = {"hola", "mundo"};
        // TODO: intercambiar(palabras, 0, 1)
        System.out.println("Palabras: " + Arrays.toString(palabras) + " (esperado: [mundo, hola])");
        
        // Prueba de máximo
        Integer a = 10, b = 20;
        // TODO: Integer max = Utils.maximo(a, b, Integer::compareTo)
        // System.out.println("Máximo: " + max + " (esperado: 20)");
        
        String s1 = "abc", s2 = "xyz";
        // TODO: probar máximo con strings
    }
}
