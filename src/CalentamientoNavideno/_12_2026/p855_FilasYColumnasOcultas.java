package CalentamientoNavideno._12_2026;

import java.util.Scanner;

/**
 *
 * @author santi
 * @date 21/12/2026
 */
public class p855_FilasYColumnasOcultas {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int numCasos = scan.nextInt();

        while (numCasos-- > 0 ) {

            int numFilas = scan.nextInt();
            int numColumnas = scan.nextInt();

            int numFilasOcultas = scan.nextInt();
            int numColumnasOcultas = scan.nextInt();

            int numFilasVisibles = numFilas-numFilasOcultas;
            int numColumnasVisibles = numColumnas-numColumnasOcultas;

            System.out.println(numFilasVisibles*numColumnasVisibles);
        }

    }

}
