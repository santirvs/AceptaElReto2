package CalentamientoNavideno._12_2026;

import java.util.Scanner;

/**
 *
 * @author santi
 * @date 21/12/2026
 */
public class p849_LaAlegriaDeKaprekar {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int numCasos = scan.nextInt();

        while (numCasos-- >0) {
            int numero = scan.nextInt();

            int minimo = Harshad(numero, -1);
            int maximo = Harshad(numero, 1);

            System.out.println(minimo + " " + maximo);
        }

    }

    private static int Harshad(int numero, int i) {

        boolean esHashardN1 = esHashard(numero);
        boolean esHarhardN2 = esHashard(numero+i);

        if ( (esHashardN1 && esHarhardN2) || (!esHashardN1 && !esHarhardN2))
            return Harshad(numero+i, i);
        else
            return numero;

    }

    private static boolean esHashard(int numero) {

        if (numero == 0) return false;
        int numeroOriginal = numero;

        int sumaDigitos = 0;

        while (numero > 0) {
            sumaDigitos += numero % 10;
            numero /= 10;
        }

        return (numeroOriginal % sumaDigitos == 0);
    }

}
