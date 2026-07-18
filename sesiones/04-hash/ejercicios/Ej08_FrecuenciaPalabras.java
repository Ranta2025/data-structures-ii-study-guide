/**
 * Ej08: Contar frecuencia de palabras en un texto (⭐⭐⭐⭐)
 *
 * Usando HashMap (el de Java o tu implementación), contá la frecuencia
 * de cada palabra en un texto. Ignorar mayúsculas/minúsculas y puntuación.
 *
 * Métodos a implementar:
 *   - Map<String, Integer> contarFrecuencias(String texto): devuelve mapa
 *     con palabra → cantidad de apariciones
 *   - void imprimirFrecuencias(Map<String, Integer> freq): imprime
 *     ordenado por frecuencia descendente
 *
 * Pistas:
 *   - Usá texto.toLowerCase().replaceAll("[^a-záéíóúñ ]", "") para limpiar
 *   - Split por "\\s+" para obtener palabras
 *   - Usá map.getOrDefault(palabra, 0) + 1
 *   - Para ordenar, convertí a lista de entradas y usá sort por valor
 *
 * CASOS BORDE:
 *   - Texto vacío
 *   - Texto con solo signos de puntuación
 *   - Texto con una sola palabra
 *   - Texto con mayúsculas y minúsculas mezcladas
 */
public class Ej08_FrecuenciaPalabras {

    public static java.util.Map<String, Integer> contarFrecuencias(String texto) {
        // TODO
        return new java.util.HashMap<>();
    }

    public static void imprimirFrecuencias(java.util.Map<String, Integer> freq) {
        // TODO: ordenar por frecuencia descendente e imprimir
    }

    // ─── main con pruebas inline ──────────────────────────────────────────

    public static void main(String[] args) {
        // TODO: probar con textos de ejemplo
        String texto = "El gato caza al ratón. El ratón huye del gato. El perro mira al gato.";
        System.out.println("Ej08: Frecuencia de palabras");
    }
}
