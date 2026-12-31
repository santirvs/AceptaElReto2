package _12UVas._2026;

import java.util.Scanner;

/**
 * @author santi
 * @date 31/12/2026
 */
public class p859_A_DiasLuz {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numCasos = sc.nextInt();

        while (numCasos-- > 0 ) {
            long numDiasLuz = sc.nextInt();

            System.out.println(numDiasLuz * 25902);

        }
    }
}