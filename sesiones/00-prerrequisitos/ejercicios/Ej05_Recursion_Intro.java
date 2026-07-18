/**
 * Introducción a Recursión: Factorial y MCD (⭐)
 * 
 * Implementá dos métodos recursivos:
 * 
 * 1. factorial(n): calcula n! recursivamente (n * factorial(n-1))
 * 2. mcd(a, b): Máximo Común Divisor por el algoritmo de Euclides recursivo
 * 
 * Además, implementá la versión tail recursion de factorial.
 */
public class Ej05_Recursion_Intro {
    // TODO: factorial recursivo normal
    // TODO: factorial tail recursion (con acumulador)
    // TODO: mcd por Euclides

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
        System.out.println("mcd(17, 5) = " + mcd(17, 5) + " (esperado: 1)"); // primos
        
        // CASO BORDE: números negativos (opcional: manejarlo)
        // System.out.println("mcd(-48, 18) = " + mcd(-48, 18) + " (esperado: 6)");
    }
}
