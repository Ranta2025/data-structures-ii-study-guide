/**
 * Ej01: Función hash para strings (⭐) — SOLUCIÓN
 *
 * Implementación del hashCode de Java para strings.
 * hash = s[0]*31^(n-1) + s[1]*31^(n-2) + ... + s[n-1]
 *
 * Operaciones:
 *   - hashString: O(n)
 *   - hashMod: O(n)
 */
public class Ej01_FuncionHash {

    public static int hashString(String s) {
        int hash = 0;
        for (int i = 0; i < s.length(); i++) {
            hash = 31 * hash + s.charAt(i);
        }
        return hash;
    }

    public static int hashMod(String s, int tamaño) {
        int hash = hashString(s);
        return Math.floorMod(hash, tamaño);
    }

    public static void main(String[] args) {
        // String vacío
        assert hashString("") == 0 : "String vacío debería dar 0";
        assert hashMod("", 10) == 0;

        // Comparar con hashCode() de Java
        String h = "hello";
        assert hashString(h) == h.hashCode() : "Debe coincidir con Java";

        // Strings iguales → mismo hash
        assert hashString("abc") == hashString("abc");

        // Strings diferentes → (probablemente) hash diferente
        assert hashString("abc") != hashString("xyz") : "Casi siempre diferentes";

        // hashMod con distintos tamaños
        assert hashMod("hello", 10) >= 0 && hashMod("hello", 10) < 10;
        assert hashMod("hello", 1) == 0;

        // Strings largos
        String largo = "a".repeat(1000);
        int hLargo = hashString(largo);
        System.out.println("Hash de string de 1000 chars: " + hLargo);

        // Caracteres especiales
        assert hashString("ñ") != 0;
        assert hashString("   ") != 0;

        System.out.println("Ej01: Función hash SOLUCIÓN OK");
    }
}
