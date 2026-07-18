import java.util.Comparator;

class Persona {
    String nombre;
    int edad;
    double altura;

    Persona(String nombre, int edad, double altura) {
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
    }

    @Override
    public String toString() {
        return String.format("%s(%d, %.1f)", nombre, edad, altura);
    }
}

public class Sol08_OrdenarPersonas {

    public static void bubbleSort(Persona[] arr, Comparator<Persona> comp) {
        boolean swapped;
        for (int i = 0; i < arr.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (comp.compare(arr[j], arr[j + 1]) > 0) {
                    Persona temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static void main(String[] args) {
        Persona[] personas = {
            new Persona("Ana", 25, 1.65),
            new Persona("Luis", 30, 1.80),
            new Persona("Pedro", 22, 1.75),
            new Persona("Maria", 25, 1.68),
            new Persona("Juan", 28, 1.70),
            new Persona("Sofia", 22, 1.60),
            new Persona("Carlos", 30, 1.85),
            new Persona("Lucia", 25, 1.72),
            new Persona("Ana", 30, 1.62),
            new Persona("Diego", 28, 1.78)
        };

        System.out.println("=== Por Edad ===");
        Persona[] copia = personas.clone();
        bubbleSort(copia, Comparator.comparingInt(p -> p.edad));
        for (Persona p : copia) System.out.println(p);

        System.out.println("\n=== Por Nombre ===");
        copia = personas.clone();
        bubbleSort(copia, Comparator.comparing(p -> p.nombre));
        for (Persona p : copia) System.out.println(p);

        System.out.println("\n=== Por Altura ===");
        copia = personas.clone();
        bubbleSort(copia, Comparator.comparingDouble(p -> p.altura));
        for (Persona p : copia) System.out.println(p);

        System.out.println("\n=== Demostración de Estabilidad ===");
        System.out.println("1. Ordenar por nombre:");
        Persona[] estables = personas.clone();
        bubbleSort(estables, Comparator.comparing(p -> p.nombre));
        for (Persona p : estables) System.out.println(p);

        System.out.println("\n2. Ordenar por edad (sobre el resultado anterior):");
        bubbleSort(estables, Comparator.comparingInt(p -> p.edad));
        for (Persona p : estables) System.out.println(p);
        System.out.println("(Misma edad → el orden por nombre se conserva porque Bubble Sort es estable)");
    }
}
