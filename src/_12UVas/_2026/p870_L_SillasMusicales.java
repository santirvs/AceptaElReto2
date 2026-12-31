package _12UVas._2026;

import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;

/**
 * @author santi
 * @date 31/12/2026
 */

/**
 * Juego de las sillas en un anillo de hasta 10^9 sectores
 *
 * Planteamiento general:
 * - Hay N sillas y N + 1 jugadores en un espacio circular de M sectores (1..M, normalizado a 0..M-1).
 * - Como todos conocen la estrategia y nadie pierde el tiempo compitiendo por una silla que le van a quitar,
 *   el reparto se simula por prioridad ascendente de pareja (distancia circular, sector del jugador).
 * - Cada jugador libre consulta sus dos sillas libres más cercanas (busqueda binaria + enlaces circulares)
 *   y, en caso de equidistancia, prefiere la que queda en sentido ascendente (menor desplazamiento horario).
 * - Se usa un min-heap primitivo con arreglos paralelos (sin autoboxing) para caber en 32 MB.
 * - Al ocupar una silla, se desenlaza en O(1) de una lista circular doblemente enlazada (prevChair / nextChair).
 * - Al final queda exactamente un jugador sin silla; se devuelve su sector original (1-based).
 */

public class p870_L_SillasMusicales {

    static class FR_Int {
        private InputStream in = System.in;
        private byte[] buffer = new byte[1 << 16];
        private int head = 0;
        private int tail = 0;

