/**
 * Evaluación de Expresión Postfija (⭐⭐⭐)
 * 
 * Implementá un método que evalúe una expresión en notación polaca
 * inversa (postfija) usando una pila.
 * 
 * La expresión viene como un String con tokens separados por espacios.
 * Soportá: +, -, *, / (con enteros, división truncada)
 * 
 * Algoritmo:
 * - Por cada token:
 *   - Si es número → push
 *   - Si es operador → pop dos operandos, aplicar, push resultado
 * 
 * Ejemplo: "3 4 + 5 *" → (3 + 4) * 5 = 35
 * 
 * CASOS BORDE: operandos negativos, división por cero (lanzar exception),
 *              expresiones inválidas (muy pocos operandos).
 */
import java.util.Deque;
import java.util.ArrayDeque;

public class Ej09_Pila_Posfija {
    // TODO: implementar evaluarPostfija(String expr)
    // Lanza IllegalArgumentException si la expr es inválida
    // Lanza ArithmeticException si hay división por cero
    
    public static void main(String[] args) {
        // Pruebas básicas
        test("3 4 +", 7);
        test("3 4 + 5 *", 35);       // (3+4)*5
        test("5 1 2 + 4 * + 3 -", 14); // 5 + ((1+2)*4) - 3
        test("10 5 /", 2);
        test("10 3 -", 7);
        test("4 2 *", 8);
        
        // Un solo número
        test("42", 42);
        
        // Negativos (si el token empieza con - y tiene más de 1 char, es negativo)
        test("-5 3 +", -2);
        
        System.out.println("\n--- Todos los tests pasaron (si no hay errores arriba) ---");
    }
    
    static void test(String expr, int esperado) {
        try {
            int resultado = evaluarPostfija(expr);
            System.out.printf("'%s' = %d (esperado: %d) %s%n",
                expr, resultado, esperado,
                resultado == esperado ? "✓" : "✗");
        } catch (Exception e) {
            System.out.printf("'%s' → ERROR: %s (esperado: %d)%n", expr, e.getMessage(), esperado);
        }
    }
}
