package _12UVas._2026;

import java.util.ArrayList;
import java.util.Queue;
import java.util.Scanner;

/**
 *
 * Debemos detectar ciclos en el camino. Si los hay --> NO SEGURO
 *
 * @author santi
 * @date 31/12/2026
 */
public class p865_G_BaldosasAmarillas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numColumnas = sc.nextInt();
        int numFilas = sc.nextInt();


        while (numFilas != 0 || numColumnas != 0) {
            char[][] matriz = new char[numFilas][numColumnas];

            //Leer el camino
            for (int f = 0; f < numFilas; f++) {
                matriz[f] = sc.next().toCharArray();
            }

            boolean[][] visitado = new boolean[numFilas][numColumnas];
            ArrayList<Integer> pendientes = new ArrayList<>();

            //Añade la primera celda
            pendientes.add(0); //fila
            pendientes.add(0); //columna
            pendientes.add(-1); //direccion de llegada
            boolean hayCiclo = false;
            int[][] DIRECCIONES = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};


            while (!hayCiclo && !pendientes.isEmpty()) {
                int fila = pendientes.remove(0);
                int columna = pendientes.remove(0);
                int dirLlegada = pendientes.remove(0);

                if (columna == numColumnas - 1) continue;  //No explora más caminos desde aquí
                else if (visitado[fila][columna]) hayCiclo = true;
                else {
                    visitado[fila][columna] = true;
                    for (int d = 0; d < DIRECCIONES.length; d++) {
                        int nuevaFila = fila + DIRECCIONES[d][0];
                        int nuevaColumna = columna + DIRECCIONES[d][1];

                        //¿Intento dar media vuelta?
                        if ((dirLlegada == 0 && d == 1) ||
                                (dirLlegada == 1 && d == 0) ||
                                (dirLlegada == 2 && d == 3) ||
                                (dirLlegada == 3 && d == 2)) {
                            continue;
                        }


                        if (nuevaFila >= 0 && nuevaFila < numFilas &&
                                nuevaColumna >= 0 && nuevaColumna < numColumnas) {
                            //Estamos dentro de la matriz

                            if (matriz[nuevaFila][nuevaColumna] == 'X') {
                                //Hay camino
                                pendientes.add(nuevaFila);
                                pendientes.add(nuevaColumna);
                                pendientes.add(d);
                            }
                        }
                    }
                }


            }

            if (!hayCiclo) System.out.println("SEGURO");
            else System.out.println("NO SEGURO");

            //Siguiente caso

            numColumnas = sc.nextInt();
            numFilas = sc.nextInt();

        }
    }
}