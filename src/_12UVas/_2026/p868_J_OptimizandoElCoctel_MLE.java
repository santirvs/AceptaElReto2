package _12UVas._2026;

import java.util.Scanner;

/**
 * @author santi
 * @date 31/12/2026
 */
public class p868_J_OptimizandoElCoctel_MLE {

    public static long maximoTiempo(int[] t) {
        int n = t.length;
        // long para evitar desbordamiento si n y t[i] son grandes
        int[] dp = new int[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            int dejar = dp[i + 1];
            int coger = 0;
            if (t[i] > 0) {
                int nextIndex = Math.min(n, i + t[i]);
                coger = t[i] + dp[nextIndex];
            }
            dp[i] = Math.max(dejar, coger);
        }

        return dp[0];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numBandejas = sc.nextInt();
        while (numBandejas > 0) {
            //Leer las bandejas
            int[] t = new int[numBandejas];
            for (int i = 0; i < numBandejas; i++) {
                t[i] = sc.nextInt();
            }

            //Resolver
            System.out.println(maximoTiempo(t));

            //Siguiente caso
            numBandejas = sc.nextInt();
        }
    }

}