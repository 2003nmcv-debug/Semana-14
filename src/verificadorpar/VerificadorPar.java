
package verificadorpar;

import java.util.Scanner;


public class VerificadorPar {

    
        public static String verificarParidad(int numero) {
        if (numero % 2 == 0) {
            return "El número es PAR";
            } else {
            return "El número es IMPAR";
            }
    }
    public static void main(String[] args) {
            try (Scanner teclado = new Scanner(System.in)) {
                System.out.print("Ingrese un número para verificar: ");
                int valor = teclado.nextInt();
                String resultado = verificarParidad(valor);
                System.out.println("Resultado: " + resultado);
            }
    }
    
}
