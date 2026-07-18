/**
 * Ej12: Análisis de complejidad (⭐⭐) — SOLUCIÓN
 *
 * Respuestas COMPLETAS a cada pregunta.
 * Estudiá estas justificaciones porque son
 * preguntas típicas de examen oral.
 */

public class Ej12_Complejidades {

    /**
     * Pregunta 1:
     * ¿Cuál es la complejidad de insertar en un heap de n elementos?
     *
     * RESPUESTA: O(log n)
     *
     * ¿Por qué?
     *   Al insertar, ponemos el nuevo elemento al final del arreglo (O(1))
     *   y hacemos sift-up (también llamado bubble-up, swim, o heapify-up).
     *   Sift-up compara el elemento con su padre y lo intercambia si es
     *   necesario, subiendo un nivel en cada iteración.
     *   La altura máxima del heap es log₂ n, por lo que el sift-up
     *   hace a lo sumo O(log n) intercambios. Total: O(1) + O(log n) = O(log n).
     *
     *   En el mejor caso (el elemento ya está en su lugar), el while
     *   de sift-up nunca se ejecuta: O(1). Pero la cota superior es O(log n).
     */

    /**
     * Pregunta 2:
     * ¿Cuál es la complejidad de extraer el mínimo en un heap de n elementos?
     *
     * RESPUESTA: O(log n)
     *
     * ¿Por qué?
     *   Extraer el mínimo (raíz) requiere:
     *   1. Guardar la raíz: O(1)
     *   2. Mover el último elemento a la raíz: O(1)
     *   3. Reducir el tamaño: O(1)
     *   4. Sift-down desde la raíz: O(log n)
     *
     *   Sift-down recorre el heap desde la raíz hasta una hoja,
     *   intercambiando con el menor hijo en cada nivel. En el peor caso,
     *   recorre toda la altura del árbol: O(log n).
     *
     *   Total: O(log n).
     */

    /**
     * Pregunta 3:
     * ¿Cuál es la complejidad de construir un heap (build-heap) desde
     * un arreglo desordenado de n elementos? ¿Por qué NO es O(n log n)?
     *
     * RESPUESTA: O(n)
     *
     * ¿Por qué NO es O(n log n)?
     *   Porque NO todos los sift-down cuestan O(log n).
     *
     *   Build-heap llama a sift-down desde el último nodo interno (n/2-1)
     *   hasta la raíz. El sift-down de cada nodo cuesta proporcional a la
     *   ALTURA de ese nodo, NO a la altura total del árbol.
     *
     *   Demostración matemática:
     *     - Un árbol casi completo de altura h tiene:
     *       - 1 nodo en nivel 0 (raíz) que hace sift-down de altura h
     *       - 2 nodos en nivel 1 que hacen sift-down de altura h-1
     *       - 4 nodos en nivel 2 que hacen sift-down de altura h-2
     *       - ...
     *       - 2^k nodos en nivel k que hacen sift-down de altura h-k
     *
     *     Trabajo total = Σ 2^k × (h - k)  para k = 0 hasta h-1
     *
     *     Sea j = h - k:
     *     Trabajo total = Σ 2^{h-j} × j  para j = 1 hasta h
     *                   = 2^h × Σ j/2^j  para j = 1 hasta h
     *
     *     Σ j/2^j converge a 2 (serie conocida: 1/2 + 2/4 + 3/8 + ... = 2)
     *     2^h ≈ n (la cantidad de nodos en un árbol casi completo)
     *
     *     Entonces: Trabajo total ≈ n × 2 = O(n)
     *
     *   En lenguaje humano: la mayoría de los nodos están cerca de las hojas
     *   y hacen sift-down muy corto. Los que están cerca de la raíz son pocos,
     *   aunque hacen sift-down largo. El balance da O(n).
     *
     *   Si en cambio usáramos insert() uno por uno, cada insert cuesta
     *   O(log n), y hacerlo n veces da O(n log n).
     */

    /**
     * Pregunta 4:
     * ¿Cuál es la complejidad de heap sort en el mejor, promedio y peor caso?
     * ¿Cuánta memoria extra usa?
     *
     * RESPUESTA:
     *   - Mejor caso: O(n log n)
     *   - Caso promedio: O(n log n)
     *   - Peor caso: O(n log n)
     *   - Memoria extra: O(1) (in-place)
     *
     *   A diferencia de Quick Sort (que puede degradar a O(n²) con malos pivotes)
     *   y Merge Sort (que usa O(n) memoria extra), Heap Sort tiene garantía
     *   matemática de O(n log n) en TODOS los casos y es in-place.
     *
     *   Sin embargo, en la práctica suele ser más lento que Quick Sort
     *   debido a la mala localidad de caché (los accesos al arreglo saltan
     *   entre índices lejanos durante sift-down).
     */

