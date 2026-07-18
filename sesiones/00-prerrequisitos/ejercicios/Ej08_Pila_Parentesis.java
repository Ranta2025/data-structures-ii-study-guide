/**
 * Paréntesis Balanceados con Pila (⭐⭐)
 * 
 * Implementá un método que verifique si una expresión tiene los
 * paréntesis, corchetes y llaves balanceados.
 * 
 * Soportá: ( ) [ ] { } < >
 * También verificá que no se cierre un tipo con otro:
 *   "([)]" → false  (se abre (, se abre [, se cierra ), se cierra ])
 *   "([])" → true
 * 
 * Usá Deque<Character> como pila (ArrayDeque).
 */
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Map;

public class Ej08_Pila_Parentesis {
    // TODO: implementar estanBalanceados(String expr)
    
    public static void main(String[] args) {
        // Pruebas
        test("()", true);
        test("()[]{}", true);
        test("([])", true);
        test("([{}])", true);
        test("<{([()])}>", true);
        
        test("(", false);
        test(")", false);
        test("([)]", false);  // clásico: cruzado
        test("({[})", false);
        test("((()))", true);
        test("((())", false);
        test("", true);       // caso borde: vacío
        
        // Con texto
        test("(a + b) * (c - d)", true);
        test("(a + b] * c", false);
    }
    
    static void test(String expr, boolean esperado) {
        boolean resultado = estanBalanceados(expr);
        System.out.printf("'%s' → %b (esperado: %b) %s%n",
            expr, resultado, esperado,
            resultado == esperado ? "✓" : "✗");
    }
}
