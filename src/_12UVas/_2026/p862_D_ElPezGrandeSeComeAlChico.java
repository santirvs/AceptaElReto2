package _12UVas._2026;

import java.util.Arrays;
import java.util.Scanner;

/**
 * @author santi
 * @date 31/12/2026
 */
public class p862_D_ElPezGrandeSeComeAlChico {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numPeces = sc.nextInt();

        while (numPeces != 0 ) {

            int[] peces = new int[numPeces];
            for (int i=0; i<numPeces; i++) {
                peces[i] = sc.nextInt();
            }

            Arrays.sort(peces);

            int pesoInicial = peces[0];
            int peso = peces[0];

            for (int i=0; i<numPeces; i++) {
                if (peso < peces[i]) {
                    int pesoFaltante = peces[i]-peso;
                    peso += pesoFaltante;
                    pesoInicial += pesoFaltante;
                }

                peso += peces[i];
            }


            System.out.println(pesoInicial);

            //Siguiente caso
            numPeces = sc.nextInt();
        }
    }
}