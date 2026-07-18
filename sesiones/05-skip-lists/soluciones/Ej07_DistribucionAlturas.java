import java.util.Random;

public class Ej07_DistribucionAlturas {

    private static final int MAX_NIVEL = 16;

    private static int elegirAltura(Random rand) {
        int altura = 0;
        while (altura < MAX_NIVEL && rand.nextBoolean()) {
            altura++;
        }
        return altura;
    }

    public static void main(String[] args) {
        Random rand = new Random(42);
        int N = 100000;
        int[] conteoAlturas = new int[MAX_NIVEL + 1];

        for (int i = 0; i < N; i++) {
            int h = elegirAltura(rand);
            conteoAlturas[h]++;
        }

        System.out.println("Altura | Frecuencia | Relativa | Teórica (1/2^(k+1))");
        System.out.println("-------+------------+----------+---------------------");
        for (int k = 0; k <= MAX_NIVEL; k++) {
            double rel = (double) conteoAlturas[k] / N;
            double teorica = Math.pow(0.5, k + 1);
            System.out.printf("  %2d   |   %6d   |  %.4f  |      %.4f%n",
                    k, conteoAlturas[k], rel, teorica);
        }

        System.out.println("\nNota: las alturas mayores a MAX_NIVEL se truncan en " + MAX_NIVEL);
        System.out.println("La probabilidad acumulada en el truncamiento es 1/2^" + (MAX_NIVEL + 1)
                + " = " + Math.pow(0.5, MAX_NIVEL + 1));
    }
}
