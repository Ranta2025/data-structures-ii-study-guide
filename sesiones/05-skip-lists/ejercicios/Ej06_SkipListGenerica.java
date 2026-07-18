// Implementar Skip List genérica con Comparable<T>.
// Debe funcionar con Integer, String, Double, etc.

import java.util.Random;

public class Ej06_SkipListGenerica<T extends Comparable<T>> {

    private static final int MAX_NIVEL = 16;
    private final NodoSkip<T> cabeza;
    private final Random rand;
    private int tamanio;

    private static class NodoSkip<T> {
        T valor;
        NodoSkip<T>[] siguiente;
        int altura;

        @SuppressWarnings("unchecked")
        NodoSkip(T valor, int altura) {
            this.valor = valor;
            this.altura = altura;
            this.siguiente = new NodoSkip[altura + 1];
        }
    }

    public Ej06_SkipListGenerica() {
        this.cabeza = new NodoSkip<>(null, MAX_NIVEL);
        this.rand = new Random();
        this.tamanio = 0;
    }

    private int elegirAltura() {
        int altura = 0;
        while (altura < MAX_NIVEL && rand.nextBoolean()) {
            altura++;
        }
        return altura;
    }

    public void insertar(T valor) {
        // TODO: implementar
    }

    public T buscar(T valor) {
        // TODO: implementar
        return null;
    }

    public boolean eliminar(T valor) {
        // TODO: implementar
        return false;
    }

    public int tamanio() {
        return tamanio;
    }

    public static void main(String[] args) {
        // Probar con Integer
        Ej06_SkipListGenerica<Integer> slInt = new Ej06_SkipListGenerica<>();
        slInt.insertar(10);
        slInt.insertar(5);
        slInt.insertar(20);
        System.out.println("Integer 10: " + slInt.buscar(10)); // 10
        System.out.println("Integer 99: " + slInt.buscar(99)); // null

        // Probar con String
        Ej06_SkipListGenerica<String> slStr = new Ej06_SkipListGenerica<>();
        slStr.insertar("hola");
        slStr.insertar("mundo");
        slStr.insertar("java");
        System.out.println("String 'java': " + slStr.buscar("java")); // java
        System.out.println("String 'foo': " + slStr.buscar("foo"));   // null

        // Probar con Double
        Ej06_SkipListGenerica<Double> slDbl = new Ej06_SkipListGenerica<>();
        slDbl.insertar(3.14);
        slDbl.insertar(2.71);
        System.out.println("Double 3.14: " + slDbl.buscar(3.14)); // 3.14
    }
}
