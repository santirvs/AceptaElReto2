package CalentamientoNavideno._12_2026;

import java.util.Scanner;

/**
 *
 * @author santi
 * @date 21/12/2026
 */
public class p852_EnAutocarALasPiramides {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);


        int numAutocares = scan.nextInt();
            while (numAutocares != 0) {
            int[] autocares = new int[numAutocares+1];
            for (int i = 1; i <= numAutocares; i++) {
                autocares[i] = scan.nextInt() + autocares[i-1];
            }

            int numConsultas = scan.nextInt();
            for (int i=0; i<numConsultas; i++) {
                int l = scan.nextInt();
                int r = scan.nextInt();
                int respuesta = autocares[r] - autocares[l-1];
                System.out.println(respuesta);
            }

            System.out.println("---");
            numAutocares = scan.nextInt();
        }



    }

}
