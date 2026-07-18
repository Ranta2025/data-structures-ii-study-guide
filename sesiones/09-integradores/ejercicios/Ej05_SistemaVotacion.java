/**
 * Ej05: Sistema de Votación (⭐⭐⭐⭐)
 *
 * Dado un conjunto de votos (String votante, String candidato):
 *
 *   (a) Detectar fraude: un votante no puede votar más de una vez (HashSet)
 *   (b) Ranking de candidatos: ordenar de más a menos votos
 *       (HashMap<String, Integer> para contar + Heap o QuickSort)
 *   (c) Determinar si hay empate en el primer lugar
 *
 * Pistas:
 *   - HashSet<String> para detectar votantes duplicados
 *   - HashMap<String, Integer> para contar votos por candidato
 *   - MinHeap de tamaño K para top K (o MaxHeap con todos y extraer)
 *   - QuickSort sobre arreglo de candidatos ordenando por votos
 *
 * CASOS BORDE:
 *   - Lista de votos vacía
 *   - Todos los votos al mismo candidato
 *   - Empate exacto entre candidatos
 *   - Votante en blanco (null o vacío)
 *   - Candidato que no recibió votos (no aparece en el HashMap)
 */
import java.util.*;

public class Ej05_SistemaVotacion {

    static class Voto {
        String votante;
        String candidato;

        Voto(String votante, String candidato) {
            this.votante = votante;
            this.candidato = candidato;
        }
    }

    private List<Voto> votos;

    public Ej05_SistemaVotacion(List<Voto> votos) {
        this.votos = votos;
    }

    // (a) Detectar fraude: devolver lista de votantes fraudulentos
    public List<String> detectarFraude() {
        // TODO: usar HashSet, marcar los que ya aparecieron
        return null;
    }

    // (b) Obtener ranking de candidatos (de más a menos votos)
    // Usando PriorityQueue
    public List<String> rankingConHeap() {
        // TODO: 1. Contar votos en HashMap
        // 2. MaxHeap con Map.Entry ordenado por valor desc
        // 3. Extraer todos y armar lista
        return null;
    }

    // (b') Ranking usando QuickSort sobre un arreglo
    public List<String> rankingConQuickSort() {
        // TODO: 1. Contar votos en HashMap
        // 2. Convertir a arreglo de Map.Entry
        // 3. QuickSort por valor descendente
        // 4. Convertir a lista de strings
        return null;
    }

    // (c) ¿Hay empate en el primer lugar?
    public boolean hayEmpatePrimerLugar() {
        // TODO: obtener el ranking, ver si los dos primeros tienen la misma cantidad
        return false;
    }

    // QuickSort sobre arreglo de Entry<String, Integer>
    private void quickSort(List<Map.Entry<String, Integer>> arr, int low, int high) {
        // TODO: implementar partición por valor descendente
    }

    public static void main(String[] args) {
        // TODO: probar con votos de ejemplo, mostrar fraude, ranking, empate
        System.out.println("Ej05: Sistema de Votación");
    }
}
