package modulo6_2_actividad15;

import java.util.Scanner;

public class Actividad15 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: usa los tres tipos de bucle.
    
    // for
    System.out.print("For: ");
    for (int i = 1; i <= 5; i++) {
        System.out.print(i + " ");
    }
    System.out.println();

    // while
    int suma = 0;
    while (suma < 7) {
        suma += input.nextInt();
    }
    System.out.println("Suma while: " + suma);

    // do-while
    int opcion;
    do {
        System.out.println("Menú mostrado");
        opcion = input.nextInt();
    } while (opcion != 0);

    
  }
}
