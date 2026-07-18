/**
 * Torres de Hanoi con Contador (⭐⭐⭐)
 * 
 * Las Torres de Hanoi: mover n discos de la torre 'origen' a la 'destino'
 * usando 'auxiliar' como apoyo.
 * 
 * Estrategia recursiva:
 * 1. Mover n-1 discos de origen a auxiliar (usando destino como apoyo)
 * 2. Mover el disco n de origen a destino
 * 3. Mover n-1 discos de auxiliar a destino (usando origen como apoyo)
 * 
 * Total de movimientos: 2ⁿ - 1
 * 
 * ¿Por qué 2ⁿ - 1?
 *   T(1) = 1
 *   T(n) = 2*T(n-1) + 1
 *   Resolviendo: T(n) = 2ⁿ - 1
 */
public class Ej07_Recursion_Hanoi {
    static int contadorMovimientos = 0;
    
    // Versión que imprime cada movimiento
    // O(2ⁿ) tiempo — inevitable, hay que hacer 2ⁿ-1 movimientos
    public static void hanoi(int n, char origen, char destino, char auxiliar) {
        if (n == 0) return;  // caso base sin discos
        if (n == 1) {
            // Caso base: mover un solo disco
            System.out.println("Mover disco 1 de " + origen + " a " + destino);
            contadorMovimientos++;
        } else {
            // 1. Mover n-1 discos de origen a auxiliar
            hanoi(n - 1, origen, auxiliar, destino);
            // 2. Mover el disco más grande
            System.out.println("Mover disco " + n + " de " + origen + " a " + destino);
            contadorMovimientos++;
            // 3. Mover n-1 discos de auxiliar a destino
            hanoi(n - 1, auxiliar, destino, origen);
        }
    }
    
    // Versión que SOLO cuenta movimientos sin imprimirlos
    // Esto es simplemente 2ⁿ - 1 (forma cerrada)
    public static long contarMovimientos(int n) {
        return (1L << n) - 1;  // 2ⁿ - 1 con shift (más rápido que Math.pow)
    }
    
    public static void main(String[] args) {
        System.out.println("=== Torres de Hanoi: 3 discos ===");
        contadorMovimientos = 0;
        hanoi(3, 'A', 'C', 'B');
        System.out.println("Total movimientos: " + contadorMovimientos + " (esperado: 7)");
        System.out.println("Fórmula 2³-1 = " + contarMovimientos(3) + "\n");
        
        System.out.println("=== Torres de Hanoi: 4 discos ===");
        contadorMovimientos = 0;
        hanoi(4, 'A', 'C', 'B');
        System.out.println("Total movimientos: " + contadorMovimientos + " (esperado: 15)");
        System.out.println("Fórmula 2⁴-1 = " + contarMovimientos(4) + "\n");
        
        System.out.println("=== Verificación para n=1 a 10 ===");
        for (int n = 1; n <= 10; n++) {
            contadorMovimientos = 0;
            hanoi(n, 'A', 'C', 'B');
            System.out.printf("n=%d: contador=%d, fórmula=%d, %s%n",
                n, contadorMovimientos, contarMovimientos(n),
                contadorMovimientos == contarMovimientos(n) ? "✓" : "✗");
        }
    }
}
