package _12UVas._2026;

/**
 *
 * Por el millón de actores, se descarta un planteamiento de O(N^2) que actualice la posición de cada extra.
 *
 * Debe usarse una ventana deslizante, con estado de paridad
 *
 *
 * @author santi
 * @date 31/12/2026
 */
import java.util.Scanner;

public class p864_F_DiezMilExtras {

    /**
     * Calcula el mínimo número de operaciones para dejar todos los bits en 1.
     * Cada operación en el índice i niega el rango [i, min(n - 1, i + potencia - 1)].
     */
    public static int todosEnPie(int[] bits, int potencia) {
        int tamanyo = bits.length;

        // hasta[k] acumula la paridad de las operaciones que terminan exactamente en k
        int[] hasta = new int[tamanyo + 1];
        int cambiar = 0;       // Paridad actual de inversiones activas en la posición i
        int operaciones = 0;   // Contador total de operaciones realizadas

        for (int i = 0; i < tamanyo; i++) {
            // Desactivamos el efecto de cualquier inversión que expirara en el índice i  (XOR)
            cambiar ^= hasta[i];

            // Valor efectivo del bit tras aplicar las inversiones activas
            int actual = bits[i] ^ cambiar;

            // Si queda en 0, aplicamos una nueva operación empezando en i
            if (actual == 0) {
                operaciones++;
                cambiar ^= 1; // Alterna la paridad para i y los siguientes elementos

                int indiceFinal = i + potencia;
                // Solo registramos el cierre si cae dentro del rango válido;
                if (indiceFinal <= tamanyo) {
                    hasta[indiceFinal] ^= 1;
                }
            }
        }

        return operaciones;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numExtras = sc.nextInt();
        int potenciaMegafono = sc.nextInt();

        while (numExtras!=0 || potenciaMegafono!=0) {

            int[] bits = new int[numExtras];
            String secuencia = sc.next();

            //Cargar la secuencia y mapear en un array de booleans
            for (int i=0; i<numExtras; i++) {
                bits[i] = secuencia.charAt(i) == 'I' ? 1 : 0;
            }

            //Resolver
            System.out.println(todosEnPie(bits, potenciaMegafono));

            //Siguiente caso
            numExtras = sc.nextInt();
            potenciaMegafono = sc.nextInt();
        }

    }
}