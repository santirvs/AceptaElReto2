package _12UVas._2026;


import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Stack;

/**
 *
 * Debemos afinar todas aquellas cuerdas que no estén en su posición
 * Supongamos que empecemos en 0, contar a qué distancia del 0 se encontrarían (pos-valor)
 * y las anotamos en un HashMap <Distancia, Cantidad>
 * Nos guardamos el valor máximo que vayamos apuntando
 * La respuesta será el total de cuerdas - valor máximo de las que ya están en su posición
 *
 *
 * @author santi
 * @date 31/12/2026
 */
public class p863_E_AfinandoElViolinMagicoDeTamariz {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numCuerdas = sc.nextInt();

        while (numCuerdas != 0) {
            int[] cuerdas = new int[numCuerdas];
            //Leer las cuerdas
            for (int i=0; i<numCuerdas; i++) {
                cuerdas[i] = sc.nextInt();
            }

            System.out.println(numCuerdas - resolverViolin(cuerdas));


            //siguiente caso
            numCuerdas = sc.nextInt();
        }
    }

    private static int resolverViolin(int[] cuerdas) {
       HashMap<Integer, Integer> mapa = new HashMap<>();
       int maxContador = 0;

       for (int i=0; i<cuerdas.length; i++) {
           int distancia = cuerdas[i]-i;

           if (mapa.containsKey(distancia)) {
               mapa.put(distancia, mapa.get(distancia)+1);
           } else {
               mapa.put(distancia,1);
           }
           maxContador = Math.max(maxContador, mapa.get(distancia));
       }

        return maxContador;
    }
}
