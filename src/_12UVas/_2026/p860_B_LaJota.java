package _12UVas._2026;

import java.util.Scanner;

/**
 * @author santi
 * @date 31/12/2026
 */
public class p860_B_LaJota {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Recorrido lineal, buscando el máximo de a[i]+a[i

        int numCasos = sc.nextInt();

        while (numCasos-- > 0 ) {
            String palabra = sc.next();

            int longInicial = palabra.length();
            int longFinal = palabra.replace("x","").length();

            System.out.println(longInicial - longFinal);
        }
    }
}