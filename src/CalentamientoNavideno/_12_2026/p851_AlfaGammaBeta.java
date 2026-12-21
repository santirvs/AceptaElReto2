package CalentamientoNavideno._12_2026;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author santi
 * @date 21/12/2026
 */
public class p851_AlfaGammaBeta {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int numPalabras = scan.nextInt();
        while (numPalabras > 0) {
            String[] palabras = new String[numPalabras];

            for (int i=0; i<numPalabras; i++) {
                StringBuilder palabra = new StringBuilder();
                palabra.append(scan.next());
                palabras[i] = palabra.reverse().toString();
            }

            Arrays.sort(palabras);


            for (int i=0; i<palabras.length; i++) {

                StringBuilder palabra = new StringBuilder();
                palabra.append(palabras[i]);
                if (i!=0) System.out.print(" ");
                System.out.print(palabra.reverse().toString());
            }
            System.out.println();

            numPalabras = scan.nextInt();
        }

    }

}
