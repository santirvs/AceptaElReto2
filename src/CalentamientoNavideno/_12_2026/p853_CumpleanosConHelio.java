package CalentamientoNavideno._12_2026;

import java.util.Scanner;

/**
 *
 * @author santi
 * @date 21/12/2026
 */
public class p853_CumpleanosConHelio {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        long volumenHelioAdquirido = scan.nextLong();
        long numGlobos = scan.nextLong();

        while (volumenHelioAdquirido != 0 || numGlobos != 0) {

            long totalMin = 0;
            long totalMax = 0;

            for (int i = 0; i < numGlobos; i++) {
                long min = scan.nextLong();
                long max = scan.nextLong();

                totalMin += min;
                totalMax += max;

            }

            if (totalMin <= volumenHelioAdquirido && volumenHelioAdquirido<=totalMax) System.out.println("SI");
            else System.out.println("NO");



            volumenHelioAdquirido = scan.nextLong();
            numGlobos = scan.nextLong();

        }
    }

}
