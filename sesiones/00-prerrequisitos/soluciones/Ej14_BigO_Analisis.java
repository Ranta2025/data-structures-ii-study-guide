/**
 * Análisis de Complejidad Big-O (⭐⭐⭐)
 * 
 * Análisis completo de los 15 fragmentos.
 * Correlo con diferentes valores de n para verificar empíricamente.
 */
import java.util.Arrays;

public class Ej14_BigO_Analisis {
    
    // Fragmento 1: O(n)
    // Un solo bucle que itera n veces
    static int fragmento1(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            suma += i;
        }
        return suma;
    }
    
    // Fragmento 2: O(n²)
    // Dos bucles anidados, ambos hasta n: n * n = n²
    static int fragmento2(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                suma += i + j;
            }
        }
        return suma;
    }
    
    // Fragmento 3: O(n²)
    // El bucle interno va hasta i: 0 + 1 + 2 + ... + (n-1) = n(n-1)/2 = O(n²)
    static int fragmento3(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                suma += j;
            }
        }
        return suma;
    }
    
    // Fragmento 4: O(log n)
    // i se duplica: 1, 2, 4, 8, 16... hasta llegar a n → log₂(n) iteraciones
    static int fragmento4(int n) {
        int suma = 0;
        for (int i = 1; i < n; i *= 2) {
            suma += i;
        }
        return suma;
    }
    
    // Fragmento 5: O(n log n)
    // Externo: n iteraciones. Interno: log n iteraciones (j *= 2)
    // Total: n * log n
    static int fragmento5(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j *= 2) {
                suma++;
            }
        }
        return suma;
    }
    
    // Fragmento 6: O(n² log n)
    // Tres bucles: n * n * log n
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
    
    // Fragmento 7: O(n²)
    // Externo: n. Medio: de i a n (promedio n/2). Interno: 100 (constante)
    // n * (n/2) * 100 = 50n² → O(n²)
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
    
    // Fragmento 8: O(n)
    // i = 1, 2, 4, 8, ... < n (log n iteraciones)
    // Interno: 1 + 2 + 4 + 8 + ... + n/2 ≈ n (suma de serie geométrica < 2n)
    // Total: O(n)
    static int fragmento8(int n) {
        int suma = 0;
        for (int i = 1; i < n; i *= 2) {
            for (int j = 0; j < i; j++) {
                suma++;
            }
        }
        return suma;
    }
    
    // Fragmento 9: O(n²)
    // El bucle del medio tiene j < n (porque j < i*i PERO también j < n)
    // Para i desde 0 hasta ~√n, j va hasta i² (que es < n)
    // Para i > √n, j va hasta n (cortado por j < n)
    // En total: O(n²) porque el cuadrado del bucle interno domina
    static int fragmento9(int n) {
        int suma = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < i * i && j < n; j++) {
                suma++;
            }
        }
        return suma;
    }
    
    // Fragmento 10: O(n log n)
    // Primer bucle: O(n). Arrays.sort(): O(n log n) (TimSort/DualPivotQuickSort)
    // Total: O(n) + O(n log n) = O(n log n) (la dominante)
    static int fragmento10(int[] a, int[] b) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            a[i] += b[i];
        }
        Arrays.sort(a);
        return a[0];
    }
    
    // Fragmento 11: O(2ⁿ)
    // T(n) = 2*T(n-1) + O(1)
    // Cada nivel duplica: 1 + 2 + 4 + 8 + ... + 2ⁿ = 2ⁿ⁺¹ - 1 = O(2ⁿ)
    // Es como un árbol binario de altura n → 2ⁿ hojas
    static int fragmento11(int n) {
        if (n <= 1) return n;
        return fragmento11(n - 1) + fragmento11(n - 1);
    }
    
    // Fragmento 12: O(2ⁿ)
    // Fibonacci recursivo: T(n) = T(n-1) + T(n-2) + O(1)
    // No se puede aplicar método maestro (no es de la forma a·T(n/b))
    // Árbol de recursión: profundidad n, factor de ramificación ~2 → O(2ⁿ)
    static int fragmento12(int n) {
        if (n <= 1) return 1;
        return fragmento12(n - 1) + fragmento12(n - 2);
    }
    
    // Fragmento 13: O(n)
    // T(n) = T(n-1) + O(1)
    // Es lineal: n llamadas, cada una O(1)
    static int fragmento13(int n) {
        if (n <= 1) return n;
        return fragmento13(n - 1);
    }
    
    // Fragmento 14: O(n log n)
    // T(n) = 2·T(n/2) + O(n)
    // Método maestro: a=2, b=2, log_b(a)=1, f(n)=O(n) → Caso 2 → O(n log n)
    // Es como Merge Sort: divide en 2, combina en O(n)
    static int fragmento14(int[] arr, int lo, int hi) {
        if (lo >= hi) return arr[lo];
        int mid = lo + (hi - lo) / 2;
        int izq = fragmento14(arr, lo, mid);
        int der = fragmento14(arr, mid + 1, hi);
        int suma = 0;
        for (int i = lo; i <= hi; i++) suma += arr[i];
        return izq + der + suma;
    }
    
    // Fragmento 15: O(2ⁿ)
    // T(n) = Σᵢ₌₀ⁿ⁻¹ T(i) + O(n)
    // Expandí: T(n) = T(n-1) + T(n-2) + ... + T(0) + O(n)
    // T(n-1) = T(n-2) + T(n-3) + ... + T(0) + O(n-1)
    // Restando: T(n) - T(n-1) = T(n-1) + O(1) → T(n) = 2·T(n-1) + O(1)
    // Esto es O(2ⁿ) — reclasifica como fragmento 11.
    static int fragmento15(int n) {
        if (n <= 1) return n;
        int suma = 0;
        for (int i = 0; i < n; i++) {
            suma += fragmento15(i);
        }
        return suma;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Análisis Teórico ===");
        System.out.println("Fragmento 1:  O(n)      — un bucle hasta n");
        System.out.println("Fragmento 2:  O(n²)     — doble bucle hasta n");
        System.out.println("Fragmento 3:  O(n²)     — sumatoria 1..n = n(n+1)/2");
        System.out.println("Fragmento 4:  O(log n)  — i *= 2 hasta n");
        System.out.println("Fragmento 5:  O(n log n)— n * log n");
        System.out.println("Fragmento 6:  O(n² log n)— n * n * log n");
        System.out.println("Fragmento 7:  O(n²)     — (n*n/2)*100 constante");
        System.out.println("Fragmento 8:  O(n)      — suma geométrica 1+2+4+...+n/2 < 2n");
        System.out.println("Fragmento 9:  O(n²)     — j < n corta el i²");
        System.out.println("Fragmento 10: O(n log n)— bucle O(n) + sort O(n log n)");
        System.out.println("Fragmento 11: O(2ⁿ)     — T(n) = 2·T(n-1)");
        System.out.println("Fragmento 12: O(2ⁿ)     — Fibonacci recursivo ingenuo");
        System.out.println("Fragmento 13: O(n)      — T(n) = T(n-1)");
        System.out.println("Fragmento 14: O(n log n)— T(n) = 2·T(n/2) + O(n) → Merge Sort-like");
        System.out.println("Fragmento 15: O(2ⁿ)     — T(n) = ΣT(i) → T(n) = 2·T(n-1)");
        
        System.out.println("\n=== Verificación Empírica ===");
        System.out.println("Corré con n: 10, 100, 1000, 10000 y verificá que los tiempos");
        System.out.println("crezcan según tu análisis:");
        System.out.println("  O(n)     → al doble de n, el doble de tiempo");
        System.out.println("  O(n²)    → al doble de n, ~4x tiempo");
        System.out.println("  O(log n) → casi no varía con n");
        System.out.println("  O(n log n)→ al doble de n, un poco más del doble");
        
        int[] tamanos = {100, 1000, 10000, 100000};
        for (int n : tamanos) {
            if (n > 100_000) continue;
            
            long t1 = System.nanoTime();
            int r1 = fragmento1(n);
            long t2 = System.nanoTime();
            
            long t5 = System.nanoTime();
            int r5 = fragmento4(n);  // O(log n)
            long t6 = System.nanoTime();
            
            System.out.printf("n=%6d | f1(O(n))=%8d μs | f4(O(log n))=%4d μs%n",
                n, (t2 - t1) / 1000, (t6 - t5) / 1000);
        }
    }
}