        private int read() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) return -1;   // Fin de archivo
            }
            return buffer[head++];
        }

        public int nextInt() throws IOException {
            int c = read();
            // Ignorar espacios en blanco o saltos de línea (ASCII <= 32)
            while (c != -1 && c <= 32) {
                c = read();
            }

            if (c == -1) return -1; // EOF
            boolean negativo = false;
            if (c == '-') {
                negativo = true;
                c = read();
            }
            int res = 0;
            // Construir el número mientras el carácter sea visible (> 32)
            while (c > 32) {
                res = res * 10 + (c - '0');
                c = read();
            }
            return negativo ? -res : res;
        }
    }


    /**
     * Min-heap primitivo de candidatos (distancia, sectorJugador, indiceJugador, indiceSilla).
     * Evita objetos y autoboxing para mantener el consumo de memoria bajo en Java 1.7.
     */
    private static final class CandidateMinHeap {
        private int[] dist;
        private int[] playerSector;
        private int[] playerIdx;
        private int[] chairIdx;
        private int size;

        CandidateMinHeap(int initialCapacity) {
            int cap = Math.max(16, initialCapacity);
            this.dist = new int[cap];
            this.playerSector = new int[cap];
            this.playerIdx = new int[cap];
            this.chairIdx = new int[cap];
            this.size = 0;
        }

        boolean isEmpty() {
            return size == 0;
        }

        private void ensureCapacity(int needed) {
            if (needed <= dist.length) {
                return;
            }
            int newCap = dist.length << 1;
            while (newCap < needed) {
                newCap <<= 1;
            }
            dist = copyIntArray(dist, newCap);
            playerSector = copyIntArray(playerSector, newCap);
            playerIdx = copyIntArray(playerIdx, newCap);
            chairIdx = copyIntArray(chairIdx, newCap);
        }

        private static int[] copyIntArray(int[] src, int newLen) {
            int[] dst = new int[newLen];
            System.arraycopy(src, 0, dst, 0, src.length);
            return dst;
        }

        // Orden de prioridad: menor distancia; si empatan, menor sector del jugador.
        private boolean less(int a, int b) {
            if (dist[a] != dist[b]) {
                return dist[a] < dist[b];
            }
            return playerSector[a] < playerSector[b];
        }

        private void swap(int i, int j) {
            int tmp = dist[i]; dist[i] = dist[j]; dist[j] = tmp;
            tmp = playerSector[i]; playerSector[i] = playerSector[j]; playerSector[j] = tmp;
            tmp = playerIdx[i]; playerIdx[i] = playerIdx[j]; playerIdx[j] = tmp;
            tmp = chairIdx[i]; chairIdx[i] = chairIdx[j]; chairIdx[j] = tmp;
        }

        void push(int d, int pSector, int pIdx, int cIdx) {
            ensureCapacity(size + 1);
            int i = size++;
            dist[i] = d;
            playerSector[i] = pSector;
            playerIdx[i] = pIdx;
            chairIdx[i] = cIdx;

            while (i > 0) {
                int parent = (i - 1) >>> 1;
                if (!less(i, parent)) {
                    break;
                }
                swap(i, parent);
                i = parent;
            }
        }

        int popPlayer() {
            return playerIdx[0];
        }

        int popChair() {
            return chairIdx[0];
        }

        void pop() {
            int last = --size;
            if (last > 0) {
                dist[0] = dist[last];
                playerSector[0] = playerSector[last];
                playerIdx[0] = playerIdx[last];
                chairIdx[0] = chairIdx[last];

                int i = 0;
                int half = last >>> 1;
                while (i < half) {
                    int child = (i << 1) + 1;
                    int right = child + 1;
                    if (right < last && less(right, child)) {
                        child = right;
                    }
                    if (!less(child, i)) {
                        break;
                    }
                    swap(i, child);
                    i = child;
                }
            }
        }
    }

    // Primera posicion en arr (ordenado ascendente) con valor >= target.
    private static int lowerBound(int[] arr, int target) {
        int lo = 0;
        int hi = arr.length;
        while (lo < hi) {
            int mid = lo + ((hi - lo) >>> 1);
            if (arr[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    // Distancia más corta en el anillo de 'sectors' posiciones.
    private static int distanciaCircular(int a, int b, int sectors) {
        int diff = a - b;
        if (diff < 0) {
            diff = -diff;
        }
        int wrap = sectors - diff;
        return diff < wrap ? diff : wrap;
    }

    /**
     * Elige la mejor silla libre entre dos candidatas (c1 y c2) para el jugador pPos.
     * En empate de distancia, gana la que quede en sentido ascendente (menor cw).
     */
    private static int pickBetterChair(int pPos, int c1, int c2, int[] chairs, int sectors) {
        if (c1 < 0) {
            return c2;
        }
        if (c2 < 0 || c1 == c2) {
            return c1;
        }
        int d1 = distanciaCircular(pPos, chairs[c1], sectors);
        int d2 = distanciaCircular(pPos, chairs[c2], sectors);
        if (d1 != d2) {
            return d1 < d2 ? c1 : c2;
        }
        int cw1 = (chairs[c1] - pPos + sectors) % sectors;
        int cw2 = (chairs[c2] - pPos + sectors) % sectors;
        return cw1 <= cw2 ? c1 : c2;
    }

    /**
     * Localiza la mejor silla aun libre para pPos:
     * 1) Busqueda binaria para anclar el vecino ascendente (right) y descendente (left).
     * 2) Avanza por prevChair / nextChair saltando sillas ya ocupadas en O(1) amortizado.
     * 3) Desempata por distancia y sentido ascendente.
     */
    private static int encontrarMejorSillaLibre(int pPos, int[] chairs, boolean[] chairTaken,
                                                int[] prevChair, int[] nextChair, int sectors) {
        int n = chairs.length;
        int idx = lowerBound(chairs, pPos);

        int rightStart = idx < n ? idx : 0;
        int rightCandidate = rightStart;
        int steps = 0;
        while (rightCandidate >= 0 && chairTaken[rightCandidate] && steps < n) {
            rightCandidate = nextChair[rightCandidate];
            steps++;
        }
        if (steps >= n && chairTaken[rightCandidate]) {
            rightCandidate = -1;
        } else if (rightCandidate >= 0) {
            // Compresion de camino hacia adelante
            int cur = rightStart;
            while (cur != rightCandidate && chairTaken[cur]) {
                int nxt = nextChair[cur];
                nextChair[cur] = rightCandidate;
                cur = nxt;
            }
        }

        int leftStart = idx > 0 ? idx - 1 : n - 1;
        int leftCandidate = leftStart;
        steps = 0;
        while (leftCandidate >= 0 && chairTaken[leftCandidate] && steps < n) {
            leftCandidate = prevChair[leftCandidate];
            steps++;
        }
        if (steps >= n && chairTaken[leftCandidate]) {
            leftCandidate = -1;
        } else if (leftCandidate >= 0) {
            // Compresion de camino hacia atras
            int cur = leftStart;
            while (cur != leftCandidate && chairTaken[cur]) {
                int prv = prevChair[cur];
                prevChair[cur] = leftCandidate;
                cur = prv;
            }
        }

        return pickBetterChair(pPos, rightCandidate, leftCandidate, chairs, sectors);
    }

    /**
     * Simula la asignacion voraz por prioridad y devuelve el sector (1-based)
     * del unico jugador que se queda sin silla.
     */
    public static int sectorSinSilla(int numSillas, int numSectores, int[] sillas, int[] jugadores) {
        if (numSillas == 0) {
            return jugadores[0] + 1;
        }

        // Lista circular doblemente enlazada sobre índices de sillas 0..numSillas-1.
        int[] anteriorSilla = new int[numSillas];
        int[] siguienteSilla = new int[numSillas];
        boolean[] sillaEscogida = new boolean[numSillas];

        for (int i = 0; i < numSillas; i++) {
            anteriorSilla[i] = (i - 1 + numSillas) % numSillas;
            siguienteSilla[i] = (i + 1) % numSillas;
        }

        boolean[] jugadorSentado = new boolean[numSillas + 1];
        CandidateMinHeap heap = new CandidateMinHeap((numSillas + 1) * 2);

        // Candidatura inicial: cada jugador propone su silla libre mas cercana.
        for (int p = 0; p <= numSillas; p++) {
            int pPos = jugadores[p];
            int bestC = encontrarMejorSillaLibre(pPos, sillas, sillaEscogida, anteriorSilla, siguienteSilla, numSectores);
            if (bestC >= 0) {
                int d = distanciaCircular(pPos, sillas[bestC], numSectores);
                heap.push(d, pPos, p, bestC);
            }
        }

        int sillasLibres = numSillas;
        while (sillasLibres > 0 && !heap.isEmpty()) {
            int p = heap.popPlayer();
            int c = heap.popChair();
            heap.pop();

            if (jugadorSentado[p]) {
                continue;
            }

            // Si la silla ya fue tomada por un candidato de mayor prioridad, reevaluamos al jugador.
            if (sillaEscogida[c]) {
                int nextBestC = encontrarMejorSillaLibre(jugadores[p], sillas, sillaEscogida, anteriorSilla, siguienteSilla, numSectores);
                if (nextBestC >= 0) {
                    int d = distanciaCircular(jugadores[p], sillas[nextBestC], numSectores);
                    heap.push(d, jugadores[p], p, nextBestC);
                }
                continue;
            }

            // Asignacion definitiva y borrado O(1) del anillo de sillas libres.
            sillaEscogida[c] = true;
            jugadorSentado[p] = true;
            sillasLibres--;

            int prev = anteriorSilla[c];
            int next = siguienteSilla[c];
            siguienteSilla[prev] = next;
            anteriorSilla[next] = prev;
        }

        for (int p = 0; p <= numSillas; p++) {
            if (!jugadorSentado[p]) {
                return jugadores[p] + 1;
            }
        }
        return jugadores[numSillas] + 1;
    }

    public static void main(String[] args) throws IOException {
        FR_Int sc = new FR_Int();

        int numSectores = sc.nextInt();
        int numSillas = sc.nextInt();

        while (numSectores!=0 || numSillas!=0) {
            //  posiciones iran de  0..numSectores-1.
            int[] sillas = new int[numSillas];
            for (int i = 0; i < numSillas; i++) {
                sillas[i] = sc.nextInt() - 1;
            }

            // Se leen N + 1 jugadores (uno quedará sin silla).
            int[] jugadores = new int[numSillas + 1];
            for (int i = 0; i <= numSillas; i++) {
                jugadores[i] = sc.nextInt() - 1;
            }

            System.out.println(sectorSinSilla(numSillas, numSectores, sillas, jugadores));

            //Siguiente caso
            numSectores = sc.nextInt();
            numSillas = sc.nextInt();
        }
    }
}