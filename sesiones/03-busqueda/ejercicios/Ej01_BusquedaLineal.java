// Implementar búsqueda lineal genérica.
// Completar el método buscar para que funcione con cualquier tipo T.
// Pista: necesitás equals() para comparar.

public class Ej01_BusquedaLineal {

    public static <T> int buscar(T[] arreglo, T objetivo) {
        // TODO: implementar búsqueda lineal
        return -1;
    }

    public static void main(String[] args) {
        String[] palabras = {"hola", "mundo", "java", "busqueda"};
        System.out.println(buscar(palabras, "java"));

        Integer[] numeros = {10, 20, 30, 40, 50};
        System.out.println(buscar(numeros, 30));
        System.out.println(buscar(numeros, 99));
    }
}
