/**
 * Introducción a Recursión: Factorial y MCD (⭐)
 * 
 * Toda función recursiva necesita:
 * 1. Caso base: condición que termina la recursión
 * 2. Caso recursivo: llamada a sí misma acercándose al caso base
 * 
 * Factorial:
 *   n! = n * (n-1) * (n-2) * ... * 1
 *   0! = 1 (por definición)
 *   
 * MCD de Euclides:
 *   mcd(a, b) = mcd(b, a % b)
 *   mcd(a, 0) = a
 * 
 * Tail recursion: la llamada recursiva es la ÚLTIMA operación.
 * Java NO optimiza tail recursion, pero es buena práctica reconocerla.
 */
public class Ej05_Recursion_Intro {
    // Factorial recursivo NORMAL
    // Después de la llamada recursiva, tiene que MULTIPLICAR
    // O(n) tiempo, O(n) espacio en el stack
    public static int factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo");
        if (n == 0 || n == 1) return 1;  // caso base
        return n * factorial(n - 1);      // caso recursivo
    }
    
    // Factorial TAIL RECURSION
    // El acumulador lleva el resultado parcial
    // La llamada recursiva es lo último que se ejecuta
    public static int factorialTail(int n, int acum) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo");
        if (n == 0) return acum;          // caso base: devolver acumulado
        return factorialTail(n - 1, n * acum);  // tail recursion
    }
    
    // MCD por Euclides (ya es tail recursion!)
    // mcd(48, 18):
    //   mcd(18, 48%18=12) → mcd(12, 18%12=6) → mcd(6, 12%6=0) → 6
    public static int mcd(int a, int b) {
        a = Math.abs(a);  // manejar negativos
        b = Math.abs(b);
        if (b == 0) return a;  // caso base
        return mcd(b, a % b);  // caso recursivo
    }

    public static void main(String[] args) {
        // factorial
        System.out.println("factorial(5) = " + factorial(5) + " (esperado: 120)");
        System.out.println("factorial(0) = " + factorial(0) + " (esperado: 1)");
        System.out.println("factorial(1) = " + factorial(1) + " (esperado: 1)");
        
        // factorial tail
        System.out.println("factorialTail(5) = " + factorialTail(5, 1) + " (esperado: 120)");
        
        // MCD
        System.out.println("mcd(48, 18) = " + mcd(48, 18) + " (esperado: 6)");
        System.out.println("mcd(100, 10) = " + mcd(100, 10) + " (esperado: 10)");
        System.out.println("mcd(17, 5) = " + mcd(17, 5) + " (esperado: 1)");
        
        // Primos entre sí → MCD = 1
        System.out.println("mcd(17, 5) = " + mcd(17, 5) + " (esperado: 1)");
        
        // CASO BORDE: números negativos
        System.out.println("mcd(-48, 18) = " + mcd(-48, 18) + " (esperado: 6)");
    }
}
