package CalentamientoNavideno._12_2026;

import java.util.Scanner;

/**
 *
 * @author santi
 * @date 21/12/2026
 */
public class p857_HormigasEquilibristas {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int tamanyo = scan.nextInt();
        int numHormigas = scan.nextInt();



        while (tamanyo!=0 || numHormigas!=0 ) {
            int maxTiempo = 0;


            while (numHormigas-- > 0) {
                int posHormiga = scan.nextInt();
                String direccion = scan.next().trim();
                int tiempo = 0;

                if (direccion.equals(">")) {
                    tiempo = tamanyo - posHormiga;
                } else {
                    tiempo = posHormiga;
                }
                maxTiempo = Math.max(maxTiempo,tiempo);
            }

            System.out.println(maxTiempo);



            tamanyo = scan.nextInt();
            numHormigas = scan.nextInt();
        }

    }

}
