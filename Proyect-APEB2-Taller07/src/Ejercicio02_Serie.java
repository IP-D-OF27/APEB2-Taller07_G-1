
import java.util.Scanner;

/**
 * Ejercicio 01: Con el objetivo practicar el uso del ciclo repetitivo for, se
 * propone que dado un límite, se presenten las siguientes figuras. Por ejemplo
 * si el límite es 4:
 *
 * @author Adrian Uchuari- Damiel Rios
 * @version 1.0
 */
public class Ejercicio02_Serie {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        boolean esPrimo = true;
        int lim, a = 0, b = 1, fib = 1, numrs = 2, contP = 1;
        System.out.print("Deme limite: ");
        lim = tcl.nextInt();
        for (int i = 0; i < lim; i++) {
            System.out.print(fib + ", ");
            fib = a + b;
            a = b;
            b = fib;
        }
        System.out.println("");
        while (contP <= lim) {
            for (int i = 2; i < numrs; i++) {
                if (numrs % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo == true) {
                System.out.print(numrs + ", ");
                contP++;
            }
            numrs++;
            esPrimo = true;
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */
