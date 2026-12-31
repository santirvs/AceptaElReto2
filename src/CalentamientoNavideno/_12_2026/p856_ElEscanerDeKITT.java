package CalentamientoNavideno._12_2026;

import java.util.Scanner;

/**
 *
 * @author santi
 * @date 31/12/2026
 */
public class p856_ElEscanerDeKITT {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numLuces = sc.nextInt();
        int numSecuencia = sc.nextInt();

        while (numLuces!=0 || numSecuencia!=0) {

            lucesKITT(numLuces, numSecuencia);
            System.out.println();

            numLuces = sc.nextInt();
            numSecuencia = sc.nextInt();
        }


    }

    private static void lucesKITT(int numLuces, int numSecuencia) {
        if (numLuces == 0) return;

        if (numSecuencia > numLuces) {
            System.out.print(".");
            lucesKITT(numLuces-1, numSecuencia - numLuces);
        }

        else {
            repetir("O", numSecuencia);
            repetir(".",numLuces-numSecuencia);
        }


    }

    public static void repetir(String s, int veces) {
        for (int i=0; i<veces; i++) {
            System.out.print(s);
        }
    }

}
