/**
 * Ej01: Función hash para strings (⭐)
 *
 * Implementá una función hash para strings similar a la de Java:
 *   hash = s[0]*31^(n-1) + s[1]*31^(n-2) + ... + s[n-1]
 *
 * Métodos a implementar:
 *   - hashString(String s): devuelve el hashCode del string
 *   - hashMod(String s, int tamaño): devuelve un índice válido [0, tamaño-1]
 *
 * Pistas:
 *   - Usá un bucle for para recorrer el string
 *   - hash = 31 * hash + s.charAt(i)
 *   - Para hashMod, usá Math.floorMod o ((hash % tamaño) + tamaño) % tamaño
 *
 * CASOS BORDE:
 *   - String vacío ("") → hash = 0
 *   - String con un solo carácter
 *   - Strings largos (verificar que no desborda int)
 */
public class Ej01_FuncionHash {

    public static int hashString(String s) {
        // TODO
        return 0;
    }

    public static int hashMod(String s, int tamaño) {
        // TODO: devolver índice en [0, tamaño-1]
        return 0;
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // TODO: probar hashString y hashMod
        // Casos a probar:
        // - String vacío → hash = 0
        // - "hello" → comparar con "hello".hashCode()
        // - Dos strings iguales → mismo hash
        // - Dos strings diferentes (probablemente) → hash diferente
        // - hashMod con distintos tamaños
        System.out.println("Ej01: Función hash para strings");
    }
}
