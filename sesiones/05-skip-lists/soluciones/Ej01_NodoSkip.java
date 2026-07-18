public class Ej01_NodoSkip {

    static class NodoSkip<T> {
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

    public static void main(String[] args) {
        NodoSkip<Integer> nodo = new NodoSkip<>(42, 3);
        System.out.println("Valor: " + nodo.valor);
        System.out.println("Altura: " + nodo.altura);
        System.out.println("Largo siguiente: " + nodo.siguiente.length);

        NodoSkip<String> nodoStr = new NodoSkip<>("hola", 5);
        System.out.println("Valor: " + nodoStr.valor);
        System.out.println("Altura: " + nodoStr.altura);
        System.out.println("Largo siguiente: " + nodoStr.siguiente.length);
    }
}
