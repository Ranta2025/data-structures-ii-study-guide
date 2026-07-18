/**
 * Fibonacci: Recursión vs Memoización vs Iterativo (⭐⭐)
 * 
 * Implementá TRES versiones de Fibonacci y comparalas:
 * 
 * 1. fibRecursivo(n): recursivo simple → O(2ⁿ)
 * 2. fibMemo(n, memo[]): recursivo con memoización → O(n)
 * 3. fibIterativo(n): iterativo con dos variables → O(n)
 * 
 * Cada método debe devolver long para soportar números grandes.
 * Probá con n = 10, 20, 30, 40, 50 y medí tiempos con System.nanoTime().
 * 
 * IMPORTANTE: para n=50 NO intentes el recursivo simple, no termina nunca.
 */
public class Ej06_Recursion_Fibonacci {
    // TODO: fibRecursivo
    // TODO: fibMemo (usar long[] como caché)
    // TODO: fibIterativo

    public static void main(String[] args) {
        // Pruebas de corrección
        int[] pruebas = {0, 1, 2, 5, 10, 20};
        for (int n : pruebas) {
            long r1 = fibRecursivo(n);
            long r2 = fibMemo(n, new long[n + 1]);
            long r3 = fibIterativo(n);
            System.out.printf("fib(%d) = %d / %d / %d (esperado: %d)%n",
                n, r1, r2, r3, fibIterativo(n));
        }
        
        // Comparación de tiempos (NO ejecutar fibRecursivo para n > 30)
        System.out.println("\n--- Comparación de tiempos ---");
        int[] grandes = {10, 20, 30};  // no pongas 40/50 para recursivo
        
        for (int n : grandes) {
            // Medir recursivo
            long t1 = System.nanoTime();
            // long r1 = fibRecursivo(n);  // ¡CUIDADO con n grande!
            long t2 = System.nanoTime();
            
            // Medir memo
            long t3 = System.nanoTime();
            long r2 = fibMemo(n, new long[n + 1]);
            long t4 = System.nanoTime();
            
            // Medir iterativo
            long t5 = System.nanoTime();
            long r3 = fibIterativo(n);
            long t6 = System.nanoTime();
            
            System.out.printf("n=%d: recursivo=%d μs | memo=%d μs | iter=%d μs%n",
                n, (t2 - t1) / 1000, (t4 - t3) / 1000, (t6 - t5) / 1000);
        }
    }
}
