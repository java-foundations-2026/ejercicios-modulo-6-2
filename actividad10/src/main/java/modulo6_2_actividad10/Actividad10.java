package modulo6_2_actividad10;

import java.util.Scanner;

public class Actividad10 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: implementa el menú.
    
    int opcion;
    
    do {
        System.out.println("1. Saludar");
        System.out.println("2. Despedir");
        System.out.println("0. Salir");

        opcion = input.nextInt();

        if (opcion == 1) {
            System.out.println("Hola");
        } else if (opcion == 2) {
            System.out.println("Adiós");
        }

    } while (opcion != 0);

    System.out.println("Programa terminado");
    
  }
}
