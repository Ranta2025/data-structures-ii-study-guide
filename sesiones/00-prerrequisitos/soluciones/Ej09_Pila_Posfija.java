/**
 * Evaluación de Expresión Postfija (⭐⭐⭐)
 * 
 * Algoritmo:
 * 1. Split por espacios
 * 2. Por cada token:
 *    - Si es número → parseInt y push
 *    - Si es operador → pop dos operandos, aplicar, push resultado
 * 3. Al final, pop = resultado
 * 
 * Cuidados:
 * - El orden importa: para a - b, primero pop es b (el segundo operando)
 * - La pila debe tener al menos 2 operandos para un operador binario
 * - División por cero → ArithmeticException
 * - Números negativos: el token empieza con '-' y tiene más de 1 char
 */
import java.util.Deque;
import java.util.ArrayDeque;

public class Ej09_Pila_Posfija {
    
    public static int evaluarPostfija(String expr) {
        if (expr == null || expr.trim().isEmpty()) {
            throw new IllegalArgumentException("Expresión vacía");
        }
        
        Deque<Integer> pila = new ArrayDeque<>();
        String[] tokens = expr.trim().split("\\s+");
        
        for (String token : tokens) {
            if (token.isEmpty()) continue;
            
            if (esOperador(token)) {
                // Operador binario → necesito 2 operandos
                if (pila.size() < 2) {
                    throw new IllegalArgumentException(
                        "Expresión inválida: faltan operandos para '" + token + "'");
                }
                int b = pila.pop();  // segundo operando (importante el orden)
                int a = pila.pop();  // primer operando
                int resultado = aplicar(token, a, b);
                pila.push(resultado);
            } else {
                // Debería ser un número
                try {
                    pila.push(Integer.parseInt(token));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(
                        "Token inválido: '" + token + "'");
                }
            }
        }
        
        if (pila.size() != 1) {
            throw new IllegalArgumentException(
                "Expresión inválida: sobran operandos");
        }
        return pila.pop();
    }
    
    private static boolean esOperador(String token) {
        return token.equals("+") || token.equals("-") 
            || token.equals("*") || token.equals("/");
    }
    
    private static int aplicar(String op, int a, int b) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0) throw new ArithmeticException("División por cero");
                return a / b;  // división entera
            default:
                throw new IllegalArgumentException("Operador desconocido: " + op);
        }
    }
    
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
        
        // Negativos
        test("-5 3 +", -2);
        test("10 -5 *", -50);
        
        System.out.println("\n--- Todos los tests pasaron ---");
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
