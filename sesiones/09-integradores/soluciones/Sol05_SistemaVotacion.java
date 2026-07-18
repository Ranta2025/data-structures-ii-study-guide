/**
 * Ej05: Sistema de Votación (⭐⭐⭐⭐) — SOLUCIÓN
 *
 * Estrategia:
 *   - HashSet<String> para detectar votantes duplicados (fraude)
 *   - HashMap<String, Integer> para conteo de votos por candidato
 *   - PriorityQueue con orden descendente para ranking (MaxHeap)
 *   - QuickSort manual sobre arreglo de Map.Entry para ordenar por votos
 *
 * Complejidad:
 *   - Detectar fraude: O(n)
 *   - Ranking con Heap: O(n + m log m) donde m = candidatos
 *   - Ranking con QuickSort: O(n + m log m) en promedio
 *   - Espacio: O(n)
 */
import java.util.*;

public class Sol05_SistemaVotacion {

    static class Voto {
        String votante, candidato;
        Voto(String votante, String candidato) {
            this.votante = votante;
            this.candidato = candidato;
        }
    }

    private List<Voto> votos;

    public Sol05_SistemaVotacion(List<Voto> votos) {
        this.votos = votos;
    }

    // (a) Detectar fraude
    public List<String> detectarFraude() {
        Set<String> vistos = new HashSet<>();
        List<String> fraudulentos = new ArrayList<>();
        for (Voto v : votos) {
            if (v.votante == null || v.votante.isEmpty()) continue;
            if (vistos.contains(v.votante)) {
                fraudulentos.add(v.votante);
            } else {
                vistos.add(v.votante);
            }
        }
        return fraudulentos;
    }

    // (b) Ranking con Heap
    public List<String> rankingConHeap() {
        Map<String, Integer> conteo = new HashMap<>();
        for (Voto v : votos) {
            if (v.candidato != null && !v.candidato.isEmpty()) {
                conteo.put(v.candidato, conteo.getOrDefault(v.candidato, 0) + 1);
            }
        }

        PriorityQueue<Map.Entry<String, Integer>> heap = new PriorityQueue<>(
            (a, b) -> b.getValue() - a.getValue()
        );
        heap.addAll(conteo.entrySet());

        List<String> ranking = new ArrayList<>();
        while (!heap.isEmpty()) {
            ranking.add(heap.poll().getKey());
        }
        return ranking;
    }

    // (b') Ranking con QuickSort
    public List<String> rankingConQuickSort() {
        Map<String, Integer> conteo = new HashMap<>();
        for (Voto v : votos) {
            if (v.candidato != null && !v.candidato.isEmpty()) {
                conteo.put(v.candidato, conteo.getOrDefault(v.candidato, 0) + 1);
            }
        }

        List<Map.Entry<String, Integer>> lista = new ArrayList<>(conteo.entrySet());
        quickSort(lista, 0, lista.size() - 1);

        List<String> ranking = new ArrayList<>();
        for (Map.Entry<String, Integer> e : lista) {
            ranking.add(e.getKey());
        }
        return ranking;
    }

    // (c) Hay empate en el primer lugar?
    public boolean hayEmpatePrimerLugar() {
        List<String> ranking = rankingConHeap();
        if (ranking.size() < 2) return false;
        Map<String, Integer> conteo = new HashMap<>();
        for (Voto v : votos) {
            conteo.put(v.candidato, conteo.getOrDefault(v.candidato, 0) + 1);
        }
        return conteo.get(ranking.get(0)).equals(conteo.get(ranking.get(1)));
    }

    private void quickSort(List<Map.Entry<String, Integer>> arr, int low, int high) {
        if (low < high) {
            int pi = particion(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int particion(List<Map.Entry<String, Integer>> arr, int low, int high) {
        int pivot = arr.get(high).getValue();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr.get(j).getValue() >= pivot) {
                i++;
                Collections.swap(arr, i, j);
            }
        }
        Collections.swap(arr, i + 1, high);
        return i + 1;
    }

    public static void main(String[] args) {
        List<Voto> votos = Arrays.asList(
            new Voto("Juan", "A"),
            new Voto("Maria", "B"),
            new Voto("Pedro", "A"),
            new Voto("Juan", "A"),  // fraude
            new Voto("Ana", "C"),
            new Voto("Luis", "B"),
            new Voto("Sofia", "A"),
            new Voto("Carlos", "C"),
            new Voto("Maria", "B")  // fraude (ya votó)
        );

        Sol05_SistemaVotacion sv = new Sol05_SistemaVotacion(votos);
        System.out.println("Fraude: " + sv.detectarFraude());
        System.out.println("Ranking (Heap): " + sv.rankingConHeap());
        System.out.println("Ranking (QuickSort): " + sv.rankingConQuickSort());
        System.out.println("¿Empate primer lugar? " + sv.hayEmpatePrimerLugar());

        System.out.println("Sol05: Sistema de Votación OK");
    }
}
