import java.util.Scanner;
/**
 * Ejercicio 01: Escriba un programa que permita presentar la siguiente serie:
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos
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
            while (contP <= lim) {
                for (int j = 2; j < numrs; j++) {
                    if (numrs % j == 0) {
                        esPrimo = false;
                        break;
                    }
                }
                if (esPrimo == true) {
                    System.out.print(fib + "/" + numrs + ", ");
                    contP++;
                    fib = a + b;
                    a = b;
                    b = fib;
                }
                numrs++;
                esPrimo = true;
            }
        }
        System.out.println("");
    }
}
/**
 * *
 * EVIDENCIA DEL RUN: Deme limite: 10
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, 13/17, 21/19, 34/23, 55/29, 
BUILD SUCCESSFUL (total time: 2 seconds)
 */