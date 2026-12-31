package CalentamientoNavideno._12_2026;

import java.util.PriorityQueue;
import java.util.Scanner;

/**
 * Problema: p850 - Ahorrando en diccionarios.
 *
 * Modelado matematico:
 * - Cada idioma i in {1, 2, 3, 4} se representa como un bit en una mascara
 *   de 4 bits: bit = 1 << (i - 1). Existen 2^4 = 16 mascaras posibles (0..15).
 * - El estado de busqueda es (fila, columna, mascara), donde 'mascara' guarda
 *   el conjunto de idiomas encontrados desde (0, 0) hasta (fila, columna).
 * - El coste de un estado es Integer.bitCount(mascara) (numero de diccionarios
 *   distintos necesarios). Como avanzar nunca elimina idiomas ya vistos, el coste
 *   es monotono no decreciente a lo largo de cualquier camino.
 * - Esto permite ejecutar Dijkstra sobre el espacio de estados (f, c, mascara),
 *   marcando visitado[f][c][mascara] al extraer de la cola de prioridad.
 *
 * @author santi
 * @date 31/12/2026
 */
public class p850_AhorrandoEnDiccionarios {

    private static final int[][] DIRECCIONES = { {-1,0}, {1,0}, {0,-1}, {0,1} };
    private static final int NUM_MASCARAS = 16; // 2^4 idiomas posibles (1..4)

    public static class Estado implements Comparable<Estado> {
        int fila;
        int columna;
        int mascara;
        int coste; // Cacheamos bitCount(mascara) para evitar recalcularlo en compareTo

        Estado(int fila, int columna, int mascara) {
            this.fila = fila;
            this.columna = columna;
            this.mascara = mascara;
            this.coste = Integer.bitCount(mascara);
        }

        @Override
        public int compareTo(Estado o) {
            if (this.coste != o.coste) {
                return Integer.compare(this.coste, o.coste);
            }
            // Desempate determinista por mascara para mantener orden estable
            return Integer.compare(this.mascara, o.mascara);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int filas = sc.nextInt();
            int columnas = sc.nextInt();

            if (filas == 0 && columnas == 0) {
                break;
            }

            int[][] matriz = new int[filas][columnas];
            for (int f = 0; f < filas; f++) {
                for (int c = 0; c < columnas; c++) {
                    matriz[f][c] = sc.nextInt();
                }
            }

            int respuesta = resolverMinDiccionarios(matriz, filas, columnas);
            System.out.println(respuesta);
        }

        sc.close();
    }

    private static int resolverMinDiccionarios(int[][] matriz, int filas, int columnas) {
        boolean[][][] visitado = new boolean[filas][columnas][NUM_MASCARAS];
        PriorityQueue<Estado> pq = new PriorityQueue<Estado>();

        int mascaraInicial = 1 << (matriz[0][0] - 1);
        pq.add(new Estado(0, 0, mascaraInicial));

        while (!pq.isEmpty()) {
            Estado actual = pq.poll();

            if (visitado[actual.fila][actual.columna][actual.mascara]) {
                continue;
            }
            visitado[actual.fila][actual.columna][actual.mascara] = true;

            // Como exploramos en orden creciente de bitCount(mascara), la primera
            // vez que alcanzamos la esquina inferior derecha garantiza el minimo.
            if (actual.fila == filas - 1 && actual.columna == columnas - 1) {
                return actual.coste;
            }

            for (int d = 0; d < 4; d++) {
                int nuevaFila = actual.fila + DIRECCIONES[d][0];
                int nuevaColumna = actual.columna + DIRECCIONES[d][1];

                if (nuevaFila >= 0 && nuevaFila < filas && nuevaColumna >= 0 && nuevaColumna < columnas) {
                    int nuevaMascara = actual.mascara | (1 << (matriz[nuevaFila][nuevaColumna] - 1));
                    if (!visitado[nuevaFila][nuevaColumna][nuevaMascara]) {
                        pq.add(new Estado(nuevaFila, nuevaColumna, nuevaMascara));
                    }
                }
            }
        }

        return 0;
    }
}