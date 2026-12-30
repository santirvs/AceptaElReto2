package CalentamientoNavideno._12_2026;


/**
 *
 * @author santi
 * @date 30/12/2026
 */


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class p854_RemontandoElMississippi_MLE {

    static class Barco implements Comparable<Barco> {
        int pos;
        int dist;

        Barco(int pos, int dist) {
            this.pos = pos;
            this.dist = dist;
        }

        @Override
        public int compareTo(Barco o) {
            // Ordenamos por la cota maxima teorica (pos + dist) ascendente.
            // Asi, al anadir un barco nuevo, su techo de alcance no bloquea
            // a barcos anteriores con menor techo.
            long maxA = (long) this.pos + this.dist;
            long maxB = (long) o.pos + o.dist;
            if (maxA != maxB) {
                return Long.compare(maxA, maxB);
            }
            return Integer.compare(this.pos, o.pos);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int numBarcos = Integer.parseInt(br.readLine());

        while (numBarcos!=0) {
            String[] linea = br.readLine().split(" ");

            Barco[] barcos = new Barco[numBarcos];
            for (int i = 0; i < numBarcos*2; i+=2) {
                int pos = Integer.parseInt(linea[i]);
                int dist = Integer.parseInt(linea[i+1]);
                barcos[i/2] = new Barco(pos, dist);
            }

            Arrays.sort(barcos);

            // dp = maxima distancia alcanzable desde la desembocadura (km 0)
            // usando un subconjunto de los barcos ya procesados.
            long dp = 0;
            for (int i = 0; i < numBarcos; i++) {
                Barco b = barcos[i];
                // El barco puede bajar por la corriente hasta min(dp, b.pos)
                // y remontar b.dist km desde ahi.
                long inicio = Math.min(dp, b.pos);
                long nuevoAlcance = inicio + b.dist;
                if (nuevoAlcance > dp) {
                    dp = nuevoAlcance;
                }
            }

            System.out.println(dp);

            numBarcos = Integer.parseInt(br.readLine());
        }
    }
}