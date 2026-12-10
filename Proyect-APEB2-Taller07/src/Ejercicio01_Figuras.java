
import java.util.Scanner;

/**
 * Ejercicio 01: Con el objetivo practicar el uso del ciclo repetitivo for,
 * se propone que dado un límite, se presenten las siguientes figuras. 
 * Por ejemplo si el límite es 4:

Figura 1:

*
**
***
****
Figura 2:

     *
    ***
   *****
  *******
Figura 3:

     *
    ***
   *****
  *******
   *****
    ***
     *
 * @author Adrian Uchuari- Damiel Rios
 * @version 1.0
 */

public class Ejercicio01_Figuras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int lim;
        System.out.print("Deme limite : ");
        lim = tcl.nextInt();
        System.out.println("Figrua 1");
        for (int i = 1; i <= lim; i++) {
            for (int j = 0; j < i; j++) {
              System.out.print("*");  
            }
            
            System.out.println("");
        }
    }
    //AQUÍ AGREGUE TODO SU CÓDIGO...
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */