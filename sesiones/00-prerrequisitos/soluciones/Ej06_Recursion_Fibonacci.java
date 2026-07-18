/**
 * Fibonacci: Recursión vs Memoización vs Iterativo (⭐⭐)
 * 
 * Fibonacci recursivo simple: O(2ⁿ) — cada llamada genera 2 llamadas
 * Fibonacci con memoización: O(n) — guardamos resultados para no recalcular
 * Fibonacci iterativo: O(n) — sin overhead de recursión
 * 
 * La diferencia es DRAMÁTICA:
 * - fib(50) recursivo: ~2^50 operaciones → no termina en la vida del universo
 * - fib(50) memo/iter: ~50 operaciones → instantáneo
 * 
 * Moraleja: la recursión ingenua es peligrosa. Siempre pensá si
 * estás recalculando lo mismo.
 */
public class Ej06_Recursion_Fibonacci {
    // Versión recursiva INGENUA — O(2ⁿ)
    // Cada llamada genera 2 llamadas, que generan 2 cada una...
    // Árbol binario de profundidad n → 2ⁿ nodos
    public static long fibRecursivo(int n) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo");
        if (n <= 1) return n;
        return fibRecursivo(n - 1) + fibRecursivo(n - 2);
    }
    
    // Versión con MEMOIZACIÓN — O(n)
    // Guardamos resultados en un arreglo memo[]
    // Cuando necesitamos fib(k), si ya lo calculamos, lo devolvemos
    // Si no, lo calculamos, lo guardamos, y lo devolvemos
    public static long fibMemo(int n, long[] memo) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo");
        if (n <= 1) return n;
        if (memo[n] != 0) return memo[n];  // ya calculado → devolver
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }
    
    // Versión ITERATIVA — O(n), O(1) espacio
    // Simplemente vamos sumando los dos anteriores
    public static long fibIterativo(int n) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo");
        if (n <= 1) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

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
        
        // Comparación de tiempos
        System.out.println("\n--- Comparación de tiempos ---");
        int[] grandes = {10, 20, 30, 40, 50};
        
        for (int n : grandes) {
            // Medir recursivo (SOLO hasta 30, más explota)
            long t1 = System.nanoTime();
            long r1 = n <= 30 ? fibRecursivo(n) : -1;
            long t2 = System.nanoTime();
            
            // Medir memo
            long t3 = System.nanoTime();
            long r2 = fibMemo(n, new long[n + 1]);
            long t4 = System.nanoTime();
            
            // Medir iterativo
            long t5 = System.nanoTime();
            long r3 = fibIterativo(n);
            long t6 = System.nanoTime();
            
            String recStr = (n <= 30) ? String.valueOf((t2 - t1) / 1000) : "N/A";
            System.out.printf("n=%d: recursivo=%s μs | memo=%d μs | iter=%d μs%n",
                n, recStr, (t4 - t3) / 1000, (t6 - t5) / 1000);
        }
        // ¿Viste la diferencia? Para n=50 el recursivo ni siquiera lo corremos.
        // El memo e iterativo son instantáneos. 
        // La memoización convierte O(2ⁿ) en O(n). Es un antes y un después.
    }
}
