package CalentamientoNavideno._12_2026;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author santi
 * @date 21/12/2026
 */
public class p854_RemontandoElMississippi_WA {

    public static class Barco implements Comparable<Barco> {

        int posicion;
        int distancia;

        Barco (int posicion, int distancia) {
            this.posicion = posicion;
            this.distancia = distancia;
        }

        @Override
        public int compareTo(Barco o) {
            if (this.posicion != o.posicion) {
                return Integer.compare(this.posicion, o.posicion);
            }
            return Integer.compare(o.distancia, this.distancia);
        }


    }


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int numBarcos = scan.nextInt();

        while (numBarcos > 0) {

            Barco[] barcos = new Barco[numBarcos];

            for (int i = 0; i < numBarcos; i++) {
                int posicion = scan.nextInt();
                int distancia = scan.nextInt();

                barcos[i] = new Barco(posicion, distancia);
            }

            //Ordenar
            Arrays.sort(barcos);

            //Procesar el array ordenado
            long pos = 0;
            for (Barco b : barcos) {
                long inicio = Math.min(pos, b.posicion);
                long alcance = inicio + b.distancia;
                if (alcance > pos) {
                    pos = alcance;
                }
            }

            System.out.println(pos);

            numBarcos = scan.nextInt();
        }

    }

}
