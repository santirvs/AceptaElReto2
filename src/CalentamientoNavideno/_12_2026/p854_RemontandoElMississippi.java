package CalentamientoNavideno._12_2026;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class p854_RemontandoElMississippi {

    // Lector de bytes sin StringTokenizer ni creacion de Strings
    static final class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 14]; // 16 KB
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c = readByte();
            while (c <= ' ') {
                if (c == -1) return -1;
                c = readByte();
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        StringBuilder out = new StringBuilder();

        // Reutilizamos arrays para evitar picos de GC
        int[] posArr = new int[300_000];
        int[] distArr = new int[300_000];
        long[] keyArr = new long[300_000];

        while (true) {
            int n = fs.nextInt();
            if (n <= 0) break;

            for (int i = 0; i < n; i++) {
                int p = fs.nextInt();
                int d = fs.nextInt();
                posArr[i] = p;
                distArr[i] = d;
                // Empaquetamos (p + d) en los 32 bits altos e i en los 32 bits bajos
                // Nota: p <= 1_000_000, d <= 10_000 => p + d cabe sobradamente en int
                long techo = (long) p + d;
                keyArr[i] = (techo << 32) | (i & 0xFFFFFFFFL);
            }

            Arrays.sort(keyArr, 0, n);

            long dp = 0;
            for (int i = 0; i < n; i++) {
                int idx = (int) keyArr[i];
                int p = posArr[idx];
                int d = distArr[idx];
                long inicio = dp < p ? dp : p;
                long nuevoAlcance = inicio + d;
                if (nuevoAlcance > dp) {
                    dp = nuevoAlcance;
                }
            }

            out.append(dp).append('\n');
        }

        System.out.print(out.toString());
    }
}