    /**
     * Pregunta 5:
     * ¿Cuál es la complejidad de eliminar un elemento arbitrario
     * (no la raíz) de un heap?
     *
     * RESPUESTA: O(n) si no tenemos su posición; O(log n) si la conocemos.
     *
     *   Para eliminar un elemento arbitrario sin conocer su posición:
     *   1. Buscar el elemento en el arreglo: O(n) (el heap no tiene búsqueda)
     *   2. Reemplazarlo por el último elemento: O(1)
     *   3. Hacer sift-up o sift-down según corresponda: O(log n)
     *   Total: O(n)
     *
     *   Si conocemos la posición (como en decrease-key con arreglo de índices),
     *   podemos eliminar en O(log n).
     */

    /**
     * Pregunta 6:
     * ¿Cuál es la complejidad de "disminuir clave" (decrease-key)
     * si ya conocés la posición del elemento en el heap?
     *
     * RESPUESTA: O(log n)
     *
     *   Si tenemos un mapeo id → posición (arreglo posicion[]),
     *   podemos:
     *   1. Obtener la posición en O(1)
     *   2. Actualizar el valor del nodo: O(1)
     *   3. Hacer sift-up (porque el valor disminuyó y el nodo "sube"
     *      hacia la raíz en un min-heap): O(log n)
     *
     *   Sin el mapeo, primero habría que buscar el elemento (O(n)).
     *   Por eso Dijkstra necesita una implementación custom de heap
     *   con arreglo de índices, no puede usar java.util.PriorityQueue.
     */

    /**
     * Pregunta 7:
     * Encontrar los K elementos más grandes de un arreglo de n elementos
     * usando un heap de tamaño K. ¿Cuál es la complejidad?
     *
     * RESPUESTA: O(n log K)
     *
     *   - Insertar los primeros K elementos: O(K log K)
     *   - Para cada uno de los n-K elementos restantes:
     *     - Comparar con el mínimo del heap (peek): O(1)
     *     - Si es mayor, extraer min (O(log K)) e insertar (O(log K)): O(log K)
     *   - Total: O(K log K + (n-K) log K) = O(n log K)
     *
     *   ¿Y si K es aproximadamente n/2?
     *   Entonces O(n log(n/2)) = O(n log n). En ese caso, conviene más
     *   ordenar el arreglo con Quick Sort y tomar los primeros K.
     *
     *   El heap es útil cuando K es chico en comparación con n.
     */

    /**
     * Pregunta 8:
     * ¿Cuándo conviene un heap y cuándo conviene ordenar el arreglo
     * para obtener el mínimo repetidamente?
     *
     * RESPUESTA:
     *
     *   Conviene USAR HEAP cuando:
     *     - Necesitás insertar y extraer el mínimo intercaladamente
     *       (cola de prioridad dinámica)
     *     - Necesitás el mínimo en O(1) con inserciones frecuentes
     *     - Solo te importa el mínimo, no el resto del orden
     *     - Tenés un flujo de datos (no sabés todos los elementos
     *       de antemano)
     *
     *   Conviene ORDENAR el arreglo cuando:
     *     - Ya tenés todos los datos de antemano
     *     - Necesitás acceder repetidamente al mínimo y al máximo
     *       (con heap tenés uno de los dos)
     *     - Necesitás búsqueda binaria O(log n) (heap no soporta)
     *     - Necesitás recorrer en orden (heap solo da orden al extraer)
     *
     *   Ejemplo: si tenés que procesar n elementos y extraer el mínimo
     *   n veces, hacer heapify (O(n)) + n extracciones (O(n log n))
     *   da O(n log n). Ordenar con Quick Sort (O(n log n)) y después
     *   recorrer (O(n)) también da O(n log n). En ese caso, la diferencia
     *   es constante y depende de la implementación.
     *
     *   Pero si tenés que intercalar inserciones y extracciones,
     *   el heap gana por goleada: mantener un arreglo ordenado con
     *   inserciones cuesta O(n) por inserción.
     */

    public static void main(String[] args) {
        System.out.println("Ej12: Respuestas completas en los comentarios.");
        System.out.println("No hay código que ejecutar — análisis teórico.");
    }
}
