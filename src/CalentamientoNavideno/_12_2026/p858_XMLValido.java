package CalentamientoNavideno._12_2026;

import java.util.Scanner;
import java.util.Stack;

/**
 *
 * @author santi
 * @date 21/12/2026
 */
public class p858_XMLValido{

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (scan.hasNext()) {

            Stack<String> pila = new Stack<String>();
            boolean raizDetectada = false;
            boolean error = false;
            String token = scan.next().trim();
            while (!token.equals(".")) {
                if (pila.isEmpty() && raizDetectada) error = true;
                if (pila.isEmpty()) raizDetectada = true;

                if (token.startsWith("<") && token.endsWith("/>")) {
                    //Se abre y se cierra el solito
                    //No se apila nada ni se desapila nada
                } else if (token.startsWith("<") && !token.startsWith("</")) {
                    pila.add(token.substring(1,token.length()-1));
                } else if (token.startsWith("</")) {
                    String tokenLimpio = token.substring(2,token.length()-1);
                    if (!pila.isEmpty() && pila.peek().equals(tokenLimpio)) {
                        pila.pop();
                    } else {
                        error = true;
                    }
                }




                token = scan.next().trim();
            }

            error = error || !pila.isEmpty();

            if (error) System.out.println("NO");
            else System.out.println("SI");






        }


    }

}
