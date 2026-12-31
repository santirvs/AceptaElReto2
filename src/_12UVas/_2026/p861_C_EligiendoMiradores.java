package _12UVas._2026;

import java.util.Scanner;

/**
 * @author santi
 * @date 31/12/2026
 */
public class p861_C_EligiendoMiradores {

    public static int mejorSumaPares(int[] lista) {

        // maxAntes guarda el máximo de lista[0 .. j-2]; al empezar en j = 2 es lista[0]
        int maxAntes = lista[0];
        int mejorSuma = Integer.MIN_VALUE;

        for (int j = 2; j < lista.length; j++) {
            int sumaActual = maxAntes + lista[j];
            if (sumaActual > mejorSuma) {
                mejorSuma = sumaActual;
            }
            // Incorporamos a[j-1] para cuando el bucle avance a j+1
            if (lista[j - 1] > maxAntes) {
                maxAntes = lista[j - 1];
            }
        }

        return mejorSuma;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numMiradores = sc.nextInt();

        while (numMiradores > 0 ) {
            int[] miradores = new int[numMiradores];

            for (int i=0; i < numMiradores; i++) {
                miradores[i] = sc.nextInt();
            }

            System.out.println(mejorSumaPares(miradores));

            //Siguiente caso
            numMiradores = sc.nextInt();

        }
    }
}