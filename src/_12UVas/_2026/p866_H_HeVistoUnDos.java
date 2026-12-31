package _12UVas._2026;

import java.util.Scanner;

/**
 *
 * Recupero una función que cuenta las veces que aparece un digito d en una secuencia 0..N
 * Llamaré a esa función desde 2 hasta 9 y acumularé
 *
 *
 * @author santi
 * @date 31/12/2026
 */
public class p866_H_HeVistoUnDos {

    /**
     * Cuenta cuántas veces aparece el dígito d (0..9) en la representación decimal
     * de los números de 0 a n (inclusive)
     */
    public static long countDigit(long n, int d) {
        long total = 0;
        long factor = 1; // 1 = unidades, 10 = decenas, 100 = centenas...

        while (factor <= n) {
            long lower = n % factor;
            long curr = (n / factor) % 10;
            long higher = n / (factor * 10);

            if (d != 0) {
                if (curr < d) {
                    total += higher * factor;
                } else if (curr == d) {
                    total += higher * factor + lower + 1;
                } else {
                    total += (higher + 1) * factor;
                }
            } else {
                // Para el dígito 0, el primer bloque (higher == 0) no aporta ceros a la izquierda
                if (higher > 0) {
                    if (curr == 0) {
                        total += (higher - 1) * factor + lower + 1;
                    } else {
                        total += higher * factor;
                    }
                }
            }

            // Evita desbordamiento en la siguiente iteración si factor * 10 > n
            if (factor > n / 10) {
                break;
            }
            factor *= 10;
        }

        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long numOvejas = sc.nextLong();

        while (numOvejas > 0L ) {

            long suma = 0L;

            for (int d=2; d<=9; d++) {
                suma += countDigit(numOvejas-1, d); // numOvejas-1 ya que empiezan desde el 0
            }

            System.out.println(suma);

            numOvejas = sc.nextLong();

        }
    }
}