package _12UVas._2026;

/**
 *
 * Búsqueda binaria sobre un espacio de soluciones 1...MAX
 * combinado con estrategia voraz
 *  - Asistir a todos los días de rodaje
 *  - Si me paso del límite de días, descartar el más perjudicial
 *  - Si me quedo sin vida, seguir descartando los más perjudiciales
 *
 * Con sólo 16MB y una entrada de 300.000 valores no hay estructura que lo soporte...
 * Debemos implementarlo con arrays básicos
 *
 * @author santi
 * @date 31/12/2026
 */
import java.io.IOException;
import java.util.Scanner;

public class p869_K_NoDejoEntrarAlViejo_WA {

    private static final class IntMaxHeap {
        private final int[] data;
        private int size;

        IntMaxHeap(int capacity) {
            this.data = new int[Math.max(1, capacity)];
            this.size = 0;
        }

        void clear() {
            size = 0;
        }

        boolean isEmpty() {
            return size == 0;
        }

        void push(int val) {
            int i = size++;
            while (i > 0) {
                int parent = (i - 1) >>> 1;
                if (data[parent] >= val) {
                    break;
                }
                data[i] = data[parent];
                i = parent;
            }
            data[i] = val;
        }

        long pop() {
            long top = data[0];
            int lastIndex = --size;
            if (lastIndex > 0) {
                int x = data[lastIndex];
                int i = 0;
                int half = lastIndex >>> 1;
                while (i < half) {
                    int child = (i << 1) + 1;
                    int childVal = data[child];
                    int right = child + 1;
                    if (right < lastIndex && data[right] > childVal) {
                        child = right;
                        childVal = data[right];
                    }
                    if (x >= childVal) {
                        break;
                    }
                    data[i] = childVal;
                    i = child;
                }
                data[i] = x;
            }
            return top;
        }
    }

    public static boolean puedeSobrevivir(int[] arr, int minEvitados, int desmotivacionDiaria,
                                          long motivacionInicial, IntMaxHeap heap) {
        int numDiasRodaje = arr.length;
        if (minEvitados > numDiasRodaje) {
            return false;
        }

        long motivacion = motivacionInicial;
        if (motivacion <= 0) {
            return false;
        }

        int evitados = 0;
        heap.clear();

        for (int i = 0; i < numDiasRodaje; i++) {
            int rodajeHoy = arr[i];

            // Desmotivación diaria aplicada siempre
            motivacion -= desmotivacionDiaria;

            if (rodajeHoy <= 0) {
                // Descansar no aporta nada (o evita perder |rodajeHoy|) y cuenta como evitado
                evitados++;
            } else {
                // Por defecto vamos al rodaje
                motivacion += rodajeHoy;
                // Si luego necesitamos evitar este día, recuperamos -rodajeHoy
                heap.push(-rodajeHoy);
            }

            while (motivacion <= 0 && !heap.isEmpty()) {
                motivacion += heap.pop();
                evitados++;
            }

            if (motivacion <= 0) {
                return false;
            }
        }

        while (evitados < minEvitados && !heap.isEmpty()) {
            motivacion += heap.pop();
            evitados++;
            if (motivacion <= 0) {
                return false;
            }
        }

        return evitados >= minEvitados;
    }

    public static long motivacionMinimaInicial(int[] arr, int minDescanso, int desmotivacionDiaria) {
        long low = 1L;
        long sumAbs = 0L;
        for (int i = 0; i < arr.length; i++) {
            long valor = arr[i];
            sumAbs += (valor < 0 ? -valor : valor) + (long) desmotivacionDiaria;
        }
        long high = Math.max(1L, sumAbs + 1L);

        IntMaxHeap heap = new IntMaxHeap(arr.length);
        long respuesta = -1L;

        while (low <= high) {
            long mid = low + ((high - low) >> 1);
            if (puedeSobrevivir(arr, minDescanso, desmotivacionDiaria, mid, heap)) {
                respuesta = mid;
                high = mid - 1L;
            } else {
                low = mid + 1L;
            }
        }

        return respuesta;
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNext()) {
            int numDiasRodaje = sc.nextInt();
            int maxDiasPermitidos = sc.nextInt();
            int minimoDiasDescanso = numDiasRodaje - maxDiasPermitidos;
            int desmotivacionDiaria = sc.nextInt();

            int[] diasRodaje = new int[numDiasRodaje];
            for (int i = 0; i < numDiasRodaje; i++) {
                diasRodaje[i] = sc.nextInt();
            }

            System.out.println(motivacionMinimaInicial(diasRodaje, minimoDiasDescanso, desmotivacionDiaria));
        }
    }
}