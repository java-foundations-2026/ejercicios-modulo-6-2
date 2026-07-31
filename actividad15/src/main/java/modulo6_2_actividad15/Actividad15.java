package modulo6_2_actividad15;

import java.util.Scanner;

public class Actividad15 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: usa los tres tipos de bucle.
    int suma = 0;
    
    System.out.print("For: ");
    for (int i = 1; i < 6; i ++) {
    	System.out.print(i + " ");
    }
    System.out.println();
    while (suma < 7) {
    	suma ++;
    }System.out.println("Suma while: " + suma);
    
    do {
        System.out.println("Menú mostrado");
    } while (false);
  }
}
