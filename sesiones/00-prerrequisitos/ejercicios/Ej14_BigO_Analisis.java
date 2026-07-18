/**
 * Análisis de Complejidad Big-O (⭐⭐⭐)
 * 
 * Para cada uno de los 15 fragmentos de código, determiná:
 * 1. La complejidad temporal en notación Big-O
 * 2. Una breve explicación de por qué
 * 
 * Pista: para los que tienen System.nanoTime(), ejecutalos con
 * diferentes valores de n y verificá empíricamente tu análisis.
 * 
 * Los fragmentos 11-15 son RECURSIÓN. Usá método maestro o árbol
 * de recursión para analizarlos.
 */
import java.util.Arrays;

public class Ej14_BigO_Analisis {
    
    // Fragmento 1
    // O(?):
    static int fragmento1(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            suma += i;
        }
        return suma;
    }
    
    // Fragmento 2
    // O(?):
    static int fragmento2(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                suma += i + j;
            }
        }
        return suma;
    }
    
    // Fragmento 3
    // O(?):
    static int fragmento3(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                suma += j;
            }
        }
        return suma;
    }
    
    // Fragmento 4
    // O(?):
    static int fragmento4(int n) {
        int suma = 0;
        for (int i = 1; i < n; i *= 2) {
            suma += i;
        }
        return suma;
    }
    
    // Fragmento 5
    // O(?):
    static int fragmento5(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j *= 2) {
                suma++;
            }
        }
        return suma;
    }
    
    // Fragmento 6
    // O(?):
    static int fragmento6(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k *= 2) {
                    suma++;
                }
            }
        }
        return suma;
    }
    
    // Fragmento 7
    // O(?):
    static int fragmento7(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                for (int k = 0; k < 100; k++) {
                    suma++;
                }
            }
        }
        return suma;
    }
    
    // Fragmento 8
    // O(?):
    static int fragmento8(int n) {
        int suma = 0;
        for (int i = 1; i < n; i *= 2) {
            for (int j = 0; j < i; j++) {
                suma++;
            }
        }
        return suma;
    }
    
    // Fragmento 9
    // O(?):
    static int fragmento9(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < i * i && j < n; j++) {
                suma++;
            }
        }
        return suma;
    }
    
    // Fragmento 10
    // O(?):
    static int fragmento10(int[] a, int[] b) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            a[i] += b[i];
        }
        Arrays.sort(a);
        return a[0];
    }
    
    // Fragmento 11 — recursión
    // O(?):
    static int fragmento11(int n) {
        if (n <= 1) return n;
        return fragmento11(n - 1) + fragmento11(n - 1);
    }
    
    // Fragmento 12 — recursión
    // O(?):
    static int fragmento12(int n) {
        if (n <= 1) return 1;
        return fragmento12(n - 1) + fragmento12(n - 2);
    }
    
    // Fragmento 13 — recursión
    // O(?):
    static int fragmento13(int n) {
        if (n <= 1) return n;
        return fragmento13(n - 1);
    }
    
    // Fragmento 14 — recursión (divide y vencerás)
    // O(?):
    static int fragmento14(int[] arr, int lo, int hi) {
        if (lo >= hi) return arr[lo];
        int mid = lo + (hi - lo) / 2;
        int izq = fragmento14(arr, lo, mid);
        int der = fragmento14(arr, mid + 1, hi);
        // Simular O(n) merge
        int suma = 0;
        for (int i = lo; i <= hi; i++) suma += arr[i];
        return izq + der + suma;
    }
    
    // Fragmento 15 — recursión
    // O(?):
    static int fragmento15(int n) {
        if (n <= 1) return n;
        int suma = 0;
        for (int i = 0; i < n; i++) {
            suma += fragmento15(i);
        }
        return suma;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Análisis Teórico (completá los O(?)) ===");
        System.out.println("Fragmento 1: O(?)");
        System.out.println("Fragmento 2: O(?)");
        System.out.println("Fragmento 3: O(?)");
        System.out.println("Fragmento 4: O(?)");
        System.out.println("Fragmento 5: O(?)");
        System.out.println("Fragmento 6: O(?)");
        System.out.println("Fragmento 7: O(?)");
        System.out.println("Fragmento 8: O(?)");
        System.out.println("Fragmento 9: O(?)");
        System.out.println("Fragmento 10: O(?)");
        System.out.println("Fragmento 11: O(?)");
        System.out.println("Fragmento 12: O(?)");
        System.out.println("Fragmento 13: O(?)");
        System.out.println("Fragmento 14: O(?)");
        System.out.println("Fragmento 15: O(?)");
        
        System.out.println("\n=== Verificación Empírica (n = 10, 100, 1000, 10000) ===");
        int[] tamanos = {10, 100, 1000, 10000};
        for (int n : tamanos) {
            if (n > 30 && (/* es exponencial */ false)) {
                continue;  // skipear los que no terminan
            }
            long t1 = System.nanoTime();
            int r1 = fragmento1(n);
            long t2 = System.nanoTime();
            System.out.printf("f1(n=%d) = %d, tiempo: %d μs%n", n, r1, (t2 - t1) / 1000);
        }
        
        System.out.println("\n--- Verificá que el tiempo real coincida con tu análisis ---");
        System.out.println("Si analizaste O(n²), al duplicar n el tiempo debería ~cuadruplicarse.");
    }
}
