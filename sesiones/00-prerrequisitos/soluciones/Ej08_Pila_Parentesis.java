/**
 * Paréntesis Balanceados con Pila (⭐⭐)
 * 
 * El algoritmo es simple:
 * - Si es apertura '({[<' → push a la pila
 * - Si es cierre ')}]>' → 
 *   * Si la pila está vacía → error (no hay con quién cerrar)
 *   * Si el tope NO coincide con el cierre → error (cruce: "([)]")
 *   * Si coincide → pop
 * - Al final, la pila debe quedar vacía (todo se cerró)
 * 
 * Usamos Map para asociar cada cierre con su apertura correspondiente.
 * Esto hace que el código sea fácil de extender a más tipos de paréntesis.
 */
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Map;

public class Ej08_Pila_Parentesis {
    // Mapa de cierre → apertura
    // Esto es más limpio que un switch gigante
    private static final Map<Character, Character> PARES = Map.of(
        ')', '(',
        ']', '[',
        '}', '{',
        '>', '<'
    );
    
    private static final String APERTURAS = "([{<";
    private static final String CIERRES = ")]}>";
    
    public static boolean estanBalanceados(String expr) {
        if (expr == null) return true;  // null → vacío → balanceado
        
        Deque<Character> pila = new ArrayDeque<>();
        
        for (char c : expr.toCharArray()) {
            if (APERTURAS.indexOf(c) >= 0) {
                // Es apertura → push
                pila.push(c);
            } else if (CIERRES.indexOf(c) >= 0) {
                // Es cierre → verificar
                if (pila.isEmpty()) return false;       // no hay apertura
                if (pila.pop() != PARES.get(c)) return false;  // no coincide
            }
            // Si no es ni apertura ni cierre, lo ignoramos
        }
        
        return pila.isEmpty();  // todo bien si no quedaron aperturas sin cerrar
    }
    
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
