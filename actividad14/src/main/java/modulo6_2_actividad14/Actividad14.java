package modulo6_2_actividad14;

import java.util.Scanner;

public class Actividad14 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: compara ambos tipos de bucle.
    
    int numero = input.nextInt();

    while (numero < 0) {
        numero = input.nextInt();
    }

    System.out.println("While válido: " + numero);

    // Validación con do-while
    do {
        numero = input.nextInt();
    } while (numero < 0);

    System.out.println("Do-while válido: " + numero);
    
  }
}
