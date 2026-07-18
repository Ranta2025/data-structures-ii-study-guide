/**
 * Torres de Hanoi con Contador (⭐⭐⭐)
 * 
 * Implementá el algoritmo recursivo de las Torres de Hanoi.
 * Agregá un contador de movimientos que se incremente en cada
 * movimiento de disco.
 * 
 * Además, implementá una versión que DEVUELVA el número de
 * movimientos necesarios para n discos sin simularlos:
 *   movimientos(n) = 2ⁿ - 1
 * 
 * Verificá que el contador coincida con la fórmula.
 */
public class Ej07_Recursion_Hanoi {
    static int contadorMovimientos = 0;
    
    // TODO: implementar hanoi(n, origen, destino, auxiliar)
    // que imprima cada movimiento e incremente el contador
    
    // TODO: implementar contarMovimientos(n) que devuelva 2ⁿ - 1
    
    public static void main(String[] args) {
        System.out.println("=== Torres de Hanoi: 3 discos ===");
        contadorMovimientos = 0;
        // hanoi(3, 'A', 'C', 'B');
        System.out.println("Total movimientos: " + contadorMovimientos + " (esperado: 7)");
        System.out.println("Fórmula 2³-1 = " + contarMovimientos(3) + "\n");
        
        System.out.println("=== Torres de Hanoi: 4 discos ===");
        contadorMovimientos = 0;
        // hanoi(4, 'A', 'C', 'B');
        System.out.println("Total movimientos: " + contadorMovimientos + " (esperado: 15)");
        System.out.println("Fórmula 2⁴-1 = " + contarMovimientos(4) + "\n");
        
        System.out.println("=== Verificación para n=1 a 10 ===");
        for (int n = 1; n <= 10; n++) {
            contadorMovimientos = 0;
            // hanoi(n, 'A', 'C', 'B');
            System.out.printf("n=%d: contador=%d, fórmula=%d, %s%n",
                n, contadorMovimientos, contarMovimientos(n),
                contadorMovimientos == contarMovimientos(n) ? "✓" : "✗");
        }
    }
}
