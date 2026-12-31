package _12UVas._2026;

import java.util.Scanner;

public class p868_J_OptimizandoElCoctel {

    private static final int MAX_DURACION = 50;
    private static final int TAMANYO_VENTANA = 64; // potencia de 2 > MAX_DURACION
    private static final int MASCARA_VENTANA = TAMANYO_VENTANA - 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numBandejas = sc.nextInt();

        while (numBandejas > 0) {
            int[] buffer = new int[TAMANYO_VENTANA];
            int anterior = 0;  // Mejor acumulado sin tomar bandeja en el segundo anterior
            int respuesta = 0; // Máximo global alcanzado

            for (int i = 0; i < numBandejas; i++) {
                int tiempoBandeja = sc.nextInt();

                int posicion = i & MASCARA_VENTANA;
                int actual = Math.max(anterior, buffer[posicion]);
                buffer[posicion] = 0; // Limpiar celda para la próxima vuelta

                if (actual > respuesta) {
                    respuesta = actual;
                }

                if (tiempoBandeja > 0) {
                    int cuantos = actual + tiempoBandeja;
                    // Actualizar el máximo global aquí: si i + tiempoBandeja >= numBandejas,
                    // nunca volverá a leerse en el bucle
                    if (cuantos > respuesta) {
                        respuesta = cuantos;
                    }

                    int fin = i + tiempoBandeja;
                    if (fin < numBandejas) {
                        int objetivo = fin & MASCARA_VENTANA;
                        if (cuantos > buffer[objetivo]) {
                            buffer[objetivo] = cuantos;
                        }
                    }
                }

                anterior = actual;
            }

            System.out.println(respuesta);

            // Siguiente caso
            numBandejas = sc.nextInt();
        }
    }
}